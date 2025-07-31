package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private Long id;
    private String empId;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private LocalDate dateOfJoining;
    private String position;
    private Boolean isActive;
}
