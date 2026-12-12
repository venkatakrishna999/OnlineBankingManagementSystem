package com.vcube.OnlineBankingManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminDashboardResponseDTO {

    private long totalCustomers;

    private long totalAdmins;

    private long totalAccounts;

    private long activeAccounts;

    private long blockedAccounts;

    private long pendingLoans;

    private long approvedLoans;

    private long rejectedLoans;
}