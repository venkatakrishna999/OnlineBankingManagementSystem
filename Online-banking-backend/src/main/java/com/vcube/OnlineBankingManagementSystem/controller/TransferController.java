package com.vcube.OnlineBankingManagementSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.vcube.OnlineBankingManagementSystem.dto.TransferRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.TransferResponseDTO;

import com.vcube.OnlineBankingManagementSystem.service.TransferService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponseDTO> transfer(
            @Valid @RequestBody TransferRequestDTO request,
            Authentication authentication) {

        TransferResponseDTO response =
                transferService.transfer(
                        request, authentication.getName());

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }
}