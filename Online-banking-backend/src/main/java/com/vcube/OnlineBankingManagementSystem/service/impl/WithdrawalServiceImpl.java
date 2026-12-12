package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.WithdrawalRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.WithdrawalResponseDTO;

import com.vcube.OnlineBankingManagementSystem.entity.Account;
import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.Transaction;
import com.vcube.OnlineBankingManagementSystem.entity.TransactionType;

import com.vcube.OnlineBankingManagementSystem.repository.AccountRepository;
import com.vcube.OnlineBankingManagementSystem.repository.TransactionRepository;

import com.vcube.OnlineBankingManagementSystem.service.WithdrawalService;
import com.vcube.OnlineBankingManagementSystem.service.NotificationService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WithdrawalServiceImpl implements WithdrawalService {

    private final AccountRepository accountRepository;

    private final TransactionRepository transactionRepository;
    private final NotificationService notificationService;
    @Override
    @Transactional
    public WithdrawalResponseDTO withdraw(
            WithdrawalRequestDTO request, String email) {

        Account account = accountRepository
                .findByAccountNumberForUpdate(request.getAccountNumber())
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        // Verify account ownership
        if (!account.getUser().getEmail().equals(email)) {
            throw new RuntimeException(
                    "You are not authorized to access this account");
        }

        // Check account status
        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Account is not active");
        }

        BigDecimal amount = request.getAmount();

        // Validate withdrawal amount
        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.scale() > 2) {

            throw new IllegalArgumentException(
                    "Invalid withdrawal amount");
        }

        BigDecimal previousBalance = account.getBalance();

        // Check sufficient balance
        if (previousBalance.compareTo(amount) < 0) {
            throw new RuntimeException(
                    "Insufficient account balance");
        }

        // Calculate new balance
        BigDecimal currentBalance = previousBalance.subtract(amount);

        account.setBalance(currentBalance);

        accountRepository.save(account);

        // Create transaction record
        Transaction transaction = new Transaction();

        transaction.setReferenceNumber(
                "WDL" + UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 12)
                        .toUpperCase());

        transaction.setTransactionType(TransactionType.WITHDRAWAL);

        transaction.setAmount(amount);

        transaction.setBalanceAfter(currentBalance);

        transaction.setDescription("Account withdrawal");

        transaction.setCreatedAt(LocalDateTime.now());

        transaction.setAccount(account);

        Transaction savedTransaction =
                transactionRepository.save(transaction);
        notificationService.createNotification(
                account.getUser().getUserId(),
                "Withdrawal Successful",
                "Rs. " + request.getAmount()
                        + " has been debited from your account "
                        + account.getAccountNumber()
        );

        // Prepare response
        WithdrawalResponseDTO response = new WithdrawalResponseDTO();

        response.setTransactionId(
                savedTransaction.getTransactionId());

        response.setReferenceNumber(
                savedTransaction.getReferenceNumber());

        response.setAccountNumber(account.getAccountNumber());

        response.setWithdrawnAmount(amount);

        response.setPreviousBalance(previousBalance);

        response.setCurrentBalance(currentBalance);

        response.setTransactionType("WITHDRAWAL");

        response.setMessage("Withdrawal successful");

        response.setTransactionDate(
                savedTransaction.getCreatedAt());

        return response;
    }
}