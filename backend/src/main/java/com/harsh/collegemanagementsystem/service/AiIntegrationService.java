package com.harsh.collegemanagementsystem.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AiIntegrationService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Object> getPrediction(int attendance, int marks) {

        String url = "http://localhost:8000/predict?attendance="
                + attendance + "&marks=" + marks;

        return restTemplate.getForObject(url, Map.class);
    }
}