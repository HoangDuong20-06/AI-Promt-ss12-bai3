package com.abcbank.ekyc.enums;

/**
 * Enum định nghĩa các trạng thái của hồ sơ đăng ký eKYC.
 * 
 * PENDING  : Hồ sơ mới tạo, chờ xác thực các bước tiếp theo (OCR, Face, AML...)
 * ACTIVE   : Hồ sơ đã được phê duyệt hoàn toàn, tài khoản đã kích hoạt
 * REJECTED : Hồ sơ bị từ chối (do không đạt kiểm tra hoặc bị hủy)
 */
public enum RegistrationStatus {

    PENDING,
    ACTIVE,
    REJECTED
}
