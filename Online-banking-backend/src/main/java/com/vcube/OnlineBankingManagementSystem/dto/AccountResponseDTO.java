package com.vcube.OnlineBankingManagementSystem.dto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.AccountType;

import lombok.Data;

@Data
public class AccountResponseDTO {

    private Long accountId;

    private String accountNumber;

    private AccountType accountType;

    private BigDecimal balance;

    private AccountStatus accountStatus;

    private LocalDateTime createdAt;

    private Long userId;
} 