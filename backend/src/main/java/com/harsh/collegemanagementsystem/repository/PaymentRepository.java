package com.harsh.collegemanagementsystem.repository;

import com.harsh.collegemanagementsystem.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByRegistrationId(String registrationId);
}
