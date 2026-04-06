package com.example.finance_backend;

import com.example.finance_backend.model.Role;
import com.example.finance_backend.service.UserService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FinanceBackendApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(FinanceBackendApplication.class, args);
        System.out.println("========================================");
        System.out.println("Finance Backend Application Started!");
        System.out.println("========================================");
        System.out.println("API Base URL: http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("========================================");
    }
    
    @Bean
    public CommandLineRunner initData(UserService userService) {
        return args -> {
            // Create default users for testing
            try {
                userService.createUser("admin", "admin@finance.com", "admin123", Role.ADMIN);
                System.out.println("✓ Created Admin User - username: admin, password: admin123");
            } catch (Exception e) {
                System.out.println("! Admin user already exists");
            }
            
            try {
                userService.createUser("analyst", "analyst@finance.com", "analyst123", Role.ANALYST);
                System.out.println("✓ Created Analyst User - username: analyst, password: analyst123");
            } catch (Exception e) {
                System.out.println("! Analyst user already exists");
            }
            
            try {
                userService.createUser("viewer", "viewer@finance.com", "viewer123", Role.VIEWER);
                System.out.println("✓ Created Viewer User - username: viewer, password: viewer123");
            } catch (Exception e) {
                System.out.println("! Viewer user already exists");
            }
            
            System.out.println("========================================");
            System.out.println("Test Users Available:");
            System.out.println("1. Admin (Full Access) - admin/admin123");
            System.out.println("2. Analyst (Can CRUD transactions) - analyst/analyst123");
            System.out.println("3. Viewer (Read-only) - viewer/viewer123");
            System.out.println("========================================");
        };
    }
}