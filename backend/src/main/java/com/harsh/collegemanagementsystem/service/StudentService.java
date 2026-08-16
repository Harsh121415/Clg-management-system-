package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.dto.DashboardResponse;
import com.harsh.collegemanagementsystem.model.User;
import com.harsh.collegemanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final UserRepository userRepository;

    public DashboardResponse getDashboard(String rid) {

        User user = userRepository.findByRegistrationId(rid)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new DashboardResponse(
                user.getName(),
                72, // dummy attendance
                user.getCourse()
        );
    }
}
