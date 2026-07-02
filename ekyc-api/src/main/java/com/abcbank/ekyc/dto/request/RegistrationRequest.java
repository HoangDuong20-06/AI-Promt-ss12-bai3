package com.abcbank.ekyc.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * DTO nhận dữ liệu đăng ký tài khoản từ client.
 * Chứa các annotation validation để kiểm tra dữ liệu đầu vào.
 */
public class RegistrationRequest {

    /** Họ và tên đầy đủ của khách hàng (bắt buộc) */
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    /** Số điện thoại di động 10 số (bắt buộc, theo đầu số Việt Nam) */
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^0[0-9]{9}$", message = "Số điện thoại phải có 10 số, bắt đầu bằng số 0")
    private String phone;

    /** Địa chỉ email (không bắt buộc, nhưng nếu nhập phải đúng định dạng) */
    @Email(message = "Email không đúng định dạng")
    private String email;

    /** Số CCCD gắn chip 12 số (bắt buộc) */
    @NotBlank(message = "Số CCCD không được để trống")
    @Pattern(regexp = "^[0-9]{12}$", message = "Số CCCD phải gồm đúng 12 chữ số")
    private String citizenId;

    // ===== Getters & Setters =====

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String citizenId) {
        this.citizenId = citizenId;
    }
}
