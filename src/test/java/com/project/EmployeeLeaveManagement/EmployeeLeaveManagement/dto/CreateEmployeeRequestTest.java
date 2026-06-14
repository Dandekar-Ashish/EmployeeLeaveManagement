package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CreateEmployeeRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void validRequest_shouldHaveNoViolations() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "Doe", "john@example.com",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void blankEmpId_shouldHaveViolation() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "", "John", "Doe", "john@example.com",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("empId")));
    }

    @Test
    void blankFirstName_shouldHaveViolation() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "", "Doe", "john@example.com",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("firstName")));
    }

    @Test
    void blankLastName_shouldHaveViolation() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "", "john@example.com",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("lastName")));
    }

    @Test
    void invalidEmail_shouldHaveViolation() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "Doe", "not-an-email",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("email")));
    }

    @Test
    void blankEmail_shouldHaveViolation() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "Doe", "",
                "Engineering", LocalDate.of(2023, 1, 15), "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("email")));
    }

    @Test
    void nullDateOfJoining_shouldHaveViolation() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "Doe", "john@example.com",
                "Engineering", null, "Developer"
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("dateOfJoining")));
    }

    @Test
    void nullDepartmentAndPosition_shouldBeValid() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "EMP001", "John", "Doe", "john@example.com",
                null, LocalDate.of(2023, 1, 15), null
        );

        Set<ConstraintViolation<CreateEmployeeRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void noArgsConstructor_shouldCreateInstance() {
        CreateEmployeeRequest request = new CreateEmployeeRequest();

        assertNotNull(request);
        assertNull(request.getEmpId());
        assertNull(request.getFirstName());
    }

    @Test
    void settersAndGetters_shouldWork() {
        CreateEmployeeRequest request = new CreateEmployeeRequest();
        request.setEmpId("EMP002");
        request.setFirstName("Jane");
        request.setLastName("Smith");
        request.setEmail("jane@example.com");
        request.setDepartment("HR");
        request.setDateOfJoining(LocalDate.of(2022, 5, 10));
        request.setPosition("Manager");

        assertEquals("EMP002", request.getEmpId());
        assertEquals("Jane", request.getFirstName());
        assertEquals("Smith", request.getLastName());
        assertEquals("jane@example.com", request.getEmail());
        assertEquals("HR", request.getDepartment());
        assertEquals(LocalDate.of(2022, 5, 10), request.getDateOfJoining());
        assertEquals("Manager", request.getPosition());
    }
}
