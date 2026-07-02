# FILE 02: MÃ NGUỒN SPRING BOOT eKYC API - ABC BANK

> Tổng hợp toàn bộ mã nguồn dự án Spring Boot cho chức năng "Đăng ký mở tài khoản cơ bản"

---

## 1. build.gradle

```groovy
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.2.5'
    id 'io.spring.dependency-management' version '1.1.4'
}

group = 'com.abcbank'
version = '1.0.0-SNAPSHOT'

java {
    sourceCompatibility = '17'
    targetCompatibility = '17'
}

repositories {
    mavenCentral()
}

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-validation'
    runtimeOnly 'com.h2database:h2'
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}

tasks.named('test') {
    useJUnitPlatform()
}
```

## 2. settings.gradle

```groovy
rootProject.name = 'ekyc-api'
```

## 3. src/main/resources/application.yml

```yaml
server:
  port: 8080
  servlet:
    context-path: /api/v1

spring:
  application:
    name: ekyc-api
  datasource:
    url: jdbc:h2:mem:ekyc_db
    driver-class-name: org.h2.Driver
    username: sa
    password:
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
        dialect: org.hibernate.dialect.H2Dialect
  h2:
    console:
      enabled: true
      path: /h2-console

logging:
  level:
    com.abcbank.ekyc: DEBUG
    org.springframework.web: INFO
```

## 4. EKYCApplication.java

```java
package com.abcbank.ekyc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EKYCApplication {

    public static void main(String[] args) {
        SpringApplication.run(EKYCApplication.class, args);
    }
}
```

## 5. RegistrationStatus.java (Enum)

```java
package com.abcbank.ekyc.enums;

public enum RegistrationStatus {
    PENDING,
    ACTIVE,
    REJECTED
}
```

## 6. AccountRegistration.java (Entity)

```java
package com.abcbank.ekyc.entity;

import com.abcbank.ekyc.enums.RegistrationStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "account_registrations")
public class AccountRegistration {

    @Id
    @Column(name = "account_id", length = 36, nullable = false, unique = true)
    private String accountId;

    @Column(name = "account_number", length = 20, nullable = false, unique = true)
    private String accountNumber;

    @Column(name = "full_name", length = 100, nullable = false)
    private String fullName;

    @Column(name = "phone", length = 15, nullable = false)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "citizen_id", length = 12, nullable = false, unique = true)
    private String citizenId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private RegistrationStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (this.accountId == null) {
            this.accountId = UUID.randomUUID().toString();
        }
        if (this.accountNumber == null) {
            long randomSuffix = (long) (Math.random() * 100_000_000L);
            this.accountNumber = "1900" + String.format("%08d", randomSuffix);
        }
        if (this.status == null) {
            this.status = RegistrationStatus.PENDING;
        }
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters & Setters
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCitizenId() { return citizenId; }
    public void setCitizenId(String citizenId) { this.citizenId = citizenId; }
    public RegistrationStatus getStatus() { return status; }
    public void setStatus(RegistrationStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
```

## 7. RegistrationRequest.java (DTO Request)

```java
package com.abcbank.ekyc.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class RegistrationRequest {

    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^0[0-9]{9}$", message = "Số điện thoại phải có 10 số, bắt đầu bằng số 0")
    private String phone;

    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotBlank(message = "Số CCCD không được để trống")
    @Pattern(regexp = "^[0-9]{12}$", message = "Số CCCD phải gồm đúng 12 chữ số")
    private String citizenId;

    // Getters & Setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCitizenId() { return citizenId; }
    public void setCitizenId(String citizenId) { this.citizenId = citizenId; }
}
```

## 8. RegistrationResponse.java (DTO Response)

```java
package com.abcbank.ekyc.dto.response;

import com.abcbank.ekyc.enums.RegistrationStatus;

public class RegistrationResponse {

    private String accountId;
    private String accountNumber;
    private RegistrationStatus status;
    private String message;

    public RegistrationResponse() {}

    public RegistrationResponse(String accountId, String accountNumber,
                                 RegistrationStatus status, String message) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.status = status;
        this.message = message;
    }

    // Getters & Setters
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public RegistrationStatus getStatus() { return status; }
    public void setStatus(RegistrationStatus status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
```

## 9. ErrorResponse.java (DTO Response lỗi)

```java
package com.abcbank.ekyc.dto.response;

import java.time.LocalDateTime;

public class ErrorResponse {

    private int status;
    private String errorCode;
    private String message;
    private LocalDateTime timestamp;
    private String path;

    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(int status, String errorCode, String message, String path) {
        this.status = status;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.path = path;
    }

    // Getters & Setters
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getErrorCode() { return errorCode; }
    public void setErrorCode(String errorCode) { this.errorCode = errorCode; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
}
```

## 10. AccountRegistrationRepository.java

```java
package com.abcbank.ekyc.repository;

import com.abcbank.ekyc.entity.AccountRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountRegistrationRepository extends JpaRepository<AccountRegistration, String> {

    Optional<AccountRegistration> findByCitizenId(String citizenId);
    boolean existsByCitizenId(String citizenId);
}
```

## 11. RegistrationService.java (Interface)

