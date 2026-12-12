package com.vcube.OnlineBankingManagementSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.vcube.OnlineBankingManagementSystem.dto.WithdrawalRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.WithdrawalResponseDTO;

import com.vcube.OnlineBankingManagementSystem.service.WithdrawalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/withdrawals")
@RequiredArgsConstructor
public class WithdrawalController {

    private final WithdrawalService withdrawalService;

    @PostMapping
    public ResponseEntity<WithdrawalResponseDTO> withdraw(
            @Valid @RequestBody WithdrawalRequestDTO request,
            Authentication authentication) {

        WithdrawalResponseDTO response =
                withdrawalService.withdraw(
                        request, authentication.getName());

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }
}