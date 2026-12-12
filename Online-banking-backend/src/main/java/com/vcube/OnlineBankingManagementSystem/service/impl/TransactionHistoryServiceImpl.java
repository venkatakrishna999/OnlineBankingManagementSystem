package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.TransactionHistoryResponseDTO;

import com.vcube.OnlineBankingManagementSystem.entity.Transaction;

import com.vcube.OnlineBankingManagementSystem.repository.TransactionRepository;

import com.vcube.OnlineBankingManagementSystem.service.TransactionHistoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TransactionHistoryServiceImpl
        implements TransactionHistoryService {

    private final TransactionRepository transactionRepository;

    @Override
    public List<TransactionHistoryResponseDTO> getMyTransactions(
            String email) {

        return transactionRepository
                .findByAccount_User_EmailOrderByCreatedAtDesc(email)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<TransactionHistoryResponseDTO> getAccountTransactions(
            String accountNumber, String email) {

        List<Transaction> transactions =
                transactionRepository
                .findByAccount_AccountNumberAndAccount_User_EmailOrderByCreatedAtDesc(
                        accountNumber, email);

        return transactions.stream()
                .map(this::mapToDTO)
                .toList();
    }

    private TransactionHistoryResponseDTO mapToDTO(
            Transaction transaction) {

        TransactionHistoryResponseDTO response =
                new TransactionHistoryResponseDTO();

        response.setTransactionId(
                transaction.getTransactionId());

        response.setReferenceNumber(
                transaction.getReferenceNumber());

        response.setAccountNumber(
                transaction.getAccount().getAccountNumber());

        response.setTransactionType(
                transaction.getTransactionType().name());

        response.setAmount(transaction.getAmount());

        response.setBalanceAfter(
                transaction.getBalanceAfter());

        response.setDescription(
                transaction.getDescription());

        response.setTransactionDate(
                transaction.getCreatedAt());

        return response;
    }
}