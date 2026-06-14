package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateLeaveRequest {
    @NotNull(message = "employeeId must not be null")
    private Long employeeId;
    @NotNull(message = "startDate must not be blank")
    private LocalDate startDate;
    @NotNull(message = "endDate must not be blank")
    private LocalDate endDate;
    @NotBlank(message = "reason must not be blank")
    @Size(max = 1000, message = "reason must not exceed 1000 characters")
    private String reason;
    @NotNull(message = "leaveType must not be blank")
    private LeaveType leaveType;
}
