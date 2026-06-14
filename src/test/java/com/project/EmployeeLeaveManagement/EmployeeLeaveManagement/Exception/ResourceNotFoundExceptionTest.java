package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void constructorWithMessage_shouldSetMessageAndResourceNotFoundCode() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Employee not found");

        assertEquals("Employee not found", ex.getMessage());
        assertEquals("RESOURCE_NOT_FOUND", ex.getErrorCode());
    }

    @Test
    void constructorWithResourceNameFieldAndValue_shouldFormatMessage() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Employee", "id", 42L);

        assertEquals("Employee is not found with id : '42'", ex.getMessage());
        assertEquals("RESOURCE_NOT_FOUND", ex.getErrorCode());
    }

    @Test
    void constructorWithStringValue_shouldFormatMessageCorrectly() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Employee", "empId", "EMP001");

        assertEquals("Employee is not found with empId : 'EMP001'", ex.getMessage());
        assertEquals("RESOURCE_NOT_FOUND", ex.getErrorCode());
    }

    @Test
    void shouldExtendBusinessException() {
        ResourceNotFoundException ex = new ResourceNotFoundException("not found");

        assertInstanceOf(BusinessException.class, ex);
        assertInstanceOf(RuntimeException.class, ex);
    }
}
