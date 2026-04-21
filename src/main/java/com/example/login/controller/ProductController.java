package com.example.login.controller;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.login.dto.ProductRequestDto;
import com.example.login.dto.ProductResponseDto;
import com.example.login.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Product Controller")
public class ProductController {

    private final ProductService productService;
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET: /api/products
    @GetMapping
    @Operation(summary = "Lấy danh sách sản phẩm")
    public List<ProductResponseDto> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ProductResponseDto createProduct(
            @RequestPart("data") ProductRequestDto request,
            @RequestPart("image") MultipartFile image) throws IOException {

        ProductResponseDto response = productService.createProduct(request, image);
        log.info("Create Product successful! ID = {}", response.getId());

        return response;
    }
    @GetMapping("/files/{fileName:.+}")
    public ResponseEntity<Resource> getFile(@PathVariable String fileName) {
        Resource resource = productService.getFile(fileName); // gọi service load file
        // MediaType có thể tùy theo file bạn upload (jpg/png)
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG) 
                .body(resource);
    }

    // GET: /api/products/{id}
    @GetMapping("/{id}")
    public ProductResponseDto getProductDetail(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // PUT: /api/products/{id}
    @PutMapping("/{id}")
    public ProductResponseDto updateProduct(
            @PathVariable Long id,
            @RequestBody @Validated ProductRequestDto dto) {

        return productService.updateProduct(id, dto);
    }

    // DELETE: /api/products/{id}
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProductById(id);
    }
}
