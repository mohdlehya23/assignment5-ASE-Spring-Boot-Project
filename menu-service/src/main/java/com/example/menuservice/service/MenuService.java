package com.example.menuservice.service;

import com.example.menuservice.dto.MenuItemDto;
import com.example.menuservice.model.MenuItem;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MenuService {

    public Optional<MenuItemDto> getMenuItemById(String itemId) {
        // Hardcoded logic for now. We can change this when we add a DB.
        if ("1".equals(itemId)) {
            return Optional.of(new MenuItemDto(itemId, "Beef Burger", 8.50, true));
        } else if ("2".equals(itemId)) {
            return Optional.of(new MenuItemDto(itemId, "Vegan Burger", 9.00, false));
        }
        return Optional.empty();
    }
}
