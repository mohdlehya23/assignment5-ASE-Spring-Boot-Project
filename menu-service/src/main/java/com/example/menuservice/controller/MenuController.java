/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.menuservice.controller;

import com.example.menuservice.model.MenuItem;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @GetMapping("/items/{itemId}")
    public ResponseEntity<MenuItem> getMenuItem(@PathVariable String itemId) {
        MenuItem item = new MenuItem(itemId, "Beef Burger", 8.50, true);
        
        return ResponseEntity.ok(item);
    }
}