package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.dto.AttendanceItem;
import com.harsh.collegemanagementsystem.dto.AttendanceResponse;
import com.harsh.collegemanagementsystem.model.Attendance;
import com.harsh.collegemanagementsystem.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    public AttendanceResponse getAttendance() {
        List<AttendanceItem> list = List.of(
                new AttendanceItem("Math", 78),
                new AttendanceItem("Physics", 82),
                new AttendanceItem("Java", 74)
        );

        return new AttendanceResponse(list);
    }
    @Autowired
    private AttendanceRepository attendanceRepository;

    public AttendanceResponse getAttendance(String rid) {

        List<Attendance> data = attendanceRepository.findByRegistrationId(rid);

        List<AttendanceItem> list = data.stream()
                .map(a -> new AttendanceItem(a.getSubject(), a.getPercentage()))
                .toList();

        return new AttendanceResponse(list);
    }
}
