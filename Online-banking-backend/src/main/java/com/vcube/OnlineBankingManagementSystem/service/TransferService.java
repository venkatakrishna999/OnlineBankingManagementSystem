package com.vcube.OnlineBankingManagementSystem.service;

import com.vcube.OnlineBankingManagementSystem.dto.TransferRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.TransferResponseDTO;

public interface TransferService {

    TransferResponseDTO transfer(
            TransferRequestDTO request, String email);

}