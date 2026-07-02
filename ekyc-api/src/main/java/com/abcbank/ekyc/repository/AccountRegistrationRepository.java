package com.abcbank.ekyc.repository;

import com.abcbank.ekyc.entity.AccountRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository quản lý thao tác với bảng account_registrations.
 * Kế thừa JpaRepository để có sẵn các phương thức CRUD cơ bản.
 */
@Repository
public interface AccountRegistrationRepository extends JpaRepository<AccountRegistration, String> {

    /**
     * Tìm hồ sơ đăng ký theo số CCCD.
     * Dùng để kiểm tra trùng lặp citizenId trước khi tạo mới.
     *
     * @param citizenId Số CCCD cần tra cứu
     * @return Optional chứa AccountRegistration nếu tìm thấy
     */
    Optional<AccountRegistration> findByCitizenId(String citizenId);

    /**
     * Kiểm tra số CCCD đã tồn tại trong hệ thống chưa.
     *
     * @param citizenId Số CCCD cần kiểm tra
     * @return true nếu đã tồn tại, false nếu chưa
     */
    boolean existsByCitizenId(String citizenId);
}
