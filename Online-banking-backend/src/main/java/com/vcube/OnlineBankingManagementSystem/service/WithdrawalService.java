package com.vcube.OnlineBankingManagementSystem.service;

import com.vcube.OnlineBankingManagementSystem.dto.WithdrawalRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.WithdrawalResponseDTO;

public interface WithdrawalService {

    WithdrawalResponseDTO withdraw(
            WithdrawalRequestDTO request, String email);
}