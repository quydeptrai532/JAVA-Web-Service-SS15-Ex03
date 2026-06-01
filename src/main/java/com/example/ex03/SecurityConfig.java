package com.example.ex03;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // 1. Cho phép truy cập công khai vào trang chủ "/"
                        .requestMatchers("/").permitAll()

                        // 2. Yêu cầu xác thực (đăng nhập) cho tất cả các request còn lại (bao gồm /products)
                        .anyRequest().authenticated()
                )
                // Kích hoạt form đăng nhập mặc định trên trình duyệt
                .formLogin(Customizer.withDefaults())

                // Kích hoạt HTTP Basic Authentication (Rất hữu ích khi bạn test API qua Postman
                // hoặc gọi từ ứng dụng Android)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}