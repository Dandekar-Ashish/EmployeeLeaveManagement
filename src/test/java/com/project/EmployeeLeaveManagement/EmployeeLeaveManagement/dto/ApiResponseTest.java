package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTest {

    @Test
    void successWithData_shouldReturnSuccessResponseWithDefaultMessage() {
        Integer data = 42;

        ApiResponse<Integer> response = ApiResponse.success(data);

        assertTrue(response.isSuccess());
        assertEquals("Operation Completed Successfully", response.getMessage());
        assertEquals(42, response.getData());
        assertNull(response.getErrorCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void successWithDataAndMessage_shouldReturnSuccessResponseWithCustomMessage() {
        Integer data = 99;
        String message = "Custom success message";

        ApiResponse<Integer> response = ApiResponse.success(data, message);

        assertTrue(response.isSuccess());
        assertEquals("Custom success message", response.getMessage());
        assertEquals(99, response.getData());
        assertNull(response.getErrorCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void successWithMessageOnly_shouldReturnSuccessResponseWithNullData() {
        ApiResponse<String> response = ApiResponse.success("Done");

        assertTrue(response.isSuccess());
        assertEquals("Done", response.getMessage());
        assertNull(response.getData());
        assertNull(response.getErrorCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void errorWithDataMessageAndErrorCode_shouldReturnErrorResponse() {
        String data = "errorDetails";

        ApiResponse<String> response = ApiResponse.error(data, "Something went wrong", "ERR_001");

        assertFalse(response.isSuccess());
        assertEquals("Something went wrong", response.getMessage());
        assertEquals("errorDetails", response.getData());
        assertEquals("ERR_001", response.getErrorCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void errorWithMessageAndErrorCode_shouldReturnErrorResponseWithNullData() {
        ApiResponse<String> response = ApiResponse.error("Not found", "ERR_404");

        assertFalse(response.isSuccess());
        assertEquals("Not found", response.getMessage());
        assertNull(response.getData());
        assertEquals("ERR_404", response.getErrorCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void errorWithMessageOnly_shouldReturnErrorResponseWithDefaultErrorCode() {
        ApiResponse<String> response = ApiResponse.error("Generic error");

        assertFalse(response.isSuccess());
        assertEquals("Generic error", response.getMessage());
        assertNull(response.getData());
        assertEquals("ERROR", response.getErrorCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void timestamp_shouldBeCloseToCurrentTime() {
        LocalDateTime before = LocalDateTime.now().minusSeconds(1);

        ApiResponse<String> response = ApiResponse.success("data");

        LocalDateTime after = LocalDateTime.now().plusSeconds(1);
        assertTrue(response.getTimestamp().isAfter(before));
        assertTrue(response.getTimestamp().isBefore(after));
    }

    @Test
    void noArgsConstructor_shouldCreateEmptyResponse() {
        ApiResponse<String> response = new ApiResponse<>();

        assertFalse(response.isSuccess());
        assertNull(response.getMessage());
        assertNull(response.getData());
        assertNull(response.getErrorCode());
        assertNull(response.getTimestamp());
    }

    @Test
    void allArgsConstructor_shouldSetAllFields() {
        LocalDateTime now = LocalDateTime.now();

        ApiResponse<Integer> response = new ApiResponse<>(true, "msg", 42, "CODE", now);

        assertTrue(response.isSuccess());
        assertEquals("msg", response.getMessage());
        assertEquals(42, response.getData());
        assertEquals("CODE", response.getErrorCode());
        assertEquals(now, response.getTimestamp());
    }
}
