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

/**
 * Controller xử lý các API endpoint cho chức năng đăng ký tài khoản eKYC.
 * Base path: /api/v1 (được cấu hình trong application.yml)
 */
@RestController
@RequestMapping("/ekyc/registrations")
public class RegistrationController {

    private static final Logger log = LoggerFactory.getLogger(RegistrationController.class);

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    /**
     * API đăng ký mở tài khoản eKYC.
     * 
     * HTTP Method: POST
     * Endpoint: /api/v1/ekyc/registrations
     * 
     * @param request Thông tin đăng ký (fullName, phone, email, citizenId)
     * @return ResponseEntity chứa RegistrationResponse (accountId, accountNumber, status)
     */
    @PostMapping
    public ResponseEntity<RegistrationResponse> registerAccount(
            @Valid @RequestBody RegistrationRequest request) {

        log.info("Nhận yêu cầu đăng ký tài khoản từ: {}", request.getFullName());
        RegistrationResponse response = registrationService.registerAccount(request);
        log.info("Đăng ký thành công cho: {} - accountNumber: {}",
                request.getFullName(), response.getAccountNumber());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * API tra cứu thông tin hồ sơ đăng ký theo accountId.
     * 
     * HTTP Method: GET
     * Endpoint: /api/v1/ekyc/registrations/{accountId}
     * 
     * @param accountId UUID của hồ sơ cần tra cứu
     * @return ResponseEntity chứa RegistrationResponse
     */
    @GetMapping("/{accountId}")
    public ResponseEntity<RegistrationResponse> getRegistration(
            @PathVariable String accountId) {

        log.info("Tra cứu hồ sơ đăng ký: {}", accountId);
        RegistrationResponse response = registrationService.getRegistrationById(accountId);

        return ResponseEntity.ok(response);
    }
}
