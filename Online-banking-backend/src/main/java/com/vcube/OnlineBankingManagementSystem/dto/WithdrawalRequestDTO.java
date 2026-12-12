package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class WithdrawalRequestDTO {

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @NotNull(message = "Withdrawal amount is required")
    @DecimalMin(value = "0.01",
            message = "Withdrawal amount must be greater than zero")
    @Digits(integer = 17, fraction = 2,
            message = "Maximum two decimal places are allowed")
    private BigDecimal amount;
}