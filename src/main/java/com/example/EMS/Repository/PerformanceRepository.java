package com.example.EMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.EMS.Entity.Performance;


public interface PerformanceRepository extends JpaRepository<Performance, Long> {
     }