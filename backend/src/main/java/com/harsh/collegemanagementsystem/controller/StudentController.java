package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(Authentication auth) {

        String registrationId = auth.getName();

        return ResponseEntity.ok(studentService.getDashboard(registrationId));
    }
}
