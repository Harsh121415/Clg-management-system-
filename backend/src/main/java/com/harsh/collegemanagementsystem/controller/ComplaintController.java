package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.service.ComplaintService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @GetMapping("/complaints")
    public ResponseEntity<?> getComplaints(Authentication auth) {
        return ResponseEntity.ok(complaintService.getComplaints(auth.getName()));
    }

    @PostMapping("/complaints")
    public ResponseEntity<?> addComplaint(Authentication auth, @RequestBody Map<String, String> payload) {
        String issue = payload.get("issue");
        complaintService.addComplaint(auth.getName(), issue);
        return ResponseEntity.ok("Complaint submitted");
    }
}
