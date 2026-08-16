package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;

    @GetMapping("/result")
    public ResponseEntity<?> result() {
        return ResponseEntity.ok(resultService.getResult());
    }
}