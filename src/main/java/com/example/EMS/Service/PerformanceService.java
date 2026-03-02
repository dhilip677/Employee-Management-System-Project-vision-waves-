package com.example.EMS.Service;

import com.example.EMS.DTO.*;
import com.example.EMS.Entity.*;
import com.example.EMS.Repository.*;
import com.example.EMS.Exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PerformanceService {

    private final PerformanceRepository performanceRepo;
    private final EmployeeRepository employeeRepo;

    public PerformanceService(PerformanceRepository performanceRepo, EmployeeRepository employeeRepo) {
        this.performanceRepo = performanceRepo;
        this.employeeRepo = employeeRepo;
    }

    public PerformanceDTO create(PerformanceDTO dto) {

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException( "Employee not found with id: " + dto.getEmployeeId()));

        Performance performance = new Performance();
        performance.setReview(dto.getReview());
        performance.setRating(dto.getRating());
        performance.setEmployee(employee);

        Performance saved = performanceRepo.save(performance);

        return mapToDTO(saved);
    }

    public List<PerformanceDTO> getAll() {
        return performanceRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public PerformanceDTO getById(Long id) {
        Performance performance = performanceRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException( "Performance not found with id: " + id));

        return mapToDTO(performance);
    }

    public PerformanceDTO update(Long id, PerformanceDTO dto) {

        Performance performance = performanceRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException( "Performance not found with id: " + id));

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException( "Employee not found with id: " + dto.getEmployeeId()));

        performance.setReview(dto.getReview());
        performance.setRating(dto.getRating());
        performance.setEmployee(employee);

        Performance updated = performanceRepo.save(performance);
        return mapToDTO(updated);
    }

    public void delete(Long id) {
        Performance performance = performanceRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException( "Performance not found with id: " + id));

        performanceRepo.delete(performance);
    }

    private PerformanceDTO mapToDTO(Performance performance) {

        Employee emp = performance.getEmployee();

        EmployeeDTO empDTO = new EmployeeDTO();
        empDTO.setId(emp.getId());
        empDTO.setFirstName(emp.getFirstName());
        empDTO.setLastName(emp.getLastName());
        empDTO.setEmail(emp.getEmail());
        empDTO.setDepartment(emp.getDepartment());
        empDTO.setRole(emp.getRole());
        empDTO.setPhone(emp.getPhone());

        PerformanceDTO DTO = new PerformanceDTO();
        DTO.setId(performance.getId());
        DTO.setReview(performance.getReview());
        DTO.setRating(performance.getRating());
        DTO.setEmployeeId(emp.getId());
        DTO.setEmployee(empDTO);

        return DTO;
    }
}