package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateLeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.LeaveRequestDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveType;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.LeaveRequestService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LeaveRequestImplTest {

    private LeaveRequestService leaveRequestService;

    @BeforeEach
    void setUp() {
        leaveRequestService = new LeaveRequestImpl();
    }

    @Test
    void getAllLeaveRequests_shouldReturnEmptyList() {
        List<LeaveRequestDto> result = leaveRequestService.getAllLeaveRequests();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void getLeaveRequestById_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.getLeaveRequestById(1L);

        assertNull(result);
    }

    @Test
    void getLeaveRequestById_withNullId_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.getLeaveRequestById(null);

        assertNull(result);
    }

    @Test
    void getLeaveRequestByEmployeeId_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.getLeaveRequestByEmployeeId("EMP001");

        assertNull(result);
    }

    @Test
    void getLeaveRequestByEmployeeId_withNullId_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.getLeaveRequestByEmployeeId(null);

        assertNull(result);
    }

    @Test
    void getPendingRequests_shouldReturnEmptyList() {
        List<LeaveRequestDto> result = leaveRequestService.getPendingRequests();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void createLeaveRequest_shouldReturnNull() {
        CreateLeaveRequest request = new CreateLeaveRequest(
                1L,
                LocalDate.of(2024, 3, 1),
                LocalDate.of(2024, 3, 5),
                "Vacation",
                LeaveType.PERSONAL
        );

        LeaveRequestDto result = leaveRequestService.createLeaveRequest(request);

        assertNull(result);
    }

    @Test
    void createLeaveRequest_withNullRequest_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.createLeaveRequest(null);

        assertNull(result);
    }

    @Test
    void approveLeaveRequest_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.approveLeaveRequest(1L, "manager@test.com", "Approved");

        assertNull(result);
    }

    @Test
    void approveLeaveRequest_withNullParams_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.approveLeaveRequest(null, null, null);

        assertNull(result);
    }

    @Test
    void rejectLeaveRequest_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.rejectLeaveRequest(1L, "manager@test.com", "Insufficient leave balance");

        assertNull(result);
    }

    @Test
    void rejectLeaveRequest_withNullParams_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.rejectLeaveRequest(null, null, null);

        assertNull(result);
    }

    @Test
    void cancelLeaveRequest_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.cancelLeaveRequest(1L, "employee@test.com", "Plans changed");

        assertNull(result);
    }

    @Test
    void cancelLeaveRequest_withNullParams_shouldReturnNull() {
        LeaveRequestDto result = leaveRequestService.cancelLeaveRequest(null, null, null);

        assertNull(result);
    }

    @Test
    void getLeaveRequestsByDateRange_shouldReturnEmptyList() {
        LocalDate start = LocalDate.of(2024, 1, 1);
        LocalDate end = LocalDate.of(2024, 12, 31);

        List<LeaveRequestDto> result = leaveRequestService.getLeaveRequestsByDateRange(start, end);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void getLeaveRequestsByDateRange_withNullDates_shouldReturnEmptyList() {
        List<LeaveRequestDto> result = leaveRequestService.getLeaveRequestsByDateRange(null, null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void deleteLeaveRequest_shouldReturnFalse() {
        boolean result = leaveRequestService.deleteLeaveRequest(1L);

        assertFalse(result);
    }

    @Test
    void deleteLeaveRequest_withNullId_shouldReturnFalse() {
        boolean result = leaveRequestService.deleteLeaveRequest(null);

        assertFalse(result);
    }
}
