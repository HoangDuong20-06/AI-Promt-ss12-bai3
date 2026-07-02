package com.abcbank.ekyc.dto.response;

import java.time.LocalDateTime;

/**
 * DTO chuẩn hóa phản hồi lỗi cho toàn bộ API.
 * Đảm bảo client nhận được cấu trúc lỗi thống nhất.
 */
public class ErrorResponse {

    /** Mã HTTP status */
    private int status;

    /** Mã lỗi nội bộ */
    private String errorCode;

    /** Thông báo lỗi cho client */
    private String message;

    /** Thời điểm xảy ra lỗi */
    private LocalDateTime timestamp;

    /** Đường dẫn API gây ra lỗi */
    private String path;

    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Constructor với các thông tin cơ bản.
     *
     * @param status    HTTP status code
     * @param errorCode Mã lỗi nội bộ
     * @param message   Thông báo lỗi
     * @param path      Đường dẫn API
     */
    public ErrorResponse(int status, String errorCode, String message, String path) {
        this.status = status;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.path = path;
    }

    // ===== Getters & Setters =====

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
