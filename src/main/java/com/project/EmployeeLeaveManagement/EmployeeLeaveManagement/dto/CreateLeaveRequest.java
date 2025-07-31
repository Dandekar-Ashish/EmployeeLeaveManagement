package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveStatus;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateLeaveRequest {
    @NotBlank(message = "employeeId must not be blank")
    private Long employeeId;
    @NotNull(message = "startDate must not be blank")
    private LocalDate startDate;
    @NotNull(message = "endDate must not be blank")
    private LocalDate endDate;
    @NotBlank(message = "reason must not be blank")
    private String reason;
    @NotNull(message = "leaveType must not be blank")
    private LeaveType leaveType;
}
