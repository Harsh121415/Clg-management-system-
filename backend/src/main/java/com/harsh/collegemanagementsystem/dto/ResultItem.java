package com.harsh.collegemanagementsystem.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResultItem {
    private String subject;
    private int marks;
    private int maxMarks;
}