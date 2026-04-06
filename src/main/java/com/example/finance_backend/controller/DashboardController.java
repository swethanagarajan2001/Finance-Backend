package com.example.finance_backend.controller;

import com.example.finance_backend.dto.DashboardSummaryDTO;
import com.example.finance_backend.model.User;
import com.example.finance_backend.service.DashboardService;
import com.example.finance_backend.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    
    private final DashboardService dashboardService;
    private final UserService userService;
    
    public DashboardController(DashboardService dashboardService, UserService userService) {
        this.dashboardService = dashboardService;
        this.userService = userService;
    }
    
    private User getCurrentUser(Authentication auth) {
        return userService.getUserByUsername(auth.getName());
    }
    
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryDTO> getDashboardSummary(Authentication auth) {
        User user = getCurrentUser(auth);
        DashboardSummaryDTO summary = dashboardService.getDashboardSummary(user);
        return ResponseEntity.ok(summary);
    }
    
    @GetMapping("/recent")
    public ResponseEntity<?> getRecentActivity(@RequestParam(defaultValue = "10") int limit,
                                               Authentication auth) {
        User user = getCurrentUser(auth);
        Map<String, Object> recent = dashboardService.getRecentActivity(user, limit);
        return ResponseEntity.ok(recent);
    }
}
