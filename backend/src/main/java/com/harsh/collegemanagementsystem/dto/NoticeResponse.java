package com.harsh.collegemanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class NoticeResponse {
    private List<NoticeItem> notices;
}