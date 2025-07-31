package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String message) {
        super(message, "RESOURCE_NOT_FOUND");
    }

    public ResourceNotFoundException(String resourceName, String fieldName, Object value) {
        super(String.format("%s is not found with %s : '%s'", resourceName, fieldName, value), "RESOURCE_NOT_FOUND");
    }
}
