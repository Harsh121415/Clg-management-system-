package com.harsh.collegemanagementsystem.repository;

import com.harsh.collegemanagementsystem.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByRegistrationId(String registrationId);
}
