package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.model.Payment;
import com.harsh.collegemanagementsystem.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment getPayment(String rid) {
        return paymentRepository.findByRegistrationId(rid)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void pay(String rid) {

        Payment p = paymentRepository.findByRegistrationId(rid)
                .orElseThrow(() -> new RuntimeException("Not found"));

        p.setStatus("PAID");
        paymentRepository.save(p);
    }
}