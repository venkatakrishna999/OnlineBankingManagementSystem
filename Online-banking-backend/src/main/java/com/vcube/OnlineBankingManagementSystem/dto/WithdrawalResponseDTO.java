package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class WithdrawalResponseDTO {

    private Long transactionId;

    private String referenceNumber;

    private String accountNumber;

    private BigDecimal withdrawnAmount;

    private BigDecimal previousBalance;

    private BigDecimal currentBalance;

    private String transactionType;

    private String message;

    private LocalDateTime transactionDate;
}