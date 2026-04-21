package com.example.login;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
@EnableJpaAuditing
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.login.repository")
@EntityScan(basePackages = "com.example.login.entity")
@ComponentScan(basePackages = "com.example.login")//
public class LoginProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoginProjectApplication.class, args);
    }
}

// Response body - Model Attributed
//- Reques param 
// data trong js 
// Dependency Injection, Transaction Management.
// trường hợp quên mật khẩu 
//COntrollerAdvice
//Validation
// coalesce // sql



// Câu hỏi tuần tới - để cải thiện lỗi cho exception thì cần tạo class mới thay vì bắt lỗi ở controller


/*
 * 1. Global Exception Handling

Xử lý lỗi chuẩn REST:

@ControllerAdvice

@ExceptionHandler

Trả JSON khi lỗi validation, not found…

🟢 2. Validation nâng cao

@Valid, @NotNull, @Email, …

Custom annotation validation

🟣 3. Upload + Download File

MultipartFile

Lưu file vào /uploads hoặc Cloud

🟠 4. JWT Authentication (quan trọng nhất)

Tách Security session-based → JWT token-based

Login trả JWT

Filter kiểm tra token

Đây là phần phỏng vấn và dự án thực tế thường gặp.

🟤 5. Logging

Logback, @Slf4j

Logging request/response

⚫ 6. Triển khai

Deploy lên:

Render

Railway

AWS EC2
 */