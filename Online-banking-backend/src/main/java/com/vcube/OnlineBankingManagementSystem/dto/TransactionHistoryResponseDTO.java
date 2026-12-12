package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionHistoryResponseDTO {

    private Long transactionId;

    private String referenceNumber;

    private String accountNumber;

    private String transactionType;

    private BigDecimal amount;

    private BigDecimal balanceAfter;

    private String description;

    private LocalDateTime transactionDate;
}