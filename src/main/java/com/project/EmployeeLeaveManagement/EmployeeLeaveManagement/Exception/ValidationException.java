package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ValidationException extends BusinessException {

    private final Map<String,String> errors;

    public ValidationException(String message) {
        super(message,"VALIDATION_ERROR");
        this.errors = new HashMap<>();
    }

    public ValidationException(String message, Map<String,String> errors) {
        super(message,"VALIDATION_ERROR");
        this.errors = errors;
    }
}
