package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.Employee;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveStatus;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestDto {
    private Long id;
    private Long employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private LeaveStatus leaveStatus;
    private LocalDateTime appliedDate;
    private LocalDateTime approvedDate;
    private String approvedBy;
    private String comments;
    private LeaveType leaveType;
}
