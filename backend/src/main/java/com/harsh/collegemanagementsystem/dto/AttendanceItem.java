package com.harsh.collegemanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AttendanceItem {
    private String subject;
    private int percentage;
}