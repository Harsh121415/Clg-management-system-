package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.config.JwtUtil;
import com.harsh.collegemanagementsystem.dto.LoginRequest;
import com.harsh.collegemanagementsystem.dto.LoginResponse;
import com.harsh.collegemanagementsystem.model.User;
import com.harsh.collegemanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByRegistrationId(request.getRegistrationId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getRegistrationId());

        return new LoginResponse(
                user.getName(),
                user.getRole(),
                token
        );
    }
}
