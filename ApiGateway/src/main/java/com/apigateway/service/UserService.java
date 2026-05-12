package com.apigateway.service;

import com.apigateway.dto.UserResponse;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class UserService {
    
    public List<UserResponse> getAllUsers() {
        return Arrays.asList(
            new UserResponse(1L, "prathyusha", "prathyusha@example.com", "ADMIN"),
            new UserResponse(2L, "prathyu", "prathyu@example.com", "USER"),
            new UserResponse(3L, "priya", "priya@example.com", "USER"),
            new UserResponse(4L, "pavani", "pavani@example.com", "MANAGER")
        );
    }
    
    public UserResponse getUserById(Long id) {
        return new UserResponse(id, "User " + id, "user" + id + "@example.com", "USER");
    }
}