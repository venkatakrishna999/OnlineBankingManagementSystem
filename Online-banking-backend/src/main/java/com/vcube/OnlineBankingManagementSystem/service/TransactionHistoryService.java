package com.vcube.OnlineBankingManagementSystem.service;

import java.util.List;

import com.vcube.OnlineBankingManagementSystem.dto.TransactionHistoryResponseDTO;

public interface TransactionHistoryService {

    List<TransactionHistoryResponseDTO> getMyTransactions(String email);

    List<TransactionHistoryResponseDTO> getAccountTransactions(
            String accountNumber, String email);

}