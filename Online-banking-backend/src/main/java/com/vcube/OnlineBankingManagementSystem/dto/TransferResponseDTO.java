package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransferResponseDTO {

    private String referenceNumber;

    private String fromAccountNumber;

    private String toAccountNumber;

    private BigDecimal transferredAmount;

    private BigDecimal senderBalance;

    private BigDecimal receiverBalance;

    private String transactionType;

    private String message;

    private LocalDateTime transactionDate;

}