package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateLeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.LeaveRequestDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveStatus;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestService {
    List<LeaveRequestDto> getAllLeaveRequests();
    LeaveRequestDto getLeaveRequestById(Long id);
    List<LeaveRequestDto> getLeaveRequestsByEmployeeId(String empId);
    List<LeaveRequestDto> getPendingRequests();
    LeaveRequestDto createLeaveRequest(CreateLeaveRequest leaveRequest);
    LeaveRequestDto updateLeaveStatus(Long id, LeaveStatus newStatus, String actorName, String comments);
    List<LeaveRequestDto> getLeaveRequestsByDateRange(LocalDate startDate, LocalDate endDate);
    boolean deleteLeaveRequest(Long id);
}
