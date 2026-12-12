package com.vcube.OnlineBankingManagementSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.vcube.OnlineBankingManagementSystem.dto.DepositRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.DepositResponseDTO;

import com.vcube.OnlineBankingManagementSystem.service.DepositService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/deposits")
@RequiredArgsConstructor
public class DepositController {

    private final DepositService depositService;

    @PostMapping
    public ResponseEntity<DepositResponseDTO> deposit(
            @Valid @RequestBody DepositRequestDTO request,
            Authentication authentication) {

        DepositResponseDTO response =
                depositService.deposit(
                        request, authentication.getName());

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }
}