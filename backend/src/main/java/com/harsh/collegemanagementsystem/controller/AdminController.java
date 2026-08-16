package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.model.User;
import com.harsh.collegemanagementsystem.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/add-student")
    public ResponseEntity<?> addStudent(@RequestBody User user) {
        adminService.addStudent(user);
        return ResponseEntity.ok("Student added");
    }
}
