package com.abcbank.ekyc.entity;

import com.abcbank.ekyc.enums.RegistrationStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entity đại diện cho hồ sơ đăng ký mở tài khoản eKYC.
 * Lưu trữ thông tin khách hàng và trạng thái xử lý.
 */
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

    /**
     * Tự động gán giá trị mặc định trước khi persist lần đầu.
     * - Sinh accountId dạng UUID
     * - Sinh accountNumber theo format 1900 + 8 số ngẫu nhiên
     * - Gán trạng thái khởi tạo là PENDING
     * - Gán thời gian tạo
     */
    @PrePersist
    public void prePersist() {
        if (this.accountId == null) {
            this.accountId = UUID.randomUUID().toString();
        }
        if (this.accountNumber == null) {
            // Format: 1900 + 8 chữ số ngẫu nhiên (tổng 12 số)
            long randomSuffix = (long) (Math.random() * 100_000_000L);
            this.accountNumber = "1900" + String.format("%08d", randomSuffix);
        }
        if (this.status == null) {
            this.status = RegistrationStatus.PENDING;
        }
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Cập nhật thời gian sửa đổi trước khi update entity.
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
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

    public RegistrationStatus getStatus() {
        return status;
    }

    public void setStatus(RegistrationStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