```java
package com.abcbank.ekyc.service;

import com.abcbank.ekyc.dto.request.RegistrationRequest;
import com.abcbank.ekyc.dto.response.RegistrationResponse;

public interface RegistrationService {
    RegistrationResponse registerAccount(RegistrationRequest request);
    RegistrationResponse getRegistrationById(String accountId);
}
```

## 12. RegistrationServiceImpl.java

```java
package com.abcbank.ekyc.service.impl;

import com.abcbank.ekyc.dto.request.RegistrationRequest;
import com.abcbank.ekyc.dto.response.RegistrationResponse;
import com.abcbank.ekyc.entity.AccountRegistration;
import com.abcbank.ekyc.exception.DuplicateRegistrationException;
import com.abcbank.ekyc.exception.RegistrationNotFoundException;
import com.abcbank.ekyc.repository.AccountRegistrationRepository;
import com.abcbank.ekyc.service.RegistrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

    private static final Logger log = LoggerFactory.getLogger(RegistrationServiceImpl.class);
    private final AccountRegistrationRepository repository;

    public RegistrationServiceImpl(AccountRegistrationRepository repository) {
        this.repository = repository;
    }

    @Override
    public RegistrationResponse registerAccount(RegistrationRequest request) {
        log.info("Kiểm tra trùng lặp CCCD: {}", request.getCitizenId());
        if (repository.existsByCitizenId(request.getCitizenId())) {
            log.warn("Phát hiện trùng lặp CCCD: {}", request.getCitizenId());
            throw new DuplicateRegistrationException(request.getCitizenId());
        }

        AccountRegistration entity = new AccountRegistration();
        entity.setFullName(request.getFullName());
        entity.setPhone(request.getPhone());
        entity.setEmail(request.getEmail());
        entity.setCitizenId(request.getCitizenId());

        AccountRegistration saved = repository.save(entity);
        log.info("Đăng ký thành công - accountId: {}, accountNumber: {}",
                saved.getAccountId(), saved.getAccountNumber());

        return toResponse(saved, "Đăng ký tài khoản thành công. Vui lòng hoàn tất các bước xác thực eKYC.");
    }

    @Override
    @Transactional(readOnly = true)
    public RegistrationResponse getRegistrationById(String accountId) {
        AccountRegistration entity = repository.findById(accountId)
                .orElseThrow(() -> new RegistrationNotFoundException(accountId));
        return toResponse(entity, "Tra cứu thành công");
    }

    private RegistrationResponse toResponse(AccountRegistration entity, String message) {
        RegistrationResponse response = new RegistrationResponse();
        response.setAccountId(entity.getAccountId());
        response.setAccountNumber(entity.getAccountNumber());
        response.setStatus(entity.getStatus());
        response.setMessage(message);
        return response;
    }
}
```

## 13. DuplicateRegistrationException.java

```java
package com.abcbank.ekyc.exception;

public class DuplicateRegistrationException extends RuntimeException {
    public DuplicateRegistrationException(String citizenId) {
        super("Số CCCD " + citizenId + " đã được đăng ký tài khoản trước đó");
    }
}
```

## 14. RegistrationNotFoundException.java

```java
package com.abcbank.ekyc.exception;

public class RegistrationNotFoundException extends RuntimeException {
    public RegistrationNotFoundException(String accountId) {
        super("Không tìm thấy hồ sơ đăng ký với ID: " + accountId);
    }
}
```

## 15. GlobalExceptionHandler.java

```java
package com.abcbank.ekyc.exception;

import com.abcbank.ekyc.dto.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(), "VALIDATION_ERROR",
                errorMessage, request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(DuplicateRegistrationException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateRegistrationException(
            DuplicateRegistrationException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(), "DUPLICATE_CITIZEN_ID",
                ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(RegistrationNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRegistrationNotFoundException(
            RegistrationNotFoundException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(), "REGISTRATION_NOT_FOUND",
                ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(
            Exception ex, HttpServletRequest request) {
        log.error("Unhandled exception: {}", ex.getMessage(), ex);
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(), "INTERNAL_ERROR",
                "Đã xảy ra lỗi hệ thống. Vui lòng thử lại sau.", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
```

## 16. RegistrationController.java

```java
package com.abcbank.ekyc.controller;

import com.abcbank.ekyc.dto.request.RegistrationRequest;
import com.abcbank.ekyc.dto.response.RegistrationResponse;
import com.abcbank.ekyc.service.RegistrationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ekyc/registrations")
public class RegistrationController {

    private static final Logger log = LoggerFactory.getLogger(RegistrationController.class);
    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<RegistrationResponse> registerAccount(
            @Valid @RequestBody RegistrationRequest request) {
        log.info("Nhận yêu cầu đăng ký từ: {}", request.getFullName());
        RegistrationResponse response = registrationService.registerAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<RegistrationResponse> getRegistration(
            @PathVariable String accountId) {
        RegistrationResponse response = registrationService.getRegistrationById(accountId);
        return ResponseEntity.ok(response);
    }
}
```

---

> **Hướng dẫn chạy:** Mở project trong IntelliJ IDEA, chạy class `EKYCApplication`, 
> sau đó gọi API bằng Postman/curl:
> - POST `http://localhost:8080/api/v1/ekyc/registrations` với body JSON
> - GET `http://localhost:8080/api/v1/ekyc/registrations/{accountId}`
