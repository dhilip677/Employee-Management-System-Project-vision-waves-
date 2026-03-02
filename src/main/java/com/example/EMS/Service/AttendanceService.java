package com.example.EMS.Service;

import com.example.EMS.DTO.*;
import com.example.EMS.Entity.*;
import com.example.EMS.Repository.*;
import com.example.EMS.Exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final EmployeeRepository employeeRepo;

    public AttendanceService(AttendanceRepository attendanceRepo, EmployeeRepository employeeRepo) {
        this.attendanceRepo = attendanceRepo;
        this.employeeRepo = employeeRepo;
    }

    // CREATE
    public AttendanceDTO create(AttendanceDTO dto) {

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + dto.getEmployeeId()));

        Attendance attendance = new Attendance();
        attendance.setDate(dto.getDate());
        attendance.setStatus(dto.getStatus());
        attendance.setEmployee(employee);

        Attendance saved = attendanceRepo.save(attendance);

        return mapToDTO(saved);
    }

    // GET ALL

    public List<AttendanceDTO> getAll() {
        return attendanceRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID

    public AttendanceDTO getById(Long id) {

        Attendance attendance = attendanceRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Attendance not found with id: " + id));

        return mapToDTO(attendance);
    }

    // UPDATE

    public AttendanceDTO update(Long id, AttendanceDTO dto) {

        Attendance attendance = attendanceRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Attendance not found with id: " + id));

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + dto.getEmployeeId()));

        attendance.setDate(dto.getDate());
        attendance.setStatus(dto.getStatus());
        attendance.setEmployee(employee);

        Attendance updated = attendanceRepo.save(attendance);
        return mapToDTO(updated);
    }

    // DELETE

    public void delete(Long id) {

        Attendance attendance = attendanceRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Attendance not found with id: " + id));

        attendanceRepo.delete(attendance);
    }

    // MAPPING

    private AttendanceDTO mapToDTO(Attendance attendance) {

        Employee emp = attendance.getEmployee();

        EmployeeDTO empDTO = new EmployeeDTO();
        empDTO.setId(emp.getId());
        empDTO.setFirstName(emp.getFirstName());
        empDTO.setLastName(emp.getLastName());
        empDTO.setEmail(emp.getEmail());
        empDTO.setDepartment(emp.getDepartment());
        empDTO.setRole(emp.getRole());
        empDTO.setPhone(emp.getPhone());

        AttendanceDTO DTO = new AttendanceDTO();
        DTO.setId(attendance.getId());
        DTO.setDate(attendance.getDate());
        DTO.setStatus(attendance.getStatus());
        DTO.setEmployeeId(emp.getId());
        DTO.setEmployee(empDTO);

        return DTO;
    }
}