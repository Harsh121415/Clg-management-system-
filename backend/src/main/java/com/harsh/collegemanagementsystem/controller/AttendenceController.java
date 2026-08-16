package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class AttendenceController {

    private final AttendanceService attendanceService;

    @GetMapping("/attendance")
    public ResponseEntity<?> attendance(Authentication auth) {
        return ResponseEntity.ok(attendanceService.getAttendance(auth.getName()));
    }
}
