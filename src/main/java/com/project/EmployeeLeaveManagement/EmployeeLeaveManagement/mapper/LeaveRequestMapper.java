package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.mapper;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateLeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.LeaveRequestDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.Employee;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveStatus;

import java.time.LocalDateTime;

public final class LeaveRequestMapper {

    private LeaveRequestMapper() {}

    public static LeaveRequestDto toDto(LeaveRequest leaveRequest) {
        LeaveRequestDto dto = new LeaveRequestDto();
        dto.setId(leaveRequest.getId());
        dto.setEmployeeId(leaveRequest.getEmployee().getId());
        dto.setStartDate(leaveRequest.getStartDate());
        dto.setEndDate(leaveRequest.getEndDate());
        dto.setReason(leaveRequest.getReason());
        dto.setLeaveStatus(leaveRequest.getLeaveStatus());
        dto.setAppliedDate(leaveRequest.getAppliedDate());
        dto.setApprovedDate(leaveRequest.getApprovedDate());
        dto.setApprovedBy(leaveRequest.getApprovedBy());
        dto.setComments(leaveRequest.getComments());
        dto.setLeaveType(leaveRequest.getLeaveType());
        return dto;
    }

    public static LeaveRequest toEntity(CreateLeaveRequest request, Employee employee) {
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setStartDate(request.getStartDate());
        leaveRequest.setEndDate(request.getEndDate());
        leaveRequest.setReason(request.getReason());
        leaveRequest.setLeaveType(request.getLeaveType());
        leaveRequest.setLeaveStatus(LeaveStatus.PENDING);
        leaveRequest.setAppliedDate(LocalDateTime.now());
        return leaveRequest;
    }
}
