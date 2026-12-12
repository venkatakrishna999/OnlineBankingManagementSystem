package com.vcube.OnlineBankingManagementSystem.service;

import java.util.List;

import com.vcube.OnlineBankingManagementSystem.dto.LoanRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.LoanResponseDTO;

public interface LoanService {

    LoanResponseDTO applyForLoan(LoanRequestDTO request, String email);

    List<LoanResponseDTO> getMyLoans(String email);

    List<LoanResponseDTO> getAllLoans();

    LoanResponseDTO updateLoanStatus(
            Long loanId, String status, String remarks);
}