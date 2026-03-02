package com.example.EMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.EMS.Entity.Leave;

@Repository

public interface LeaveRepository extends JpaRepository<Leave, Long> {
}