package com.example.deliveryservice.controller;

import com.example.deliveryservice.dto.DeliveryDto;
import com.example.deliveryservice.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    @Autowired
    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping("/schedule")
    public ResponseEntity<DeliveryDto> scheduleDelivery(@RequestBody DeliveryDto deliveryDto) {
        System.out.println("Scheduling delivery for order: " + deliveryDto.getOrderId());
        DeliveryDto scheduled = deliveryService.scheduleDelivery(deliveryDto);
        return ResponseEntity.ok(scheduled);
    }

    @GetMapping("/track/{orderId}")
    public ResponseEntity<DeliveryDto> trackDelivery(@PathVariable String orderId) {
        System.out.println("Tracking delivery for order: " + orderId);
        return deliveryService.trackDelivery(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
