package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LeaveTypeTest {

    @Test
    void shouldHaveFiveValues() {
        assertEquals(5, LeaveType.values().length);
    }

    @Test
    void shouldContainSick() {
        assertEquals(LeaveType.SICK, LeaveType.valueOf("SICK"));
    }

    @Test
    void shouldContainPersonal() {
        assertEquals(LeaveType.PERSONAL, LeaveType.valueOf("PERSONAL"));
    }

    @Test
    void shouldContainMaternity() {
        assertEquals(LeaveType.MATERNITY, LeaveType.valueOf("MATERNITY"));
    }

    @Test
    void shouldContainPaternity() {
        assertEquals(LeaveType.PATERNITY, LeaveType.valueOf("PATERNITY"));
    }

    @Test
    void shouldContainUnpaid() {
        assertEquals(LeaveType.UNPAID, LeaveType.valueOf("UNPAID"));
    }

    @Test
    void valueOf_withInvalidName_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> LeaveType.valueOf("INVALID"));
    }
}
