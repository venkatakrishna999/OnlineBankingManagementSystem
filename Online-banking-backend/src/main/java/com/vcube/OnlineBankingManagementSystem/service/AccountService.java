package com.vcube.OnlineBankingManagementSystem.service;

import java.util.List;

import com.vcube.OnlineBankingManagementSystem.dto.AccountRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AccountResponseDTO;

public interface AccountService {

    AccountResponseDTO createAccount(
            AccountRequestDTO request, String email);

    List<AccountResponseDTO> getMyAccounts(String email);
}