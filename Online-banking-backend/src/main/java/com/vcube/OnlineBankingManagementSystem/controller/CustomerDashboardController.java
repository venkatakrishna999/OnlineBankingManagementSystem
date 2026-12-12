package com.vcube.OnlineBankingManagementSystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.OnlineBankingManagementSystem.dto.CustomerDashboardResponseDTO;
import com.vcube.OnlineBankingManagementSystem.service.CustomerDashboardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerDashboardController {

    private final CustomerDashboardService customerDashboardService;

    @GetMapping("/dashboard")
    public ResponseEntity<CustomerDashboardResponseDTO> getDashboard(
            Authentication authentication) {

        String email = authentication.getName();

        CustomerDashboardResponseDTO dashboard =
                customerDashboardService.getCustomerDashboard(email);

        return ResponseEntity.ok(dashboard);
    }
}