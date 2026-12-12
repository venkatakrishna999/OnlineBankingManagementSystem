package com.vcube.OnlineBankingManagementSystem.service;

import com.vcube.OnlineBankingManagementSystem.dto.CustomerDashboardResponseDTO;

public interface CustomerDashboardService {

    CustomerDashboardResponseDTO getCustomerDashboard(String email);
}