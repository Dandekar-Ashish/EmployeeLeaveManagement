package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.mapper;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateEmployeeRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.EmployeeDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.Employee;

public final class EmployeeMapper {

    private EmployeeMapper() {}

    public static EmployeeDto toDto(Employee employee) {
        EmployeeDto dto = new EmployeeDto();
        dto.setId(employee.getId());
        dto.setEmpId(employee.getEmpId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setDateOfJoining(employee.getDateOfJoining());
        dto.setPosition(employee.getPosition());
        dto.setIsActive(employee.getIsActive());
        return dto;
    }

    public static Employee toEntity(CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setEmpId(request.getEmpId());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setDateOfJoining(request.getDateOfJoining());
        employee.setPosition(request.getPosition());
        employee.setIsActive(true);
        return employee;
    }

    public static void updateEntity(Employee employee, CreateEmployeeRequest request) {
        employee.setEmpId(request.getEmpId());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setDateOfJoining(request.getDateOfJoining());
        employee.setPosition(request.getPosition());
    }
}
