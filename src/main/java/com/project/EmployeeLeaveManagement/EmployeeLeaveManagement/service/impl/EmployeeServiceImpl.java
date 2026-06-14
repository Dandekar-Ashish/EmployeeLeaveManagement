package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception.ResourceNotFoundException;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateEmployeeRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.EmployeeDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.mapper.EmployeeMapper;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.Employee;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.repository.EmployeeRepository;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public List<EmployeeDto> getEmployees() {
        return employeeRepository.findAll().stream()
                .map(EmployeeMapper::toDto)
                .toList();
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = findEmployeeOrThrow(id);
        return EmployeeMapper.toDto(employee);
    }

    @Override
    public EmployeeDto getEmployeeByEmpId(String empId) {
        Employee employee = employeeRepository.findByEmpId(empId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "empId", empId));
        return EmployeeMapper.toDto(employee);
    }

    @Override
    public EmployeeDto getEmployeeByDept(String dept) {
        List<Employee> employees = employeeRepository.findByDepartment(dept);
        if (employees.isEmpty()) {
            throw new ResourceNotFoundException("Employee", "department", dept);
        }
        return EmployeeMapper.toDto(employees.get(0));
    }

    @Override
    public List<EmployeeDto> searchEmployeeByName(String name) {
        return employeeRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name).stream()
                .map(EmployeeMapper::toDto)
                .toList();
    }

    @Override
    public EmployeeDto addEmployee(CreateEmployeeRequest request) {
        Employee employee = EmployeeMapper.toEntity(request);
        return EmployeeMapper.toDto(employeeRepository.save(employee));
    }

    @Override
    public boolean updateEmployee(Long id, CreateEmployeeRequest request) {
        Employee employee = findEmployeeOrThrow(id);
        EmployeeMapper.updateEntity(employee, request);
        employeeRepository.save(employee);
        return true;
    }

    @Override
    public boolean deleteEmployee(Long id) {
        Employee employee = findEmployeeOrThrow(id);
        employeeRepository.delete(employee);
        return true;
    }

    @Override
    public boolean deactivateEmployee(Long id) {
        Employee employee = findEmployeeOrThrow(id);
        employee.setIsActive(false);
        employeeRepository.save(employee);
        return true;
    }

    private Employee findEmployeeOrThrow(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));
    }
}
