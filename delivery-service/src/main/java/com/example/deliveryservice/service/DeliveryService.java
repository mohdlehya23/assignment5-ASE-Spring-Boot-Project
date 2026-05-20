package com.example.deliveryservice.service;

import com.example.deliveryservice.dto.DeliveryDto;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeliveryService {

    public DeliveryDto scheduleDelivery(DeliveryDto deliveryDto) {
        // Simulate delivery scheduling
        deliveryDto.setStatus("DISPATCHED");
        return deliveryDto;
    }

    public Optional<DeliveryDto> trackDelivery(String orderId) {
        // Simulating search
        return Optional.of(new DeliveryDto(orderId, "DISPATCHED", "123 Main St"));
    }
}
