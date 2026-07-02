package com.abcbank.ekyc.exception;

/**
 * Exception ném ra khi phát hiện số CCCD đã tồn tại trong hệ thống.
 * Theo Business Rule BR-001: Một CCCD chỉ được mở tối đa một CIF/tài khoản.
 */
public class DuplicateRegistrationException extends RuntimeException {

    /**
     * Constructor với thông báo lỗi.
     *
     * @param citizenId Số CCCD bị trùng
     */
    public DuplicateRegistrationException(String citizenId) {
        super("Số CCCD " + citizenId + " đã được đăng ký tài khoản trước đó");
    }
}
