package com.abcbank.ekyc.service.impl;

import com.abcbank.ekyc.dto.request.RegistrationRequest;
import com.abcbank.ekyc.dto.response.RegistrationResponse;
import com.abcbank.ekyc.entity.AccountRegistration;
import com.abcbank.ekyc.enums.RegistrationStatus;
import com.abcbank.ekyc.exception.DuplicateRegistrationException;
import com.abcbank.ekyc.exception.RegistrationNotFoundException;
import com.abcbank.ekyc.repository.AccountRegistrationRepository;
import com.abcbank.ekyc.service.RegistrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Triển khai các nghiệp vụ đăng ký tài khoản eKYC.
 * Xử lý logic kiểm tra trùng lặp, lưu hồ sơ, sinh số tài khoản.
 */
@Service
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

    private static final Logger log = LoggerFactory.getLogger(RegistrationServiceImpl.class);

    private final AccountRegistrationRepository repository;

    public RegistrationServiceImpl(AccountRegistrationRepository repository) {
        this.repository = repository;
    }

    /**
     * Đăng ký tài khoản mới.
     * 
     * Quy trình xử lý:
     * 1. Kiểm tra số CCCD đã tồn tại chưa (Business Rule BR-001)
     * 2. Tạo entity AccountRegistration từ request
     * 3. Lưu vào database (các giá trị như accountId, accountNumber, status
     *    được tự động sinh trong @PrePersist)
     * 4. Trả về response
     *
     * @param request Thông tin đăng ký từ client
     * @return Thông tin tài khoản sau khi đăng ký
     * @throws DuplicateRegistrationException nếu CCCD đã được đăng ký
     */
    @Override
    public RegistrationResponse registerAccount(RegistrationRequest request) {
        // Bước 1: Kiểm tra citizenId đã tồn tại chưa
        log.info("Kiểm tra trùng lặp CCCD: {}", request.getCitizenId());
        if (repository.existsByCitizenId(request.getCitizenId())) {
            log.warn("Phát hiện trùng lặp CCCD: {}", request.getCitizenId());
            throw new DuplicateRegistrationException(request.getCitizenId());
        }

        // Bước 2: Tạo entity từ dữ liệu request
        AccountRegistration entity = new AccountRegistration();
        entity.setFullName(request.getFullName());
        entity.setPhone(request.getPhone());
        entity.setEmail(request.getEmail());
        entity.setCitizenId(request.getCitizenId());

        // Bước 3: Lưu xuống database
        log.info("Tiến hành lưu hồ sơ đăng ký cho: {}", request.getFullName());
        AccountRegistration saved = repository.save(entity);
        log.info("Đăng ký thành công - accountId: {}, accountNumber: {}",
                saved.getAccountId(), saved.getAccountNumber());

        // Bước 4: Trả về kết quả
        return toResponse(saved, "Đăng ký tài khoản thành công. Vui lòng hoàn tất các bước xác thực eKYC.");
    }

    /**
     * Tra cứu thông tin hồ sơ theo accountId.
     *
     * @param accountId UUID cần tra cứu
     * @return Thông tin hồ sơ
     * @throws RegistrationNotFoundException nếu không tìm thấy
     */
    @Override
    @Transactional(readOnly = true)
    public RegistrationResponse getRegistrationById(String accountId) {
        AccountRegistration entity = repository.findById(accountId)
                .orElseThrow(() -> new RegistrationNotFoundException(accountId));

        return toResponse(entity, "Tra cứu thành công");
    }

    /**
     * Chuyển đổi Entity sang Response DTO.
     *
     * @param entity  AccountRegistration entity
     * @param message Thông báo kèm theo
     * @return RegistrationResponse
     */
    private RegistrationResponse toResponse(AccountRegistration entity, String message) {
        RegistrationResponse response = new RegistrationResponse();
        response.setAccountId(entity.getAccountId());
        response.setAccountNumber(entity.getAccountNumber());
        response.setStatus(entity.getStatus());
        response.setMessage(message);
        return response;
    }
}
