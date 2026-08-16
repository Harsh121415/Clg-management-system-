package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping("/attendance")
    public ResponseEntity<?> markAttendance(@RequestBody Map<String, Object> body) {
        teacherService.markAttendance(
                (String) body.get("rid"),
                (String) body.get("subject"),
                (Integer) body.get("percentage")
        );

        return ResponseEntity.ok("Attendance marked");
    }
}