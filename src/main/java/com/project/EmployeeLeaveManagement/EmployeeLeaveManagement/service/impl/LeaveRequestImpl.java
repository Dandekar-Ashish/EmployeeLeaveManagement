package com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.impl;

import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.Exception.ResourceNotFoundException;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.CreateLeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.dto.LeaveRequestDto;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.mapper.LeaveRequestMapper;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.Employee;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveRequest;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.models.LeaveStatus;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.repository.EmployeeRepository;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.repository.LeaveRequestRepository;
import com.project.EmployeeLeaveManagement.EmployeeLeaveManagement.service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveRequestImpl implements LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public List<LeaveRequestDto> getAllLeaveRequests() {
        return leaveRequestRepository.findAll().stream()
                .map(LeaveRequestMapper::toDto)
                .toList();
    }

    @Override
    public LeaveRequestDto getLeaveRequestById(Long id) {
        LeaveRequest leaveRequest = findLeaveRequestOrThrow(id);
        return LeaveRequestMapper.toDto(leaveRequest);
    }

    @Override
    public List<LeaveRequestDto> getLeaveRequestsByEmployeeId(String empId) {
        return leaveRequestRepository.findByEmployeeEmpId(empId).stream()
                .map(LeaveRequestMapper::toDto)
                .toList();
    }

    @Override
    public List<LeaveRequestDto> getPendingRequests() {
        return leaveRequestRepository.findByLeaveStatus(LeaveStatus.PENDING).stream()
                .map(LeaveRequestMapper::toDto)
                .toList();
    }

    @Override
    public LeaveRequestDto createLeaveRequest(CreateLeaveRequest request) {
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", request.getEmployeeId()));
        LeaveRequest leaveRequest = LeaveRequestMapper.toEntity(request, employee);
        return LeaveRequestMapper.toDto(leaveRequestRepository.save(leaveRequest));
    }

    @Override
    public LeaveRequestDto updateLeaveStatus(Long id, LeaveStatus newStatus, String actorName, String comments) {
        LeaveRequest leaveRequest = findLeaveRequestOrThrow(id);
        leaveRequest.setLeaveStatus(newStatus);
        leaveRequest.setApprovedBy(actorName);
        leaveRequest.setApprovedDate(LocalDateTime.now());
        leaveRequest.setComments(comments);
        return LeaveRequestMapper.toDto(leaveRequestRepository.save(leaveRequest));
    }

    @Override
    public List<LeaveRequestDto> getLeaveRequestsByDateRange(LocalDate startDate, LocalDate endDate) {
        return leaveRequestRepository
                .findByStartDateGreaterThanEqualAndEndDateLessThanEqual(startDate, endDate).stream()
                .map(LeaveRequestMapper::toDto)
                .toList();
    }

    @Override
    public boolean deleteLeaveRequest(Long id) {
        LeaveRequest leaveRequest = findLeaveRequestOrThrow(id);
        leaveRequestRepository.delete(leaveRequest);
        return true;
    }

    private LeaveRequest findLeaveRequestOrThrow(Long id) {
        return leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveRequest", "id", id));
    }
}
