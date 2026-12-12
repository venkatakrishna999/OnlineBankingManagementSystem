package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class TransferRequestDTO {

    @NotBlank(message = "Sender account number is required")
    private String fromAccountNumber;

    @NotBlank(message = "Receiver account number is required")
    private String toAccountNumber;

    @NotNull(message = "Transfer amount is required")
    @DecimalMin(value = "0.01",
            message = "Transfer amount must be greater than zero")
    @Digits(integer = 17, fraction = 2,
            message = "Maximum two decimal places are allowed")
    private BigDecimal amount;

}