package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateEmployeeRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.EmployeeDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.Employee;

import java.util.List;

public interface EmployeeService {
    List<EmployeeDto>  getEmployees();
    EmployeeDto getEmployeeById(Long id);
    EmployeeDto getEmployeeByEmpId(String empId);
    EmployeeDto getEmployeeByDept(String dept);
    List<EmployeeDto> searchEmployeeByName(String name);
    EmployeeDto addEmployee(CreateEmployeeRequest request);
    boolean updateEmployee(Long id, CreateEmployeeRequest request);
    boolean deleteEmployee(Long id);
    boolean deactivateEmployee(Long id);
}
