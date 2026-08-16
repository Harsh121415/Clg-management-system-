package com.harsh.collegemanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ResultResponse {
    private List<ResultItem> results;
}
