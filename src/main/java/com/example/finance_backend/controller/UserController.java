package com.example.finance_backend.controller;

import com.example.finance_backend.model.Role;
import com.example.finance_backend.model.User;
import com.example.finance_backend.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class UserController {
    
    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers(Authentication auth) {
        // Admin only - handled by SecurityConfig
        return ResponseEntity.ok(userService.getAllUsers());
    }
    
    @PutMapping("/users/{id}/role")
    public ResponseEntity<?> updateUserRole(@PathVariable Long id, @RequestParam Role role,
                                            Authentication auth) {
        User user = userService.updateUserRole(id, role);
        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("username", user.getUsername());
        response.put("role", user.getRole());
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/users/{id}/status")
    public ResponseEntity<?> updateUserStatus(@PathVariable Long id, @RequestParam boolean active,
                                              Authentication auth) {
        User user = userService.updateUserStatus(id, active);
        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("username", user.getUsername());
        response.put("active", user.isActive());
        return ResponseEntity.ok(response);
    }
}