package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.DepositRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.DepositResponseDTO;

import com.vcube.OnlineBankingManagementSystem.entity.Account;
import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.Transaction;
import com.vcube.OnlineBankingManagementSystem.entity.TransactionType;

import com.vcube.OnlineBankingManagementSystem.repository.AccountRepository;
import com.vcube.OnlineBankingManagementSystem.repository.TransactionRepository;

import com.vcube.OnlineBankingManagementSystem.service.DepositService;

import lombok.RequiredArgsConstructor;
import com.vcube.OnlineBankingManagementSystem.service.NotificationService;
@Service
@RequiredArgsConstructor
public class DepositServiceImpl implements DepositService {

    private final AccountRepository accountRepository;

    private final TransactionRepository transactionRepository;

    private final NotificationService notificationService;
    
    @Override
    @Transactional
    public DepositResponseDTO deposit(
            DepositRequestDTO request, String email) {

        Account account = accountRepository
                .findByAccountNumberForUpdate(request.getAccountNumber())
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        if (!account.getUser().getEmail().equals(email)) {
            throw new RuntimeException(
                    "You are not authorized to deposit into this account");
        }

        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Account is not active");
        }

        BigDecimal amount = request.getAmount();

        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.scale() > 2) {

            throw new IllegalArgumentException(
                    "Invalid deposit amount");
        }

        BigDecimal previousBalance = account.getBalance();

        BigDecimal currentBalance = previousBalance.add(amount);

        account.setBalance(currentBalance);

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setReferenceNumber(
                "DEP" + UUID.randomUUID()
                        .toString().replace("-", "")
                        .substring(0, 12).toUpperCase());

        transaction.setTransactionType(TransactionType.DEPOSIT);

        transaction.setAmount(amount);

        transaction.setBalanceAfter(currentBalance);

        transaction.setDescription("Account deposit");

        transaction.setCreatedAt(LocalDateTime.now());

        transaction.setAccount(account);

        Transaction savedTransaction =
                transactionRepository.save(transaction);
        notificationService.createNotification(
                account.getUser().getUserId(),
                "Deposit Successful",
                "Your account " + account.getAccountNumber()
                        + " has been credited with Rs. " + request.getAmount()
        );

        DepositResponseDTO response = new DepositResponseDTO();

        response.setTransactionId(
                savedTransaction.getTransactionId());

        response.setReferenceNumber(
                savedTransaction.getReferenceNumber());

        response.setAccountNumber(account.getAccountNumber());

        response.setDepositedAmount(amount);

        response.setPreviousBalance(previousBalance);

        response.setCurrentBalance(currentBalance);

        response.setTransactionType("DEPOSIT");

        response.setMessage("Deposit successful");

        response.setTransactionDate(
                savedTransaction.getCreatedAt());

        return response;
    }
}