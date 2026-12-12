package com.vcube.OnlineBankingManagementSystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vcube.OnlineBankingManagementSystem.dto.AdminAccountResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AdminCustomerResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AdminDashboardResponseDTO;

import com.vcube.OnlineBankingManagementSystem.service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // Get all customers

    @GetMapping("/customers")
    public ResponseEntity<List<AdminCustomerResponseDTO>> getAllCustomers() {

        return ResponseEntity.ok(adminService.getAllCustomers());
    }

    // Get customer by ID

    @GetMapping("/customers/{userId}")
    public ResponseEntity<AdminCustomerResponseDTO> getCustomerById(
            @PathVariable Long userId) {

        return ResponseEntity.ok(adminService.getCustomerById(userId));
    }

    // Enable or disable customer

    @PutMapping("/customers/{userId}/status")
    public ResponseEntity<AdminCustomerResponseDTO> updateCustomerStatus(
            @PathVariable Long userId,
            @RequestParam boolean enabled) {

        return ResponseEntity.ok(
                adminService.updateCustomerStatus(userId, enabled)
        );
    }

    // Get all bank accounts

    @GetMapping("/accounts")
    public ResponseEntity<List<AdminAccountResponseDTO>> getAllAccounts() {

        return ResponseEntity.ok(adminService.getAllAccounts());
    }

    // Block or unblock account

    @PutMapping("/accounts/{accountId}/status")
    public ResponseEntity<AdminAccountResponseDTO> updateAccountStatus(
            @PathVariable Long accountId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                adminService.updateAccountStatus(accountId, status)
        );
    }

    // Admin dashboard

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponseDTO> getDashboardSummary() {

        return ResponseEntity.ok(adminService.getDashboardSummary());
    }
}