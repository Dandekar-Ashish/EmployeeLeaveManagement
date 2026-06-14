package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ValidationExceptionTest {

    @Test
    void constructorWithMessage_shouldSetMessageAndNullErrors() {
        ValidationException ex = new ValidationException("Validation failed");

        assertEquals("Validation failed", ex.getMessage());
        assertEquals("VALIDATION_ERROR", ex.getErrorCode());
        assertNull(ex.getErrors());
    }

    @Test
    void constructorWithMessageAndErrors_shouldSetBoth() {
        Map<String, String> errors = new HashMap<>();
        errors.put("email", "invalid email format");
        errors.put("firstName", "must not be blank");

        ValidationException ex = new ValidationException("Validation failed", errors);

        assertEquals("Validation failed", ex.getMessage());
        assertEquals("VALIDATION_ERROR", ex.getErrorCode());
        assertNotNull(ex.getErrors());
        assertEquals(2, ex.getErrors().size());
        assertEquals("invalid email format", ex.getErrors().get("email"));
        assertEquals("must not be blank", ex.getErrors().get("firstName"));
    }

    @Test
    void constructorWithEmptyErrorsMap_shouldSetEmptyMap() {
        Map<String, String> errors = new HashMap<>();

        ValidationException ex = new ValidationException("No fields", errors);

        assertNotNull(ex.getErrors());
        assertTrue(ex.getErrors().isEmpty());
    }

    @Test
    void shouldExtendBusinessException() {
        ValidationException ex = new ValidationException("test");

        assertInstanceOf(BusinessException.class, ex);
        assertInstanceOf(RuntimeException.class, ex);
    }
}
