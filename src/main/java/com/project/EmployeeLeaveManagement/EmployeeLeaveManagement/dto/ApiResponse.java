package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private String errorCode;
    private LocalDateTime timestamp;

    private static <T> ApiResponse<T> of(boolean success, String message, T data, String errorCode) {
        return new ApiResponse<>(success, message, data, errorCode, LocalDateTime.now());
    }

    public static <T> ApiResponse<T> success(T data) {
        return of(true, "Operation Completed Successfully", data, null);
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return of(true, message, data, null);
    }

    public static <T> ApiResponse<T> success(String message) {
        return of(true, message, null, null);
    }

    public static <T> ApiResponse<T> error(T data, String message, String errorCode) {
        return of(false, message, data, errorCode);
    }

    public static <T> ApiResponse<T> error(String message, String errorCode) {
        return of(false, message, null, errorCode);
    }

    public static <T> ApiResponse<T> error(String message) {
        return of(false, message, null, "ERROR");
    }
}
