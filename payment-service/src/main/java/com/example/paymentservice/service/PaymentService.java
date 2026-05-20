package com.example.paymentservice.service;

import com.example.paymentservice.dto.PaymentDto;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentDto processPayment(PaymentDto paymentDto) {
        // Simulate payment processing
        paymentDto.setStatus("COMPLETED");
        return paymentDto;
    }
}
