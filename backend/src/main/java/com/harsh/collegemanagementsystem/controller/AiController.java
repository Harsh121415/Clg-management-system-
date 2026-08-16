package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.entity.Chat;
import com.harsh.collegemanagementsystem.repository.AttendanceRepository;
import com.harsh.collegemanagementsystem.repository.ChatRepository;
import com.harsh.collegemanagementsystem.repository.ResultRepository;
import com.harsh.collegemanagementsystem.service.AiChatService;
import com.harsh.collegemanagementsystem.service.AiIntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiIntegrationService aiService;
    private final AiChatService aiChatService;
    private final AttendanceRepository attendanceRepository;
    private final ResultRepository resultRepository;
    private final ChatRepository chatRepository;

    @GetMapping("/analyze")
    public ResponseEntity<?> analyze(Authentication auth) {
        String rid = auth.getName();

        int attendance = (int) attendanceRepository
                .findByRegistrationId(rid)
                .stream()
                .mapToInt(a -> a.getPercentage())
                .average()
                .orElse(0);

        int marks = (int) resultRepository
                .findByRegistrationId(rid)
                .stream()
                .mapToInt(r -> r.getMarks())
                .average()
                .orElse(0);

        Map<String, Object> aiResult = aiService.getPrediction(attendance, marks);

        int score = (int) (attendance * 0.4 + marks * 0.6);

        String suggestion;
        if (score < 50) {
            suggestion = "Focus on basics and attend classes regularly";
        } else if (score < 75) {
            suggestion = "Improve weak subjects and consistency";
        } else {
            suggestion = "Great performance, keep it up";
        }

        List<String> weakSubjects = resultRepository
                .findByRegistrationId(rid)
                .stream()
                .filter(r -> r.getMarks() < 50)
                .map(r -> r.getSubject())
                .toList();

        Map<String, Object> response = Map.of(
                "attendance", attendance,
                "marks", marks,
                "prediction", aiResult.get("prediction"),
                "score", score,
                "suggestion", suggestion,
                "weakSubjects", weakSubjects
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/chat")
    public Map<String, String> chat(
            @RequestBody Map<String, String> body,
            Authentication auth
    ) {

        String msg = body.get("message");
        if (msg == null || msg.isBlank()) {
            return Map.of("reply", "Please provide a message.");
        }
        if (auth == null) {
            return Map.of("reply", aiChatService.getReply(msg));
        }
        String rid = auth.getName();

        String reply = aiChatService.getReply(msg, rid);

        return Map.of("reply", reply);
    }
    @GetMapping("/chat/history")
    public List<Chat> getHistory(Authentication auth) {

        String rid = auth.getName(); // logged user

        return chatRepository.findByRegistrationId(rid);
    }
}
