package com.example.finance_backend.security;

import com.example.finance_backend.model.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleGuard {
    
    public boolean hasRole(Role requiredRole, Role userRole) {
        if (requiredRole == Role.ADMIN) {
            return userRole == Role.ADMIN;
        }
        if (requiredRole == Role.ANALYST) {
            return userRole == Role.ANALYST || userRole == Role.ADMIN;
        }
        if (requiredRole == Role.VIEWER) {
            return true;
        }
        return false;
    }
}