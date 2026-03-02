package com.example.EMS.Controller;

import com.example.EMS.DTO.LeaveDTO;
import com.example.EMS.Service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "http://localhost:4200")
public class LeaveController {

    private final LeaveService service;

    public LeaveController(LeaveService service) {
        this.service = service;
    }

                                          //  CREATE
    @PostMapping
    public LeaveDTO createLeave( @Valid @RequestBody LeaveDTO dto) {

        return service.create(dto);
    }
                                           //  GET ALL

    @GetMapping
    public List<LeaveDTO> getAllLeaves() {
        return service.getAll();
    }

                                            //  GET BY ID

    @GetMapping("/{id}")
    public LeaveDTO getLeaveById ( @PathVariable Long id) {
        return service.getById(id);
    }

                                             //  UPDATE

    @PutMapping("/{id}")
    public LeaveDTO updateLeave( @PathVariable Long id, @Valid @RequestBody LeaveDTO dto) {
        return service.update(id, dto);
    }

                                            //  DELETE

    @DeleteMapping("/{id}")
    public String deleteLeave(
            @PathVariable Long id) {

        service.delete(id);
        return "Leave deleted successfully";
    }
}
                   /* @RestController - Marks class as REST API controller
                     @RequestBody    - Converts JSON into Java object
                     @Valid	         - Enables validation rules
                     @CrossOrigin	 -  Allows frontend to call backend  */