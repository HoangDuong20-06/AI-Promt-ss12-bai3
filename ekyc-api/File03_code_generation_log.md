# FILE 03: NHẬT KÝ QUÁ TRÌNH SINH CODE BẰNG AI

> Dự án: eKYC API - ABC Bank
> Công cụ: Antigravity (AI-Assisted Development)
> Ngày: 03/07/2026

---

## 1. TỔNG QUAN QUY TRÌNH

```
[Prompt 1]                         [Prompt 2]                        [Prompt 3]
Sinh code từ SRS          -->      Render Mermaid Diagram    -->      Bổ sung tính năng
(15 files Spring Boot)              (Architecture Diagram)            (GET endpoint + Validation)
```

## 2. NHẬT KÝ CHI TIẾT TỪNG BƯỚC

### Bước 1: Gửi Prompt khởi tạo toàn bộ dự án

**Prompt gửi:**
```
"Bạn là Senior Backend Developer 10+ năm kinh nghiệm...
Hãy tạo đầy đủ dự án Spring Boot 3.2.x, Java 17, Gradle cho chức năng
Đăng ký mở tài khoản eKYC với input: fullName, phone, email, citizenId
và output: accountId, accountNumber, status..."

[Tail File 01_prompt_code.md để xem prompt đầy đủ]
```

**Kết quả:**
- Đã sinh 15 file mã nguồn (build.gradle, application.yml, Entity, DTO, Repository, Service Interface + Impl, Controller, Exception Handler)
- Cấu trúc 3-layer: Controller -> Service -> Repository
- Validation đầy đủ: @NotBlank, @Email, @Pattern cho citizenId 12 số, phone 10 số
- Entity có @PrePersist tự sinh UUID, accountNumber, status PENDING
- GlobalExceptionHandler với @ControllerAdvice

---

### Bước 2: Yêu cầu bổ sung JavaDoc + Comment tiếng Việt

**Yêu cầu:**
```
"Thêm JavaDoc cho tất cả class, method, field.
Comment tiếng Việt cho các đoạn logic nghiệp vụ quan trọng."
```

**Kết quả:**
- Mỗi class có JavaDoc header mô tả mục đích
- Mỗi method trong Service và Controller có @param, @return, @throws
- Logic kiểm tra trùng lặp citizenId được comment bằng tiếng Việt
- Các bước trong prePersist được comment rõ ràng

---

### Bước 3: Yêu cầu sinh Architecture Diagram

**Yêu cầu:**
```
"Hãy vẽ sơ đồ kiến trúc 3-layer cho hệ thống eKYC bằng Mermaid.
Mô tả luồng Client -> Controller -> Service -> Repository -> Database."
```

**Kết quả:**
- Sơ đồ flowchart TB với 5 layer: Client -> API Controller -> Service -> Repository -> Database
- Sơ đồ sequence diagram mô tả chi tiết luồng request/response
- File ARCHITECTURE.md với đầy đủ mô tả

---

### Bước 4: Yêu cầu thêm endpoint GET tra cứu

**Yêu cầu:**
```
"Thêm endpoint GET /api/v1/ekyc/registrations/{accountId}
- Input: accountId (UUID)
- Output: RegistrationResponse
- Nếu không tìm thấy -> 404 + ErrorResponse"
```

**Kết quả:**
- Thêm method `getRegistrationById()` trong RegistrationService interface
- Triển khai trong RegistrationServiceImpl: `findById()` -> `orElseThrow()`
- Thêm RegistrationNotFoundException + xử lý trong GlobalExceptionHandler
- Thêm `@GetMapping("/{accountId}")` trong Controller

---

### Bước 5: Yêu cầu render Mermaid ra PNG

**Yêu cầu:**
```
"Render sơ đồ kiến trúc Mermaid ra ảnh PNG bằng mmdc."
```

**Kết quả:**
- Cài đặt @mermaid-js/mermaid-cli
- Render thành công file architecture.png (scale 2x, white background)

---

## 3. CÁC FILE ĐÃ TẠO

