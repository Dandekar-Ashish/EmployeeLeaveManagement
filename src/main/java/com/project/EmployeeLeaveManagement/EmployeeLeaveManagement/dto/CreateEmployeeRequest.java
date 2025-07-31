package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateEmployeeRequest {
    @NotBlank(message = "EmplId must not be blank")
    private String empId;
    @NotBlank(message = "firstName must not be blank")
    private String firstName;
    @NotBlank(message = "LastName must not be blank")
    private String lastName;
    @NotBlank(message = "email must not be blank")
    @Email(message = "invalid Email")
    private String email;
    private String department;
    @NotNull(message = "joining date must not be blank")
    private LocalDate dateOfJoining;
    private String position;
}
