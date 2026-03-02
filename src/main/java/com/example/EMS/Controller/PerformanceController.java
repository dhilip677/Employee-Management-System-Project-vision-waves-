package com.example.EMS.Controller;

import com.example.EMS.DTO.PerformanceDTO;
import com.example.EMS.Service.PerformanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController        /* 1. This class will handle REST API requests
                          It automatically:
                        Returns data as JSON, Does NOT return HTML pages,Is used for REST APIs */

@RequestMapping("/api/performance")

@CrossOrigin(origins = "http://localhost:4200")      /*Allows frontend to call backend*/

public class PerformanceController {

    private final PerformanceService service;

    public PerformanceController(PerformanceService service) {

        this.service = service;
    }

    @PostMapping         // create
    public PerformanceDTO create(@Valid @RequestBody PerformanceDTO dto) {

        /* (request body)-> When we send JSON from Postman or frontend,
             Spring needs to convert that JSON into a Java object */
        /* @NotBlank,@Email , @Size like for valid ->
           1.  Spring checks validation rules,2. If invalid → returns 400 Bad Request automatically */

        return service.create(dto);
    }

    @GetMapping          // get
    public List<PerformanceDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")        // get by id
    public PerformanceDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")       // put means update
    public PerformanceDTO update(@PathVariable Long id, @Valid @RequestBody PerformanceDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Performance deleted successfully";
    }
}

           /*  1. This API works by mapping HTTP request to PerformanceController.
               2. Controller calls Service layer.
               3. Service interacts with Repository.
               4. Repository fetches data from database.
               5. Data is mapped to DTO and returned as JSON response. */