package com.example.EMS.Service;

import com.example.EMS.DTO.*;
import com.example.EMS.Entity.*;
import com.example.EMS.Repository.*;
import com.example.EMS.Exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepo;
    private final EmployeeRepository employeeRepo;

    public LeaveService(LeaveRepository leaveRepo, EmployeeRepository employeeRepo) {
        this.leaveRepo = leaveRepo;
        this.employeeRepo = employeeRepo;
    }

                                    // CREATE


    public LeaveDTO create(LeaveDTO dto) {

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException( "Employee not found with id: " + dto.getEmployeeId()));

        Leave leave = new Leave();
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setReason(dto.getReason());
        leave.setEmployee(employee);
        Leave saved = leaveRepo.save(leave);

        return mapToDTO(saved);
    }

                          //  GET ALL

    public List<LeaveDTO> getAll() {
        return leaveRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

                                     // GET BY ID

    public LeaveDTO getById(Long id) {

        Leave leave = leaveRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found with id: " + id));

        return mapToDTO(leave);
    }

                          // UPDATE


    public LeaveDTO update(Long id, LeaveDTO dto) {

        Leave leave = leaveRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found with id: " + id));

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException( "Employee not found with id: " + dto.getEmployeeId()));

        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setReason(dto.getReason());
        leave.setEmployee(employee);

        Leave updated = leaveRepo.save(leave);

        return mapToDTO(updated);
    }

    // ================= DELETE =================
    public void delete(Long id) {

        Leave leave = leaveRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found with id: " + id));
        leaveRepo.delete(leave);
    }

    // ================= MAPPING METHOD =================
    private LeaveDTO mapToDTO(Leave leave) {

        Employee emp = leave.getEmployee();

        EmployeeDTO empDTO = new EmployeeDTO();
        empDTO.setId(emp.getId());
        empDTO.setFirstName(emp.getFirstName());
        empDTO.setLastName(emp.getLastName());
        empDTO.setEmail(emp.getEmail());
        empDTO.setDepartment(emp.getDepartment());
        empDTO.setRole(emp.getRole());
        empDTO.setPhone(emp.getPhone());

        LeaveDTO DTO = new LeaveDTO();
        DTO.setId(leave.getId());
        DTO.setStartDate(leave.getStartDate());
        DTO.setEndDate(leave.getEndDate());
        DTO.setReason(leave.getReason());
        DTO.setEmployeeId(emp.getId());
        DTO.setEmployee(empDTO);

        return DTO;
    }
}