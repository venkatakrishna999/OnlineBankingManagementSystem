package com.vcube.OnlineBankingManagementSystem.service;

import com.vcube.OnlineBankingManagementSystem.dto.DepositRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.DepositResponseDTO;

public interface DepositService {

    DepositResponseDTO deposit(
            DepositRequestDTO request, String email);

}