package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import jakarta.validation.constraints.Email;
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
public class CreateEmployeeRequest {
    @NotBlank(message = "EmplId must not be blank")
    @Size(max = 50, message = "empId must not exceed 50 characters")
    private String empId;
    @NotBlank(message = "firstName must not be blank")
    @Size(max = 100, message = "firstName must not exceed 100 characters")
    private String firstName;
    @NotBlank(message = "LastName must not be blank")
    @Size(max = 100, message = "lastName must not exceed 100 characters")
    private String lastName;
    @NotBlank(message = "email must not be blank")
    @Email(message = "invalid Email")
    @Size(max = 255, message = "email must not exceed 255 characters")
    private String email;
    @Size(max = 100, message = "department must not exceed 100 characters")
    private String department;
    @NotNull(message = "joining date must not be blank")
    private LocalDate dateOfJoining;
    @Size(max = 100, message = "position must not exceed 100 characters")
    private String position;
}
