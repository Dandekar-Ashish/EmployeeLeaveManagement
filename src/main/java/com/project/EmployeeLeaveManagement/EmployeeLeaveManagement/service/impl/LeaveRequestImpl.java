package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateLeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.LeaveRequestDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.LeaveRequestService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeaveRequestImpl implements LeaveRequestService {
    @Override
    public List<LeaveRequestDto> getAllLeaveRequests() {
        throw new UnsupportedOperationException("getAllLeaveRequests is not yet implemented");
    }

    @Override
    public LeaveRequestDto getLeaveRequestById(Long id) {
        throw new UnsupportedOperationException("getLeaveRequestById is not yet implemented");
    }

    @Override
    public LeaveRequestDto getLeaveRequestByEmployeeId(String empId) {
        throw new UnsupportedOperationException("getLeaveRequestByEmployeeId is not yet implemented");
    }

    @Override
    public List<LeaveRequestDto> getPendingRequests() {
        throw new UnsupportedOperationException("getPendingRequests is not yet implemented");
    }

    @Override
    public LeaveRequestDto createLeaveRequest(CreateLeaveRequest leaveRequest) {
        throw new UnsupportedOperationException("createLeaveRequest is not yet implemented");
    }

    @Override
    public LeaveRequestDto approveLeaveRequest(Long id, String approvedBy, String comments) {
        throw new UnsupportedOperationException("approveLeaveRequest is not yet implemented");
    }

    @Override
    public LeaveRequestDto rejectLeaveRequest(Long id, String rejectedBy, String comments) {
        throw new UnsupportedOperationException("rejectLeaveRequest is not yet implemented");
    }

    @Override
    public LeaveRequestDto cancelLeaveRequest(Long id, String cancelledBy, String comments) {
        throw new UnsupportedOperationException("cancelLeaveRequest is not yet implemented");
    }

    @Override
    public List<LeaveRequestDto> getLeaveRequestsByDateRange(LocalDate startDate, LocalDate endDate) {
        throw new UnsupportedOperationException("getLeaveRequestsByDateRange is not yet implemented");
    }

    @Override
    public boolean deleteLeaveRequest(Long id) {
        throw new UnsupportedOperationException("deleteLeaveRequest is not yet implemented");
    }
}
