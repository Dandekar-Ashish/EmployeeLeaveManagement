package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CreateLeaveRequestTest {

    @Test
    void allArgsConstructor_shouldSetAllFields() {
        CreateLeaveRequest request = new CreateLeaveRequest(
                1L,
                LocalDate.of(2024, 3, 1),
                LocalDate.of(2024, 3, 5),
                "Family vacation",
                LeaveType.PERSONAL
        );

        assertEquals(1L, request.getEmployeeId());
        assertEquals(LocalDate.of(2024, 3, 1), request.getStartDate());
        assertEquals(LocalDate.of(2024, 3, 5), request.getEndDate());
        assertEquals("Family vacation", request.getReason());
        assertEquals(LeaveType.PERSONAL, request.getLeaveType());
    }

    @Test
    void noArgsConstructor_shouldCreateInstance() {
        CreateLeaveRequest request = new CreateLeaveRequest();

        assertNotNull(request);
        assertNull(request.getEmployeeId());
        assertNull(request.getStartDate());
        assertNull(request.getEndDate());
        assertNull(request.getReason());
        assertNull(request.getLeaveType());
    }

    @Test
    void settersAndGetters_shouldWork() {
        CreateLeaveRequest request = new CreateLeaveRequest();
        request.setEmployeeId(5L);
        request.setStartDate(LocalDate.of(2024, 6, 1));
        request.setEndDate(LocalDate.of(2024, 6, 10));
        request.setReason("Holiday travel");
        request.setLeaveType(LeaveType.SICK);

        assertEquals(5L, request.getEmployeeId());
        assertEquals(LocalDate.of(2024, 6, 1), request.getStartDate());
        assertEquals(LocalDate.of(2024, 6, 10), request.getEndDate());
        assertEquals("Holiday travel", request.getReason());
        assertEquals(LeaveType.SICK, request.getLeaveType());
    }

    @Test
    void setLeaveType_withAllTypes_shouldWork() {
        CreateLeaveRequest request = new CreateLeaveRequest();

        for (LeaveType type : LeaveType.values()) {
            request.setLeaveType(type);
            assertEquals(type, request.getLeaveType());
        }
    }

    @Test
    void equals_sameValues_shouldBeEqual() {
        CreateLeaveRequest request1 = new CreateLeaveRequest(
                1L, LocalDate.of(2024, 3, 1), LocalDate.of(2024, 3, 5),
                "Reason", LeaveType.PERSONAL
        );
        CreateLeaveRequest request2 = new CreateLeaveRequest(
                1L, LocalDate.of(2024, 3, 1), LocalDate.of(2024, 3, 5),
                "Reason", LeaveType.PERSONAL
        );

        assertEquals(request1, request2);
        assertEquals(request1.hashCode(), request2.hashCode());
    }

    @Test
    void equals_differentValues_shouldNotBeEqual() {
        CreateLeaveRequest request1 = new CreateLeaveRequest(
                1L, LocalDate.of(2024, 3, 1), LocalDate.of(2024, 3, 5),
                "Reason", LeaveType.PERSONAL
        );
        CreateLeaveRequest request2 = new CreateLeaveRequest(
                2L, LocalDate.of(2024, 4, 1), LocalDate.of(2024, 4, 5),
                "Other", LeaveType.SICK
        );

        assertNotEquals(request1, request2);
    }
}
