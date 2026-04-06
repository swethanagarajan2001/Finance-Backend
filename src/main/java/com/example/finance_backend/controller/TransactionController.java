package com.example.finance_backend.controller;

import com.example.finance_backend.dto.TransactionDTO;
import com.example.finance_backend.model.Role;
import com.example.finance_backend.model.Transaction;
import com.example.finance_backend.model.User;
import com.example.finance_backend.security.RoleGuard;
import com.example.finance_backend.service.TransactionService;
import com.example.finance_backend.service.UserService;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    
    private final TransactionService transactionService;
    private final UserService userService;
    private final RoleGuard roleGuard;
    
    public TransactionController(TransactionService transactionService, 
                                 UserService userService,
                                 RoleGuard roleGuard) {
        this.transactionService = transactionService;
        this.userService = userService;
        this.roleGuard = roleGuard;
    }
    
    private User getCurrentUser(Authentication auth) {
        return userService.getUserByUsername(auth.getName());
    }
    
    @PostMapping
    public ResponseEntity<?> createTransaction(@Valid @RequestBody TransactionDTO dto, 
                                               Authentication auth) {
        User user = getCurrentUser(auth);
        
        if (user.getRole() == Role.VIEWER) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(Map.of("error", "Viewers cannot create transactions"));
        }
        
        Transaction transaction = transactionService.createTransaction(dto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }
    
    @GetMapping
    public ResponseEntity<?> getUserTransactions(Authentication auth) {
        User user = getCurrentUser(auth);
        List<Transaction> transactions = transactionService.getUserTransactions(user);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getTransaction(@PathVariable Long id, Authentication auth) {
        User user = getCurrentUser(auth);
        Transaction transaction = transactionService.getTransactionById(id, user);
        return ResponseEntity.ok(transaction);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTransaction(@PathVariable Long id, 
                                               @Valid @RequestBody TransactionDTO dto,
                                               Authentication auth) {
        User user = getCurrentUser(auth);
        
        if (user.getRole() == Role.VIEWER) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(Map.of("error", "Viewers cannot update transactions"));
        }
        
        Transaction transaction = transactionService.updateTransaction(id, dto, user);
        return ResponseEntity.ok(transaction);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTransaction(@PathVariable Long id, Authentication auth) {
        User user = getCurrentUser(auth);
        
        if (user.getRole() == Role.VIEWER) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(Map.of("error", "Viewers cannot delete transactions"));
        }
        
        transactionService.deleteTransaction(id, user);
        return ResponseEntity.ok(Map.of("message", "Transaction deleted successfully"));
    }
    
    @GetMapping("/filter")
    public ResponseEntity<?> filterTransactions(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Authentication auth) {
        
        User user = getCurrentUser(auth);
        List<Transaction> transactions = transactionService.filterTransactions(
            user, category, type, startDate, endDate);
        
        Map<String, Object> response = new HashMap<>();
        response.put("count", transactions.size());
        response.put("transactions", transactions);
        
        return ResponseEntity.ok(response);
    }
}
