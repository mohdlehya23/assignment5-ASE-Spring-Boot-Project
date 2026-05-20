package com.example.userservice.service;

import com.example.userservice.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    public UserDto registerUser(UserDto userDto) {
        // Hardcoded registration simulation
        userDto.setId(UUID.randomUUID().toString());
        return userDto;
    }

    public Optional<UserDto> getUserById(String id) {
        // Hardcoded simulation
        if ("123".equals(id)) {
            return Optional.of(new UserDto(id, "testuser", "test@test.com"));
        }
        return Optional.empty();
    }
}
