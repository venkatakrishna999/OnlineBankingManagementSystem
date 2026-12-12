package com.vcube.OnlineBankingManagementSystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.vcube.OnlineBankingManagementSystem.dto.AccountRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AccountResponseDTO;
import com.vcube.OnlineBankingManagementSystem.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<AccountResponseDTO> createAccount(
            @Valid @RequestBody AccountRequestDTO request,
            Authentication authentication) {

        AccountResponseDTO response = accountService.createAccount(
                request, authentication.getName());

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/my-accounts")
    public ResponseEntity<List<AccountResponseDTO>> getMyAccounts(
            Authentication authentication) {

        return ResponseEntity.ok(
                accountService.getMyAccounts(authentication.getName()));
    }
}