package com.abcbank.ekyc.exception;

/**
 * Exception ném ra khi không tìm thấy hồ sơ đăng ký với ID tương ứng.
 */
public class RegistrationNotFoundException extends RuntimeException {

    /**
     * Constructor với thông báo lỗi.
     *
     * @param accountId UUID của hồ sơ không tìm thấy
     */
    public RegistrationNotFoundException(String accountId) {
        super("Không tìm thấy hồ sơ đăng ký với ID: " + accountId);
    }
}
