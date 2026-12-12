package com.vcube.OnlineBankingManagementSystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.vcube.OnlineBankingManagementSystem.dto.LoanRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.LoanResponseDTO;

import com.vcube.OnlineBankingManagementSystem.service.LoanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/apply")
    public ResponseEntity<LoanResponseDTO> applyForLoan(
            @Valid @RequestBody LoanRequestDTO request,
            Authentication authentication) {

        return new ResponseEntity<>(
                loanService.applyForLoan(
                        request, authentication.getName()),
                HttpStatus.CREATED);
    }

    @GetMapping("/my-loans")
    public ResponseEntity<List<LoanResponseDTO>> getMyLoans(
            Authentication authentication) {

        return ResponseEntity.ok(
                loanService.getMyLoans(authentication.getName()));
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<LoanResponseDTO>> getAllLoans() {

        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @PutMapping("/admin/{loanId}/status")
    public ResponseEntity<LoanResponseDTO> updateLoanStatus(
            @PathVariable Long loanId,
            @RequestParam String status,
            @RequestParam(required = false) String remarks) {

        return ResponseEntity.ok(
                loanService.updateLoanStatus(
                        loanId, status, remarks));
    }
}