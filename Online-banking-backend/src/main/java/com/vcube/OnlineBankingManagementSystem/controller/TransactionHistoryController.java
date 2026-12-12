package com.vcube.OnlineBankingManagementSystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.vcube.OnlineBankingManagementSystem.dto.TransactionHistoryResponseDTO;

import com.vcube.OnlineBankingManagementSystem.service.TransactionHistoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionHistoryController {

    private final TransactionHistoryService transactionHistoryService;

    @GetMapping("/my-transactions")
    public ResponseEntity<List<TransactionHistoryResponseDTO>>
            getMyTransactions(Authentication authentication) {

        return ResponseEntity.ok(
                transactionHistoryService.getMyTransactions(
                        authentication.getName()));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<TransactionHistoryResponseDTO>>
            getAccountTransactions(
                    @PathVariable String accountNumber,
                    Authentication authentication) {

        return ResponseEntity.ok(
                transactionHistoryService.getAccountTransactions(
                        accountNumber, authentication.getName()));
    }
}