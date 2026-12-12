package com.vcube.OnlineBankingManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.OnlineBankingManagementSystem.entity.Transaction;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccount_AccountIdOrderByCreatedAtDesc(
            Long accountId);

    List<Transaction> findByAccount_User_EmailOrderByCreatedAtDesc(
            String email);
    
    List<Transaction>
    findByAccount_AccountNumberAndAccount_User_EmailOrderByCreatedAtDesc(
            String accountNumber, String email);
}