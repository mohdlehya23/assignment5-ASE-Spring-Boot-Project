package com.example.orderservice.service;

import com.example.orderservice.dto.MenuItemDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final RestTemplate restTemplate;

    @Value("${menu.service.url}")
    private String menuServiceUrl;

    @Autowired
    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public OrderResult createOrder(String itemId) {
        String url = menuServiceUrl + "/items/" + itemId;
        System.out.println("Calling Menu Service to fetch item: " + url);

        try {
            ResponseEntity<MenuItemDto> response = restTemplate.getForEntity(url, MenuItemDto.class);
            MenuItemDto menuItem = response.getBody();

            if (menuItem != null && menuItem.isAvailable()) {
                System.out.println("Order successfully created for item: " + menuItem.getName());
                return new OrderResult(true, "Success! Order placed for: " + menuItem.getName(), 200);
            } else {
                System.out.println("Item " + itemId + " is not available.");
                return new OrderResult(false, "Failed: Item is not available right now.", 400);
            }
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                System.out.println("Item " + itemId + " not found in Menu Service.");
                return new OrderResult(false, "Failed: Item not found.", 404);
            }
            System.err.println("Error communicating with Menu Service: " + e.getMessage());
            return new OrderResult(false, "Error: Unable to connect to Menu Service.", 500);
        } catch (Exception e) {
            System.err.println("Error communicating with Menu Service: " + e.getMessage());
            return new OrderResult(false, "Error: Unable to connect to Menu Service.", 500);
        }
    }

    public static class OrderResult {
        private final boolean success;
        private final String message;
        private final int status;

        public OrderResult(boolean success, String message, int status) {
            this.success = success;
            this.message = message;
            this.status = status;
        }

        public boolean isSuccess() { return success; }
        public String getMessage() { return message; }
        public int getStatus() { return status; }
    }
}
