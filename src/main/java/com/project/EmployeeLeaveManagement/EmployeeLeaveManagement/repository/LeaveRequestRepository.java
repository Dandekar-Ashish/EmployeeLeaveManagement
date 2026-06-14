package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.repository;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployeeEmpId(String empId);
    List<LeaveRequest> findByLeaveStatus(LeaveStatus leaveStatus);
    List<LeaveRequest> findByStartDateGreaterThanEqualAndEndDateLessThanEqual(LocalDate startDate, LocalDate endDate);
}
