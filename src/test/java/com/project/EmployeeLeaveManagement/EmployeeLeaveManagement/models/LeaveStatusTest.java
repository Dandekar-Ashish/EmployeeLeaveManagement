package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LeaveStatusTest {

    @Test
    void shouldHaveFourValues() {
        assertEquals(4, LeaveStatus.values().length);
    }

    @Test
    void shouldContainPending() {
        assertEquals(LeaveStatus.PENDING, LeaveStatus.valueOf("PENDING"));
    }

    @Test
    void shouldContainApproved() {
        assertEquals(LeaveStatus.APPROVED, LeaveStatus.valueOf("APPROVED"));
    }

    @Test
    void shouldContainRejected() {
        assertEquals(LeaveStatus.REJECTED, LeaveStatus.valueOf("REJECTED"));
    }

    @Test
    void shouldContainCancelled() {
        assertEquals(LeaveStatus.CANCELLED, LeaveStatus.valueOf("CANCELLED"));
    }

    @Test
    void valueOf_withInvalidName_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> LeaveStatus.valueOf("INVALID"));
    }
}
