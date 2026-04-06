// dto/DashboardSummaryDTO.java - Complete working version
package com.example.finance_backend.dto;

import java.util.Map;

public class DashboardSummaryDTO {
    private Double totalIncome;
    private Double totalExpenses;
    private Double netBalance;
    private Map<String, Double> categoryTotals;
    private Map<String, Double> monthlyTrends;
    private Long totalTransactions;
    
    // Default constructor
    public DashboardSummaryDTO() {}
    
    // Constructor with all fields
    public DashboardSummaryDTO(Double totalIncome, Double totalExpenses, Double netBalance,
                               Map<String, Double> categoryTotals, Map<String, Double> monthlyTrends,
                               Long totalTransactions) {
        this.totalIncome = totalIncome;
        this.totalExpenses = totalExpenses;
        this.netBalance = netBalance;
        this.categoryTotals = categoryTotals;
        this.monthlyTrends = monthlyTrends;
        this.totalTransactions = totalTransactions;
    }
    
    // Getters and Setters
    public Double getTotalIncome() {
        return totalIncome;
    }
    
    public void setTotalIncome(Double totalIncome) {
        this.totalIncome = totalIncome;
    }
    
    public Double getTotalExpenses() {
        return totalExpenses;
    }
    
    public void setTotalExpenses(Double totalExpenses) {
        this.totalExpenses = totalExpenses;
    }
    
    public Double getNetBalance() {
        return netBalance;
    }
    
    public void setNetBalance(Double netBalance) {
        this.netBalance = netBalance;
    }
    
    public Map<String, Double> getCategoryTotals() {
        return categoryTotals;
    }
    
    public void setCategoryTotals(Map<String, Double> categoryTotals) {
        this.categoryTotals = categoryTotals;
    }
    
    public Map<String, Double> getMonthlyTrends() {
        return monthlyTrends;
    }
    
    public void setMonthlyTrends(Map<String, Double> monthlyTrends) {
        this.monthlyTrends = monthlyTrends;
    }
    
    public Long getTotalTransactions() {
        return totalTransactions;
    }
    
    public void setTotalTransactions(Long totalTransactions) {
        this.totalTransactions = totalTransactions;
    }
}