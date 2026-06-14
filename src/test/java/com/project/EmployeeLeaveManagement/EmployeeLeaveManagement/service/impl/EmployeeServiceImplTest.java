package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateEmployeeRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.EmployeeDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceImplTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeServiceImpl();
    }

    @Test
    void getEmployees_shouldReturnEmptyList() {
        List<EmployeeDto> result = employeeService.getEmployees();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void getEmployeeById_shouldReturnNull() {
        EmployeeDto result = employeeService.getEmployeeById(1L);

        assertNull(result);
    }

    @Test
    void getEmployeeById_withNullId_shouldReturnNull() {
        EmployeeDto result = employeeService.getEmployeeById(null);

        assertNull(result);
    }

    @Test
    void getEmployeeByEmpId_shouldReturnNull() {
        EmployeeDto result = employeeService.getEmployeeByEmpId("EMP001");

        assertNull(result);
    }

    @Test
    void getEmployeeByEmpId_withNullEmpId_shouldReturnNull() {
        EmployeeDto result = employeeService.getEmployeeByEmpId(null);

        assertNull(result);
    }

    @Test
    void getEmployeeByDept_shouldReturnNull() {
        EmployeeDto result = employeeService.getEmployeeByDept("Engineering");

        assertNull(result);
    }

    @Test
    void getEmployeeByDept_withNullDept_shouldReturnNull() {
        EmployeeDto result = employeeService.getEmployeeByDept(null);

        assertNull(result);
    }

    @Test
    void searchEmployeeByName_shouldReturnEmptyList() {
        List<EmployeeDto> result = employeeService.searchEmployeeByName("John");

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void searchEmployeeByName_withNullName_shouldReturnEmptyList() {
        List<EmployeeDto> result = employeeService.searchEmployeeByName(null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void addEmployee_shouldReturnNull() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "Doe", "john@example.com",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        EmployeeDto result = employeeService.addEmployee(request);

        assertNull(result);
    }

    @Test
    void addEmployee_withNullRequest_shouldReturnNull() {
        EmployeeDto result = employeeService.addEmployee(null);

        assertNull(result);
    }

    @Test
    void updateEmployee_shouldReturnFalse() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "Jane", "Smith", "jane@example.com",
                "HR", LocalDate.of(2022, 6, 1), "Manager"
        );

        boolean result = employeeService.updateEmployee(1L, request);

        assertFalse(result);
    }

    @Test
    void updateEmployee_withNullId_shouldReturnFalse() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "Jane", "Smith", "jane@example.com",
                "HR", LocalDate.of(2022, 6, 1), "Manager"
        );

        boolean result = employeeService.updateEmployee(null, request);

        assertFalse(result);
    }

    @Test
    void deleteEmployee_shouldReturnFalse() {
        boolean result = employeeService.deleteEmployee(1L);

        assertFalse(result);
    }

    @Test
    void deleteEmployee_withNullId_shouldReturnFalse() {
        boolean result = employeeService.deleteEmployee(null);

        assertFalse(result);
    }

    @Test
    void deactivateEmployee_shouldReturnFalse() {
        boolean result = employeeService.deactivateEmployee(1L);

        assertFalse(result);
    }

    @Test
    void deactivateEmployee_withNullId_shouldReturnFalse() {
        boolean result = employeeService.deactivateEmployee(null);

        assertFalse(result);
    }
}
