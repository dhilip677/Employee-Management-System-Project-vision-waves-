package com.example.EMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EMS.Entity.Employee;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //  Find employee by email
    Optional<Employee> findByEmail(String email);

    // Check email already exists
    boolean existsByEmail(String email);

    //  Filter by department
    List<Employee> findByDepartment(String department);

    // Filter by role
    List<Employee> findByRole(String role);
}