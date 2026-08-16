package com.harsh.collegemanagementsystem.repository;

import com.harsh.collegemanagementsystem.entity.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRepository extends JpaRepository<Chat, Long> {

    List<Chat> findByRegistrationId(String registrationId);
}