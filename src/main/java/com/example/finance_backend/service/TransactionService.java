// service/TransactionService.java - Complete fixed version
package com.example.finance_backend.service;

import com.example.finance_backend.dto.TransactionDTO;
import com.example.finance_backend.model.Transaction;
import com.example.finance_backend.model.TransactionType;
import com.example.finance_backend.model.User;
import com.example.finance_backend.repository.TransactionRepository;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    
    private final TransactionRepository transactionRepository;
    
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    
    public Transaction createTransaction(TransactionDTO dto, User user) {
        Transaction transaction = new Transaction();
        transaction.setAmount(dto.getAmount());
        transaction.setType(TransactionType.valueOf(dto.getType().toUpperCase()));
        transaction.setCategory(dto.getCategory());
        transaction.setDate(dto.getDate());
        transaction.setDescription(dto.getDescription());
        transaction.setUser(user);
        transaction.setCreatedAt(LocalDateTime.now());
        transaction.setUpdatedAt(LocalDateTime.now());
        transaction.setDeleted(false);
        
        return transactionRepository.save(transaction);
    }
    
    public List<Transaction> getUserTransactions(User user) {
        return transactionRepository.findByUserAndDeletedFalse(user);
    }
    
    public Transaction getTransactionById(Long id, User user) {
        Transaction transaction = transactionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Transaction not found"));
        
        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access to transaction");
        }
        
        return transaction;
    }
    
    public Transaction updateTransaction(Long id, TransactionDTO dto, User user) {
        Transaction transaction = getTransactionById(id, user);
        transaction.setAmount(dto.getAmount());
        transaction.setType(TransactionType.valueOf(dto.getType().toUpperCase()));
        transaction.setCategory(dto.getCategory());
        transaction.setDate(dto.getDate());
        transaction.setDescription(dto.getDescription());
        transaction.setUpdatedAt(LocalDateTime.now());
        
        return transactionRepository.save(transaction);
    }
    
    public void deleteTransaction(Long id, User user) {
        Transaction transaction = getTransactionById(id, user);
        transaction.setDeleted(true);
        transaction.setUpdatedAt(LocalDateTime.now());
        transactionRepository.save(transaction);
    }
    
    public List<Transaction> filterTransactions(User user, String category, String type, 
                                                LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactions = getUserTransactions(user);
        
        return transactions.stream()
            .filter(t -> category == null || t.getCategory().equalsIgnoreCase(category))
            .filter(t -> type == null || t.getType().name().equalsIgnoreCase(type))
            .filter(t -> startDate == null || !t.getDate().isBefore(startDate))
            .filter(t -> endDate == null || !t.getDate().isAfter(endDate))
            .collect(Collectors.toList());
    }
}