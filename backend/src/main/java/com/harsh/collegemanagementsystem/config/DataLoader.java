package com.harsh.collegemanagementsystem.config;

import com.harsh.collegemanagementsystem.model.User;
import com.harsh.collegemanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (userRepository.count() == 0) {

            User student = new User();
            student.setRegistrationId("STU001");
            student.setName("Harsh");
            student.setPassword(passwordEncoder.encode("123456"));
            student.setRole("STUDENT");

            User teacher = new User();
            teacher.setRegistrationId("FAC001");
            teacher.setName("Faculty");
            teacher.setPassword(passwordEncoder.encode("123456"));
            teacher.setRole("TEACHER");

            userRepository.save(student);
            userRepository.save(teacher);

            System.out.println("Default users added!");
        }
    }
}