package com.example.login.repository;

import com.example.login.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Trả về Optional để dễ xử lý khi user không tồn tại
    Optional<User> findByUsername(String username);
}