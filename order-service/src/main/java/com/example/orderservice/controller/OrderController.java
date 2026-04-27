/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.orderservice.controller;

import com.example.orderservice.model.MenuItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/create")
    public ResponseEntity<String> createOrder(@RequestParam String itemId) {
       
        String menuServiceUrl = "http://localhost:8081/api/menu/items/" + itemId;
        
        try {
        
            ResponseEntity<MenuItem> response = restTemplate.getForEntity(menuServiceUrl, MenuItem.class);
            
           
            if (response.getStatusCode().is2xxSuccessful() && response.getBody().isAvailable()) {
                String itemName = response.getBody().getName();
                return ResponseEntity.ok("Success! Order placed for: " + itemName);
            } else {
                return ResponseEntity.badRequest().body("Failed: Item is not available right now.");
            }
         } catch (Exception e) {
   
    e.printStackTrace(); 
    
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Error: " + e.getMessage()); 
}
    }
}