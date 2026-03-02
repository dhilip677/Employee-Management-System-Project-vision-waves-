package com.example.EMS.Service;

import com.example.EMS.DTO.EmployeeDTO;
import com.example.EMS.Entity.Employee;
import com.example.EMS.Exception.ResourceNotFoundException;
import com.example.EMS.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public EmployeeDTO create(EmployeeDTO dto) {
        Employee emp = mapToEntity(dto);
        Employee saved = repo.save(emp);
        return mapToDTO(saved);
    }

    public List<EmployeeDTO> getAll() {
        return repo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public EmployeeDTO getById(Long id) {
        Employee emp = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));
        return mapToDTO(emp);
    }

    public EmployeeDTO update(Long id, EmployeeDTO dto) {

        Employee emp = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));

        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setEmail(dto.getEmail());
        emp.setDepartment(dto.getDepartment());
        emp.setRole(dto.getRole());
        emp.setPhone(dto.getPhone());

        return mapToDTO(repo.save(emp));
    }

    public void delete(Long id) {

        Employee emp = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));

        repo.delete(emp);
    }

    // 🔥 MAPPING METHODS

    private Employee mapToEntity(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setEmail(dto.getEmail());
        emp.setDepartment(dto.getDepartment());
        emp.setRole(dto.getRole());
        emp.setPhone(dto.getPhone());
        return emp;
    }

    private EmployeeDTO mapToDTO(Employee emp) {
        EmployeeDTO DTO = new EmployeeDTO();
        DTO.setId(emp.getId());
        DTO.setFirstName(emp.getFirstName());
        DTO.setLastName(emp.getLastName());
        DTO.setEmail(emp.getEmail());
        DTO.setDepartment(emp.getDepartment());
        DTO.setRole(emp.getRole());
        DTO.setPhone(emp.getPhone());
        return DTO;
    }
}