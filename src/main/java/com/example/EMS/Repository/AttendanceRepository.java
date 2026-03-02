package com.example.EMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.EMS.Entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance,Long>{

}