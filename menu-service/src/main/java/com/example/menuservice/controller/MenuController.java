/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.menuservice.controller;

import com.example.menuservice.dto.MenuItemDto;
import com.example.menuservice.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    @Autowired
    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/items/{itemId}")
    public ResponseEntity<MenuItemDto> getMenuItem(@PathVariable String itemId) {
        System.out.println("Received request to get menu item with ID: " + itemId);
        Optional<MenuItemDto> menuItemDtoOptional = menuService.getMenuItemById(itemId);
        
        return menuItemDtoOptional
                .map(menuItemDto -> {
                    System.out.println("Menu item found: " + menuItemDto.getName());
                    return ResponseEntity.ok(menuItemDto);
                })
                .orElseGet(() -> {
                    System.out.println("Menu item with ID " + itemId + " not found");
                    return ResponseEntity.notFound().build();
                });
    }
}