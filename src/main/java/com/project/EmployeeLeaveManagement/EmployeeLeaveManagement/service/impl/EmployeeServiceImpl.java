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
        throw new UnsupportedOperationException("getEmployees is not yet implemented");
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        throw new UnsupportedOperationException("getEmployeeById is not yet implemented");
    }

    @Override
    public EmployeeDto getEmployeeByEmpId(String empId) {
        throw new UnsupportedOperationException("getEmployeeByEmpId is not yet implemented");
    }

    @Override
    public EmployeeDto getEmployeeByDept(String dept) {
        throw new UnsupportedOperationException("getEmployeeByDept is not yet implemented");
    }

    @Override
    public List<EmployeeDto> searchEmployeeByName(String name) {
        throw new UnsupportedOperationException("searchEmployeeByName is not yet implemented");
    }

    @Override
    public EmployeeDto addEmployee(CreateEmployeeRequest request) {
        throw new UnsupportedOperationException("addEmployee is not yet implemented");
    }

    @Override
    public boolean updateEmployee(Long id, CreateEmployeeRequest request) {
        throw new UnsupportedOperationException("updateEmployee is not yet implemented");
    }

    @Override
    public boolean deleteEmployee(Long id) {
        throw new UnsupportedOperationException("deleteEmployee is not yet implemented");
    }

    @Override
    public boolean deactivateEmployee(Long id) {
        throw new UnsupportedOperationException("deactivateEmployee is not yet implemented");
    }
}
