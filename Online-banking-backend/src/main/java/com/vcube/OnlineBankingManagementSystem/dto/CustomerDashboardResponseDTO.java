package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class CustomerDashboardResponseDTO {

    private String customerName;

    private String email;

    private long totalAccounts;

    private long activeAccounts;

    private BigDecimal totalBalance;

    private long pendingLoans;

    private long unreadNotifications;

    private List<TransactionHistoryResponseDTO> recentTransactions;
}