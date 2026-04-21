package com.example.login.service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.login.dto.ProductRequestDto;
import com.example.login.dto.ProductResponseDto;
import com.example.login.entity.Manufacture;
import com.example.login.entity.Product;
import com.example.login.exception.NotFoundException;
import com.example.login.mapper.ProductMapper;
import com.example.login.repository.ManufactureRepository;
import com.example.login.repository.ProductRepository;
import com.example.login.service.storage.FileStorageService;

import jakarta.transaction.Transactional;
import org.springframework.core.io.Resource;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.core.io.UrlResource;

@Service
@Transactional
public class ProductService {

	private final ProductRepository productRepository;
	private final ManufactureRepository manufactureRepository;
	private final ProductMapper productMapper;
	private static final Logger log = LoggerFactory.getLogger(ProductService.class);
	private FileStorageService fileStorageService;

	public ProductService(ProductRepository productRepository, ManufactureRepository manufactureRepository,
			ProductMapper productMapper,FileStorageService fileStorageService) {
		this.productRepository = productRepository;
		this.manufactureRepository = manufactureRepository;
		this.productMapper = productMapper;
		this.fileStorageService = fileStorageService;
	}

	// LIST
	public List<ProductResponseDto> getAllProducts() {
		log.info("Load all products");
		return productRepository.findAll().stream().map(productMapper::toDto).collect(Collectors.toList());
	}

	// PAGE
	public Page<ProductResponseDto> getProductsPage(Pageable pageable) {
		log.info("Load products page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
		return productRepository.findAll(pageable).map(productMapper::toDto);
	}

	// DETAIL
	public ProductResponseDto getProductById(Long id) {
		log.info("Load product detail id={}", id);
		Product product = productRepository.findById(id).orElseThrow(() -> {
			log.warn("Product not found id={}", id);
			return new NotFoundException("Product not found");
		});
		return productMapper.toDto(product);
	}

	// CREATE
	public ProductResponseDto createProduct(ProductRequestDto dto, MultipartFile image) throws IOException {
		 if (image == null || image.isEmpty()) {
		        throw new RuntimeException("Product image is required");
		    }
		Manufacture manufacture = null;
		if (dto.getManufactureId() != null) {
			manufacture = manufactureRepository.findById(dto.getManufactureId())
					.orElseThrow(() -> new NotFoundException("Manufacture not found"));
		}
		String imagePath = fileStorageService.storeFile(image);
		Product entity = productMapper.toEntity(dto, manufacture, imagePath);
		Product saved = productRepository.save(entity);

		return productMapper.toDto(saved);
	}
	public Resource getFile(String fileName) {
	    try {
	        Path filePath = Paths.get("uploads").resolve(fileName).normalize();
	        Resource resource = new UrlResource(filePath.toUri());
	        if (resource.exists()) {
	            return resource;
	        } else {
	            throw new RuntimeException("File not found: " + fileName);
	        }
	    } catch (Exception e) {
	        throw new RuntimeException("Could not read file: " + fileName, e);
	    }
	}
	@Transactional
	public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {

	    Product product = productRepository.findById(id)
	            .orElseThrow(() -> new NotFoundException("Product not found"));

	    Manufacture manufacture = null;

	    Long manufactureId = dto.getManufactureId();

	    // Nếu manufactureId != null và > 0 thì mới load từ DB
	    if (manufactureId != null && manufactureId > 0) {
	        manufacture = manufactureRepository.findById(manufactureId)
	                .orElseThrow(() -> new NotFoundException("Manufacture not found"));
	    }

	    productMapper.updateEntity(dto, product, manufacture);

	    Product updated = productRepository.save(product);

	    return productMapper.toDto(updated);
	}


	// DELETE
	public void deleteProductById(Long id) {
		if (!productRepository.existsById(id)) {
			throw new NotFoundException("Product not found");
		}
		productRepository.deleteById(id);
	}
}
