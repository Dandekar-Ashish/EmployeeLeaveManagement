package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusinessExceptionTest {

    @Test
    void constructorWithMessage_shouldSetMessageAndDefaultErrorCode() {
        BusinessException ex = new BusinessException("Something failed");

        assertEquals("Something failed", ex.getMessage());
        assertEquals("BusinessException", ex.getErrorCode());
        assertNull(ex.getCause());
    }

    @Test
    void constructorWithMessageAndErrorCode_shouldSetBoth() {
        BusinessException ex = new BusinessException("Bad request", "BAD_REQUEST");

        assertEquals("Bad request", ex.getMessage());
        assertEquals("BAD_REQUEST", ex.getErrorCode());
        assertNull(ex.getCause());
    }

    @Test
    void constructorWithMessageAndCause_shouldSetMessageCauseAndDefaultCode() {
        RuntimeException cause = new RuntimeException("root cause");

        BusinessException ex = new BusinessException("Wrapped error", cause);

        assertEquals("Wrapped error", ex.getMessage());
        assertEquals("BusinessException", ex.getErrorCode());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void constructorWithMessageErrorCodeAndCause_shouldSetAll() {
        IllegalArgumentException cause = new IllegalArgumentException("invalid");

        BusinessException ex = new BusinessException("Validation failed", "VALIDATION", cause);

        assertEquals("Validation failed", ex.getMessage());
        assertEquals("VALIDATION", ex.getErrorCode());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void shouldBeRuntimeException() {
        BusinessException ex = new BusinessException("test");

        assertInstanceOf(RuntimeException.class, ex);
    }
}
