package com.example.EMS.Controller;

import com.example.EMS.DTO.AttendanceDTO;
import com.example.EMS.Service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "http://localhost:4200")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping
    public AttendanceDTO create(@RequestBody AttendanceDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<AttendanceDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AttendanceDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public AttendanceDTO update(
            @PathVariable Long id,
            @RequestBody AttendanceDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Attendance deleted successfully";
    }
}         /* @RestController - Marks class as REST API controller
                     @RequestBody    - Converts JSON into Java object
                     @Valid	         - Enables validation rules
                     @CrossOrigin	 -  Allows frontend to call backend  */
