package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.AccountType;

import lombok.Data;

@Data
public class AdminAccountResponseDTO {

    private Long accountId;

    private String accountNumber;

    private AccountType accountType;

    private BigDecimal balance;

    private AccountStatus accountStatus;

    private String customerName;

    private String customerEmail;

    private LocalDateTime createdAt;
}