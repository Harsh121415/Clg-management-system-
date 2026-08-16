package com.harsh.collegemanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NoticeItem {
    private String title;
    private String description;
    private String date;
}