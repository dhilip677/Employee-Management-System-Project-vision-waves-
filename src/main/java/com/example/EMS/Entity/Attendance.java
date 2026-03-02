package com.example.EMS.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String status;

    // 🔥 Relationship with Employee
    @ManyToOne(fetch = FetchType.LAZY)     /* Many records belong to ONE record ,
                                            fetchtype.lazy -> when related data is loaded from database */
                                          /*FetchType.LAZY loads related entity only when accessed.
                                           It improves performance by avoiding unnecessary database queries. */

    @JoinColumn(name = "employee_id", nullable = false)

    private Employee employee;

    // ================== GETTERS & SETTERS ==================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}