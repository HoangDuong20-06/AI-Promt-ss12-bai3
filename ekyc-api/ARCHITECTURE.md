# KIẾN TRÚC HỆ THỐNG eKYC API - ABC BANK

## Kiến trúc tổng quan (3-Layer Architecture)

```mermaid
flowchart TB
    subgraph "Client Layer"
        Mobile[Mobile App<br/>iOS/Android]
        Web[Web Browser]
    end

    subgraph "API Layer (Controller)"
        POST["POST /api/v1/ekyc/registrations<br/>RegistrationController"]
        GET["GET /api/v1/ekyc/registrations/{id}<br/>RegistrationController"]
    end

    subgraph "Service Layer (Business Logic)"
        Service["RegistrationService<br/>(Interface)"]
        Impl["RegistrationServiceImpl<br/>(Implementation)"]
        Valid["Validation<br/>@Valid + Custom Annotations"]
        Exception["GlobalExceptionHandler<br/>@ControllerAdvice"]
    end

    subgraph "Data Access Layer"
        Repo["AccountRegistrationRepository<br/>(JpaRepository)"]
    end

    subgraph "Database"
        DB["H2 / PostgreSQL<br/>account_registrations"]
    end

    %% Client -> API
    Mobile --> POST
    Mobile --> GET
    Web --> POST
    Web --> GET

    %% API -> Service
    POST --> Service
    GET --> Service
    Service --> Impl

    %% Service internals
    Impl --> Valid
    Impl --> Exception

    %% Service -> Repository
    Impl --> Repo

    %% Repository -> Database
    Repo --> DB
```

## Luồng xử lý Request/Response

```mermaid
sequenceDiagram
    participant Client as Client App
    participant Controller as RegistrationController
    participant Service as RegistrationServiceImpl
    participant Repository as AccountRegistrationRepository
    participant DB as Database (H2)

    Client->>Controller: POST /ekyc/registrations<br/>{fullName, phone, email, citizenId}
    
    Controller->>Controller: @Valid kiểm tra định dạng<br/>- fullName: @NotBlank<br/>- phone: @Pattern(10 số)<br/>- email: @Email (optional)<br/>- citizenId: @Pattern(12 số)
    
    alt Validation thất bại
        Controller->>Client: 400 Bad Request<br/>ErrorResponse
    end

    Controller->>Service: registerAccount(request)
    
    Service->>Repository: existsByCitizenId(citizenId)
    Repository->>DB: SELECT COUNT(*) WHERE citizen_id = ?
    DB-->>Repository: Kết quả
    
    alt CitizenId đã tồn tại
        Service->>Service: Throw DuplicateRegistrationException
        Service->>Client: 409 Conflict<br/>ErrorResponse
    end

    Service->>Service: Tạo AccountRegistration entity<br/>(@PrePersist sinh UUID, accountNumber, PENDING)
    Service->>Repository: save(entity)
    Repository->>DB: INSERT INTO account_registrations
    DB-->>Repository: Saved entity
    Repository-->>Service: AccountRegistration

    Service->>Service: toResponse(entity) -> RegistrationResponse
    Service-->>Controller: RegistrationResponse

    Controller-->>Client: 201 Created<br/>{accountId, accountNumber, status: "PENDING", message}
```

## Cấu trúc package

```
com.abcbank.ekyc
├── EKYCApplication.java              # Main class khởi động Spring Boot
├── controller/
│   └── RegistrationController.java   # REST API endpoints
├── dto/
│   ├── request/
│   │   └── RegistrationRequest.java  # Request DTO + Validation
│   └── response/
│       ├── RegistrationResponse.java # Response DTO
│       └── ErrorResponse.java        # Response lỗi chuẩn hóa
├── entity/
│   └── AccountRegistration.java      # JPA Entity
├── enums/
│   └── RegistrationStatus.java       # PENDING / ACTIVE / REJECTED
├── exception/
│   ├── DuplicateRegistrationException.java
│   ├── RegistrationNotFoundException.java
│   └── GlobalExceptionHandler.java   # Xử lý exception toàn cục
├── repository/
│   └── AccountRegistrationRepository.java  # JPA Repository
└── service/
    ├── RegistrationService.java       # Interface
    └── impl/
        └── RegistrationServiceImpl.java  # Triển khai nghiệp vụ
```

## Công nghệ sử dụng

| Thành phần | Công nghệ | Mục đích |
|:---|:---|:---|
| Framework | Spring Boot 3.2.5 | Xây dựng REST API |
| Ngôn ngữ | Java 17 | Ngôn ngữ lập trình |
| ORM | Spring Data JPA + Hibernate | Tương tác database |
| Database | H2 (dev) / PostgreSQL (prod) | Lưu trữ dữ liệu |
| Build tool | Gradle | Quản lý dependency |
| Validation | Jakarta Validation API | Kiểm tra dữ liệu đầu vào |
| Lombok | (có thể dùng optional) | Giảm boilerplate code |
