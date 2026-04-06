// service/DashboardService.java - Fixed version
package com.example.finance_backend.service;

import com.example.finance_backend.dto.DashboardSummaryDTO;
import com.example.finance_backend.model.Transaction;
import com.example.finance_backend.model.TransactionType;
import com.example.finance_backend.model.User;
import com.example.finance_backend.repository.TransactionRepository;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    
    private final TransactionRepository transactionRepository;
    
    public DashboardService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    
    public DashboardSummaryDTO getDashboardSummary(User user) {
        List<Transaction> transactions = transactionRepository.findByUserAndDeletedFalse(user);
        
        // Calculate totals
        Double totalIncome = transactions.stream()
            .filter(t -> t.getType() == TransactionType.INCOME)
            .mapToDouble(Transaction::getAmount)
            .sum();
        
        Double totalExpenses = transactions.stream()
            .filter(t -> t.getType() == TransactionType.EXPENSE)
            .mapToDouble(Transaction::getAmount)
            .sum();
        
        Double netBalance = totalIncome - totalExpenses;
        
        // Category totals
        Map<String, Double> categoryTotals = transactions.stream()
            .collect(Collectors.groupingBy(
                Transaction::getCategory,
                Collectors.summingDouble(Transaction::getAmount)
            ));
        
        // Monthly trends
        Map<String, Double> monthlyTrends = transactions.stream()
            .collect(Collectors.groupingBy(
                t -> t.getDate().format(DateTimeFormatter.ofPattern("yyyy-MM")),
                Collectors.summingDouble(Transaction::getAmount)
            ));
        
        // Create and return DTO using constructor instead of builder
        return new DashboardSummaryDTO(
            totalIncome,
            totalExpenses,
            netBalance,
            categoryTotals,
            monthlyTrends,
            (long) transactions.size()
        );
    }
    
    public Map<String, Object> getRecentActivity(User user, int limit) {
        List<Transaction> transactions = transactionRepository.findByUserAndDeletedFalse(user);
        
        List<Map<String, Object>> recent = transactions.stream()
            .sorted((t1, t2) -> t2.getDate().compareTo(t1.getDate()))
            .limit(limit)
            .map(t -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", t.getId());
                map.put("amount", t.getAmount());
                map.put("type", t.getType());
                map.put("category", t.getCategory());
                map.put("date", t.getDate());
                map.put("description", t.getDescription());
                return map;
            })
            .collect(Collectors.toList());
        
        Map<String, Object> result = new HashMap<>();
        result.put("recentTransactions", recent);
        result.put("totalCount", transactions.size());
        
        return result;
    }
}