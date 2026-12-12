package com.vcube.OnlineBankingManagementSystem.dto;



import com.vcube.OnlineBankingManagementSystem.entity.AccountType;

import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotNull(message = "Account type is required")
    private AccountType accountType;
}