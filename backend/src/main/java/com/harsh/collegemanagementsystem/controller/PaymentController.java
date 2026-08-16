package com.harsh.collegemanagementsystem.controller;

import com.harsh.collegemanagementsystem.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping("/payment")
    public ResponseEntity<?> payment(Authentication auth) {
        return ResponseEntity.ok(paymentService.getPayment(auth.getName()));
    }

    @PostMapping("/payment/pay")
    public ResponseEntity<?> pay(Authentication auth) {
        paymentService.pay(auth.getName());
        return ResponseEntity.ok("Payment successful");
    }
}