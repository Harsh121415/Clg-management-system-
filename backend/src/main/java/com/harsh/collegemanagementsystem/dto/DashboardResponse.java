package com.harsh.collegemanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private String name;
    private int attendance;
    private String course;
}
