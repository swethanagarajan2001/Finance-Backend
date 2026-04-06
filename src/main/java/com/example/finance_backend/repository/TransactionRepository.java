package com.example.finance_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.finance_backend.model.Transaction;
import com.example.finance_backend.model.TransactionType;
import com.example.finance_backend.model.User;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserAndDeletedFalse(User user);
    List<Transaction> findByUserAndDeletedFalseAndDateBetween(User user, LocalDate startDate, LocalDate endDate);
    List<Transaction> findByUserAndDeletedFalseAndCategory(User user, String category);
    List<Transaction> findByUserAndDeletedFalseAndType(User user, TransactionType type);
    
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user = :user AND t.type = :type AND t.deleted = false")
    Double sumByUserAndType(@Param("user") User user, @Param("type") TransactionType type);
    
    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t WHERE t.user = :user AND t.type = :type AND t.deleted = false GROUP BY t.category")
    List<Object[]> sumByCategory(@Param("user") User user, @Param("type") TransactionType type);
}