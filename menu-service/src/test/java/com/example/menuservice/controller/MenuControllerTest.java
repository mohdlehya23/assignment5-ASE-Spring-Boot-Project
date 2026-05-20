package com.example.menuservice.controller;

import com.example.menuservice.dto.MenuItemDto;
import com.example.menuservice.service.MenuService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class MenuControllerTest {

    @Test
    public void testGetMenuItem_Found() {
        MenuService menuService = Mockito.mock(MenuService.class);
        MenuController menuController = new MenuController(menuService);

        MenuItemDto mockItem = new MenuItemDto("1", "Beef Burger", 8.50, true);
        when(menuService.getMenuItemById("1")).thenReturn(Optional.of(mockItem));

        ResponseEntity<MenuItemDto> response = menuController.getMenuItem("1");

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Beef Burger", response.getBody().getName());
    }

    @Test
    public void testGetMenuItem_NotFound() {
        MenuService menuService = Mockito.mock(MenuService.class);
        MenuController menuController = new MenuController(menuService);

        when(menuService.getMenuItemById("99")).thenReturn(Optional.empty());

        ResponseEntity<MenuItemDto> response = menuController.getMenuItem("99");

        assertEquals(404, response.getStatusCode().value());
    }
}
