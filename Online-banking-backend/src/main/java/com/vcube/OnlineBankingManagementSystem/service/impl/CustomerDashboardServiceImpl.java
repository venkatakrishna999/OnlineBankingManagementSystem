package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.CustomerDashboardResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.TransactionHistoryResponseDTO;

import com.vcube.OnlineBankingManagementSystem.entity.Account;
import com.vcube.OnlineBankingManagementSystem.entity.Loan;
import com.vcube.OnlineBankingManagementSystem.entity.LoanStatus;
import com.vcube.OnlineBankingManagementSystem.entity.Notification;
import com.vcube.OnlineBankingManagementSystem.entity.Role;
import com.vcube.OnlineBankingManagementSystem.entity.Transaction;
import com.vcube.OnlineBankingManagementSystem.entity.User;

import com.vcube.OnlineBankingManagementSystem.repository.AccountRepository;
import com.vcube.OnlineBankingManagementSystem.repository.LoanRepository;
import com.vcube.OnlineBankingManagementSystem.repository.NotificationRepository;
import com.vcube.OnlineBankingManagementSystem.repository.TransactionRepository;
import com.vcube.OnlineBankingManagementSystem.repository.UserRepository;

import com.vcube.OnlineBankingManagementSystem.service.CustomerDashboardService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerDashboardServiceImpl implements CustomerDashboardService {

    private final UserRepository userRepository;

    private final AccountRepository accountRepository;

    private final LoanRepository loanRepository;

    private final NotificationRepository notificationRepository;

    private final TransactionRepository transactionRepository;

    @Override
    public CustomerDashboardResponseDTO getCustomerDashboard(String email) {

        // Find logged-in customer
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new RuntimeException("Only customers can access this dashboard");
        }

        // Get customer's bank accounts
        List<Account> accounts =
                accountRepository.findByUserUserId(user.getUserId());

        // Calculate total balance
        BigDecimal totalBalance = accounts.stream()
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Count active accounts
        long activeAccounts = accounts.stream()
                .filter(account ->
                        account.getAccountStatus().name().equals("ACTIVE"))
                .count();

        // Get customer's loans
        List<Loan> loans =
                loanRepository.findByUserUserIdOrderByApplicationDateDesc(
                        user.getUserId());

        // Count pending loans
        long pendingLoans = loans.stream()
                .filter(loan -> loan.getLoanStatus() == LoanStatus.PENDING)
                .count();

        // Get unread notifications
        List<Notification> notifications =
                notificationRepository
                        .findByUserUserIdAndReadStatusFalseOrderByCreatedAtDesc(
                                user.getUserId());

        // Get recent transactions
        List<Transaction> transactions =
                transactionRepository
                        .findByAccount_User_EmailOrderByCreatedAtDesc(email);

        // Display only latest five transactions
        List<TransactionHistoryResponseDTO> recentTransactions =
                transactions.stream()
                        .limit(5)
                        .map(this::convertToTransactionDTO)
                        .collect(Collectors.toList());

        // Prepare dashboard response
        CustomerDashboardResponseDTO dashboard =
                new CustomerDashboardResponseDTO();

        dashboard.setCustomerName(user.getFullName());

        dashboard.setEmail(user.getEmail());

        dashboard.setTotalAccounts(accounts.size());

        dashboard.setActiveAccounts(activeAccounts);

        dashboard.setTotalBalance(totalBalance);

        dashboard.setPendingLoans(pendingLoans);

        dashboard.setUnreadNotifications(notifications.size());

        dashboard.setRecentTransactions(recentTransactions);

        return dashboard;
    }

    // Convert Transaction entity into DTO
    private TransactionHistoryResponseDTO convertToTransactionDTO(
            Transaction transaction) {

        TransactionHistoryResponseDTO dto =
                new TransactionHistoryResponseDTO();

        dto.setTransactionId(transaction.getTransactionId());

        dto.setReferenceNumber(transaction.getReferenceNumber());

        dto.setAccountNumber(
                transaction.getAccount().getAccountNumber());

        dto.setTransactionType(transaction.getTransactionType().name());

        dto.setAmount(transaction.getAmount());

        dto.setBalanceAfter(transaction.getBalanceAfter());

        dto.setDescription(transaction.getDescription());

        dto.setTransactionDate(transaction.getCreatedAt());

        return dto;
    }
}