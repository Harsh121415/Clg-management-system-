package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.model.Attendance;
import com.harsh.collegemanagementsystem.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final AttendanceRepository attendanceRepository;

    public void markAttendance(String rid, String subject, int percent) {

        Attendance a = new Attendance();
        a.setRegistrationId(rid);
        a.setSubject(subject);
        a.setPercentage(percent);

        attendanceRepository.save(a);
    }
}