package com.knowledge.practice.paymentservice.controller;

import com.knowledge.practice.paymentservice.model.Payment;
import com.knowledge.practice.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentRepository paymentRepository;

    @PostMapping("/process")
    public void processPayment(@RequestBody Payment payment) {
        payment.setStatus("COMPLETED");
        paymentRepository.save(payment);
    }
}