| STT | File | Số dòng | Mục đích |
|:---|:---|:---|:---|
| 1 | `build.gradle` | 28 | Cấu hình dependencies |
| 2 | `settings.gradle` | 1 | Tên project |
| 3 | `application.yml` | 33 | Cấu hình ứng dụng |
| 4 | `EKYCApplication.java` | 12 | Main class |
| 5 | `RegistrationStatus.java` | 9 | Enum trạng thái |
| 6 | `AccountRegistration.java` | 105 | JPA Entity |
| 7 | `RegistrationRequest.java` | 47 | Request DTO + Validation |
| 8 | `RegistrationResponse.java` | 42 | Response DTO |
| 9 | `ErrorResponse.java` | 38 | Error DTO |
| 10 | `AccountRegistrationRepository.java` | 14 | JPA Repository |
| 11 | `RegistrationService.java` | 12 | Service Interface |
| 12 | `RegistrationServiceImpl.java` | 68 | Service Implementation |
| 13 | `DuplicateRegistrationException.java` | 10 | Exception trùng CCCD |
| 14 | `RegistrationNotFoundException.java` | 10 | Exception không tìm thấy |
| 15 | `GlobalExceptionHandler.java` | 64 | Xử lý exception toàn cục |
| 16 | `RegistrationController.java` | 42 | REST Controller |
| 17 | `ARCHITECTURE.md` | 85 | Tài liệu kiến trúc |
| 18 | `architecture.png` | - | Sơ đồ kiến trúc (PNG) |

---

## 4. VÍ DỤ KẾT QUẢ API

### 4.1 Đăng ký thành công

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/ekyc/registrations \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Nguyễn Văn A",
    "phone": "0912345678",
    "email": "nguyenvana@email.com",
    "citizenId": "079123456789"
  }'
```

**Response (201 Created):**
```json
{
  "accountId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "accountNumber": "190012345678",
  "status": "PENDING",
  "message": "Đăng ký tài khoản thành công. Vui lòng hoàn tất các bước xác thực eKYC."
}
```

### 4.2 Lỗi Validation

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/ekyc/registrations \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "",
    "phone": "12345",
    "citizenId": "123"
  }'
```

**Response (400 Bad Request):**
```json
{
  "status": 400,
  "errorCode": "VALIDATION_ERROR",
  "message": "Họ tên không được để trống; Số điện thoại phải có 10 số, bắt đầu bằng số 0; Số CCCD phải gồm đúng 12 chữ số",
  "timestamp": "2026-07-03T12:00:00",
  "path": "/api/v1/ekyc/registrations"
}
```

### 4.3 Lỗi trùng CCCD

**Response (409 Conflict):**
```json
{
  "status": 409,
  "errorCode": "DUPLICATE_CITIZEN_ID",
  "message": "Số CCCD 079123456789 đã được đăng ký tài khoản trước đó",
  "timestamp": "2026-07-03T12:00:05",
  "path": "/api/v1/ekyc/registrations"
}
```

---

## 5. KIẾN TRÚC HỆ THỐNG

Sơ đồ kiến trúc 3-layer đã được render tại `diagrams/architecture.png`:

![Architecture Diagram](diagrams/architecture.png)

```
Client (Mobile/Web)
    │
    ▼
┌─────────────────────────────────────┐
│  API Layer (Controller)             │
│  POST /api/v1/ekyc/registrations    │
│  GET  /api/v1/ekyc/registrations/id │
└─────────────────────────────────────┘
    │
    ▼
┌─────────────────────────────────────┐
│  Service Layer (Business Logic)     │
│  - RegistrationService (Interface)  │
│  - RegistrationServiceImpl          │
│  - Validation (@Valid)              │
│  - GlobalExceptionHandler           │
└─────────────────────────────────────┘
    │
    ▼
┌─────────────────────────────────────┐
│  Data Access Layer (Repository)     │
│  AccountRegistrationRepository      │
└─────────────────────────────────────┘
    │
    ▼
┌─────────────────────────────────────┐
│  Database (H2/PostgreSQL)           │
│  account_registrations table        │
└─────────────────────────────────────┘
```
