package com.example.demotruyvan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.example.demotruyvan.repository")
@EnableTransactionManagement
public class JpaConfig {
    
    // Cấu hình JPA đã được Spring Boot tự động cấu hình
    // Chỉ cần enable các annotation cần thiết
}
