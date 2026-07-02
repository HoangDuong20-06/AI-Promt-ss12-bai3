package com.abcbank.ekyc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Lớp khởi động chính của ứng dụng eKYC ABC Bank.
 * Spring Boot Application entry point.
 */
@SpringBootApplication
public class EKYCApplication {

    public static void main(String[] args) {
        SpringApplication.run(EKYCApplication.class, args);
    }
}
