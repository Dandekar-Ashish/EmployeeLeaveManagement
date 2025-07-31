package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateEmployeeRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.EmployeeDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Override
    public List<EmployeeDto> getEmployees() {
        return List.of();
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        return null;
    }

    @Override
    public EmployeeDto getEmployeeByEmpId(String empId) {
        return null;
    }

    @Override
    public EmployeeDto getEmployeeByDept(String dept) {
        return null;
    }

    @Override
    public List<EmployeeDto> searchEmployeeByName(String name) {
        return List.of();
    }

    @Override
    public EmployeeDto addEmployee(CreateEmployeeRequest request) {
        return null;
    }

    @Override
    public boolean updateEmployee(Long id, CreateEmployeeRequest request) {
        return false;
    }

    @Override
    public boolean deleteEmployee(Long id) {
        return false;
    }

    @Override
    public boolean deactivateEmployee(Long id) {
        return false;
    }
}
