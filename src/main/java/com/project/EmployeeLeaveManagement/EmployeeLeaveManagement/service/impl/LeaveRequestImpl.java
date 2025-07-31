package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateLeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.LeaveRequestDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.LeaveRequestService;

import java.time.LocalDate;
import java.util.List;

public class LeaveRequestImpl implements LeaveRequestService {
    @Override
    public List<LeaveRequestDto> getAllLeaveRequests() {
        return List.of();
    }

    @Override
    public LeaveRequestDto getLeaveRequestById(Long id) {
        return null;
    }

    @Override
    public LeaveRequestDto getLeaveRequestByEmployeeId(String empId) {
        return null;
    }

    @Override
    public List<LeaveRequestDto> getPendingRequests() {
        return List.of();
    }

    @Override
    public LeaveRequestDto createLeaveRequest(CreateLeaveRequest leaveRequest) {
        return null;
    }

    @Override
    public LeaveRequestDto approveLeaveRequest(Long id, String approvedBy, String comments) {
        return null;
    }

    @Override
    public LeaveRequestDto rejectLeaveRequest(Long id, String rejectedBy, String comments) {
        return null;
    }

    @Override
    public LeaveRequestDto cancelLeaveRequest(Long id, String cancelledBy, String comments) {
        return null;
    }

    @Override
    public List<LeaveRequestDto> getLeaveRequestsByDateRange(LocalDate startDate, LocalDate endDate) {
        return List.of();
    }

    @Override
    public boolean deleteLeaveRequest(Long id) {
        return false;
    }
}
