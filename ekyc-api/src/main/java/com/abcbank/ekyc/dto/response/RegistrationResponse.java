package com.abcbank.ekyc.dto.response;

import com.abcbank.ekyc.enums.RegistrationStatus;

/**
 * DTO phản hồi kết quả đăng ký tài khoản eKYC.
 * Trả về thông tin tài khoản sau khi đăng ký thành công.
 */
public class RegistrationResponse {

    /** Mã định danh duy nhất của hồ sơ đăng ký (UUID) */
    private String accountId;

    /** Số tài khoản thanh toán được cấp (format: 1900XXXXXXXX) */
    private String accountNumber;

    /** Trạng thái hồ sơ: PENDING / ACTIVE / REJECTED */
    private RegistrationStatus status;

    /** Thông báo kết quả xử lý */
    private String message;

    public RegistrationResponse() {
    }

    /**
     * Constructor đầy đủ.
     *
     * @param accountId     UUID của hồ sơ
     * @param accountNumber Số tài khoản
     * @param status        Trạng thái hồ sơ
     * @param message       Thông báo kèm theo
     */
    public RegistrationResponse(String accountId, String accountNumber,
                                 RegistrationStatus status, String message) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.status = status;
        this.message = message;
    }

    // ===== Getters & Setters =====

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public void setStatus(RegistrationStatus status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
