package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.entity.Chat;
import com.harsh.collegemanagementsystem.repository.ChatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AiChatService {

    private final ChatRepository chatRepository;

    public String getReply(String message) {
        if (message == null || message.isBlank()) {
            return "Please enter a message so I can help you.";
        }

        String normalized = message.toLowerCase(Locale.ROOT);

        if (normalized.contains("attendance")) {
            return "You should maintain at least 75% attendance to be eligible for exams.";
        } else if (normalized.contains("marks") || normalized.contains("result")) {
            return "Focus on weak subjects and practice previous year papers.";
        } else if (normalized.contains("study") || normalized.contains("improve")) {
            return "Make a daily timetable, revise regularly and avoid distractions.";
        } else if (normalized.contains("fail")) {
            return "Don't worry. Identify weak areas and work consistently.";
        } else if (normalized.contains("hello") || normalized.contains("hi")) {
            return "Hello! I am your AI assistant. How can I help you?";
        } else {
            return "I suggest you stay consistent, attend classes and practice regularly.";
        }
    }

    public String getReply(String message, String rid) {
        if (message == null || message.isBlank()) {
            return "Please enter a message so I can help you.";
        }

        String reply = getReply(message);

        Chat chat = new Chat();
        chat.setRegistrationId(rid);
        chat.setMessage(message);
        chat.setReply(reply);

        chatRepository.save(chat);

        return reply;
    }
}