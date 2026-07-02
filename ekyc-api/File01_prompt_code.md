# FILE 01: PROMPT SINH MÃ NGUỒN SPRING BOOT API eKYC

---

## PROMPT GỐC (Sinh toàn bộ mã nguồn từ SRS)

```
Vai trò: Bạn là Senior Backend Developer với 10+ năm kinh nghiệm Java, Spring Boot, Microservices trong lĩnh vực FinTech/Ngân hàng.

Bối cảnh: Dự án eKYC của ABC Bank. Tài liệu SRS đã được phê duyệt ở Bài 02. 
Nhiệm vụ: Xây dựng API Backend cho chức năng "Đăng ký mở tài khoản cơ bản" (Basic Account Registration).

Yêu cầu từ SRS:
- Input: fullName (Họ tên), phone (Số điện thoại), email, citizenId (Số CCCD 12 số)
- Output: accountId (UUID), accountNumber (số tài khoản tự sinh), status (PENDING / ACTIVE)
- Quy trình: Khách hàng gửi thông tin -> Hệ thống validate -> Lưu DB -> Trả về thông tin tài khoản (status = PENDING)
- Business Rules: 
  - Mỗi citizenId chỉ được đăng ký một tài khoản (kiểm tra trùng)
  - citizenId phải đúng 12 số
  - Số điện thoại phải đúng 10 số
  - Email phải đúng định dạng (không bắt buộc)

Yêu cầu kỹ thuật:
1. Kiến trúc 3 lớp: Controller -> Service -> Repository/Entity
2. Spring Boot 3.2.x, Java 17, Gradle, Spring Data JPA + H2 Database (dev)
3. DTO riêng cho Request và Response
4. Validation: @NotBlank, @Email, @Pattern cho citizenId (12 số) và phone (10 số)
5. Custom Exception + Global Exception Handler (@ControllerAdvice)
6. Entity có các trạng thái: PENDING, ACTIVE, REJECTED
7. Tự sinh accountNumber theo format: 1900 + random 8 digits
8. Tự sinh accountId UUID
9. API endpoint: POST /api/v1/ekyc/registrations
10. JavaDoc cho tất cả class/method, comment tiếng Việt cho logic nghiệp vụ

Hãy tạo đầy đủ các file sau (mỗi file trong code block riêng):
1. build.gradle
2. settings.gradle
3. application.yml
4. EKYCApplication.java (main class)
5. RegistrationStatus.java (enum)
6. AccountRegistration.java (entity)
7. RegistrationRequest.java (DTO request)
8. RegistrationResponse.java (DTO response)
9. AccountRegistrationRepository.java (repository)
10. RegistrationService.java (service interface)
11. RegistrationServiceImpl.java (service implementation)
12. RegistrationController.java (controller)
13. DuplicateRegistrationException.java (custom exception)
14. GlobalExceptionHandler.java (exception handler)
15. ErrorResponse.java (DTO lỗi)

Đảm bảo mã nguồn sạch, đúng chuẩn, có đầy đủ JavaDoc và comment.
```

---

## PROMPT BỔ SUNG 1: Sinh Architecture Diagram

```
Hãy vẽ sơ đồ kiến trúc (Architecture Diagram) cho hệ thống eKYC ABC Bank bằng Mermaid.
Sơ đồ mô tả luồng đi từ Client -> Controller -> Service -> Repository -> Database
và các thành phần liên quan như Validation, Exception Handler.

Sử dụng flowchart TD hoặc graph TB.
Chú thích rõ ràng từng tầng (Layer).
```

---

## PROMPT BỔ SUNG 2: Thêm tính năng kiểm tra trùng lặp

```
Bổ sung vào RegistrationServiceImpl:
- Trước khi lưu, kiểm tra citizenId đã tồn tại trong DB chưa.
- Nếu đã tồn tại, ném DuplicateRegistrationException với message: 
  "Số CCCD {citizenId} đã được đăng ký tài khoản trước đó"
- GlobalExceptionHandler bắt exception này và trả về HTTP 409 Conflict.
```

---

## PROMPT BỔ SUNG 3: Thêm API tra cứu thông tin đăng ký

```
Thêm endpoint GET /api/v1/ekyc/registrations/{accountId}
- Input: accountId (UUID)
- Output: RegistrationResponse (giống response của POST)
- Nếu không tìm thấy -> HTTP 404 + ErrorResponse
Thêm vào RegistrationService interface và impl.
Thêm vào Controller.
```
