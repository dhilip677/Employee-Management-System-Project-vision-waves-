package com.example.EMS.Controller;

import com.example.EMS.DTO.EmployeeDTO;
import com.example.EMS.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public EmployeeDTO create(@Valid @RequestBody EmployeeDTO dto) {
        return service.create(dto);
    }

    // GET ALL
    @GetMapping
    public List<EmployeeDTO> getAll() {
        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public EmployeeDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public EmployeeDTO update(@PathVariable Long id,
                              @Valid @RequestBody EmployeeDTO dto) {
        return service.update(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted successfully";
    }
}            /* @RestController - Marks class as REST API controller
                     @RequestBody    - Converts JSON into Java object
                     @Valid	         - Enables validation rules
                     @CrossOrigin	 -  Allows frontend to call backend  */