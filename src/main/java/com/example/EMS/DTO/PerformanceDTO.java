package com.example.EMS.DTO;

import jakarta.validation.constraints.*;

public class PerformanceDTO {

    private Long id;

    @NotBlank(message = "Review is required")
    private String review;

    @NotBlank(message = "Rating is required")
    private String rating;

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    private EmployeeDTO employee; // nested output

    // ===== GETTERS & SETTERS =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public EmployeeDTO getEmployee() {
        return employee;
    }

    public void setEmployee(EmployeeDTO employee) {
        this.employee = employee;
    }
}