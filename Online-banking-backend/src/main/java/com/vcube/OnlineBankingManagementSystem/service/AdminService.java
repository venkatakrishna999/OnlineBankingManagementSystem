package com.vcube.OnlineBankingManagementSystem.service;

import java.util.List;

import com.vcube.OnlineBankingManagementSystem.dto.AdminAccountResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AdminCustomerResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AdminDashboardResponseDTO;

public interface AdminService {

    List<AdminCustomerResponseDTO> getAllCustomers();

    AdminCustomerResponseDTO getCustomerById(Long userId);

    AdminCustomerResponseDTO updateCustomerStatus(Long userId, boolean enabled);

    List<AdminAccountResponseDTO> getAllAccounts();

    AdminAccountResponseDTO updateAccountStatus(Long accountId, String status);

    AdminDashboardResponseDTO getDashboardSummary();
}