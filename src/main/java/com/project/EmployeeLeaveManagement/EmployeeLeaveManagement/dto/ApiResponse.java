package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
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

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<T>(
                true,
                "Operation Completed Successfully",
                data,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<T>(
                true,
                message,
                data,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<T>(
                true,
                message,
                null,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(T data,String message, String errorCode) {
        return new ApiResponse<T>(
                false,
                message,
                data,
                errorCode,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(String message, String errorCode) {
        return new ApiResponse<T>(
                false,
                message,
                null,
                errorCode,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<T>(
                false,
                message,
                null,
                "ERROR",
                LocalDateTime.now()
        );
    }


}
