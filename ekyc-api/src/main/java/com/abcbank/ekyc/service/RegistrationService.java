package com.abcbank.ekyc.service;

import com.abcbank.ekyc.dto.request.RegistrationRequest;
import com.abcbank.ekyc.dto.response.RegistrationResponse;

/**
 * Interface định nghĩa các phương thức xử lý nghiệp vụ đăng ký tài khoản eKYC.
 * Tuân thủ nguyên tắc Dependency Inversion: tầng Controller chỉ phụ thuộc vào Interface này.
 */
public interface RegistrationService {

    /**
     * Đăng ký mở tài khoản mới cho khách hàng.
     * Thực hiện validate nghiệp vụ, kiểm tra trùng lặp, lưu hồ sơ và trả về thông tin tài khoản.
     *
     * @param request DTO chứa thông tin đăng ký từ client
     * @return RegistrationResponse chứa accountId, accountNumber, status
     * @throws com.abcbank.ekyc.exception.DuplicateRegistrationException nếu citizenId đã tồn tại
     */
    RegistrationResponse registerAccount(RegistrationRequest request);

    /**
     * Tra cứu thông tin hồ sơ đăng ký theo accountId.
     *
     * @param accountId UUID của hồ sơ cần tra cứu
     * @return RegistrationResponse chứa thông tin hồ sơ
     * @throws com.abcbank.ekyc.exception.RegistrationNotFoundException nếu không tìm thấy
     */
    RegistrationResponse getRegistrationById(String accountId);
}
