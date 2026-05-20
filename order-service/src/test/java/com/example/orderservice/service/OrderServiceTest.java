package com.example.orderservice.service;

import com.example.orderservice.dto.MenuItemDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

public class OrderServiceTest {

    private RestTemplate restTemplate;
    private OrderService orderService;

    @BeforeEach
    public void setup() {
        restTemplate = Mockito.mock(RestTemplate.class);
        orderService = new OrderService(restTemplate);
        ReflectionTestUtils.setField(orderService, "menuServiceUrl", "http://localhost:8081/api/menu");
    }

    @Test
    public void testCreateOrder_Success() {
        MenuItemDto mockItem = new MenuItemDto();
        mockItem.setItemId("1");
        mockItem.setName("Beef Burger");
        mockItem.setAvailable(true);

        when(restTemplate.getForEntity(anyString(), eq(MenuItemDto.class)))
                .thenReturn(new ResponseEntity<>(mockItem, HttpStatus.OK));

        OrderService.OrderResult result = orderService.createOrder("1");

        assertTrue(result.isSuccess());
        assertEquals(200, result.getStatus());
        assertEquals("Success! Order placed for: Beef Burger", result.getMessage());
    }

    @Test
    public void testCreateOrder_ItemNotAvailable() {
        MenuItemDto mockItem = new MenuItemDto();
        mockItem.setItemId("2");
        mockItem.setName("Vegan Burger");
        mockItem.setAvailable(false);

        when(restTemplate.getForEntity(anyString(), eq(MenuItemDto.class)))
                .thenReturn(new ResponseEntity<>(mockItem, HttpStatus.OK));

        OrderService.OrderResult result = orderService.createOrder("2");

        assertFalse(result.isSuccess());
        assertEquals(400, result.getStatus());
        assertEquals("Failed: Item is not available right now.", result.getMessage());
    }

    @Test
    public void testCreateOrder_ItemNotFound() {
        when(restTemplate.getForEntity(anyString(), eq(MenuItemDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        OrderService.OrderResult result = orderService.createOrder("99");

        assertFalse(result.isSuccess());
        assertEquals(404, result.getStatus());
        assertEquals("Failed: Item not found.", result.getMessage());
    }
}
