package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.LoanRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.LoanResponseDTO;
import com.vcube.OnlineBankingManagementSystem.entity.Loan;
import com.vcube.OnlineBankingManagementSystem.entity.LoanStatus;
import com.vcube.OnlineBankingManagementSystem.entity.User;
import com.vcube.OnlineBankingManagementSystem.repository.LoanRepository;
import com.vcube.OnlineBankingManagementSystem.repository.UserRepository;
import com.vcube.OnlineBankingManagementSystem.service.LoanService;
import com.vcube.OnlineBankingManagementSystem.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    // 1. Apply for Loan
    @Override
    @Transactional
    public LoanResponseDTO applyForLoan(
            LoanRequestDTO request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Loan loan = new Loan();

        loan.setLoanType(request.getLoanType());
        loan.setLoanAmount(request.getLoanAmount());
        loan.setTenureMonths(request.getTenureMonths());
        loan.setLoanStatus(LoanStatus.PENDING);
        loan.setApplicationDate(LocalDateTime.now());
        loan.setUser(user);

        // Save loan
        Loan savedLoan = loanRepository.save(loan);

        // Create notification
        notificationService.createNotification(
                user.getUserId(),
                "Loan Application Submitted",
                "Your " + request.getLoanType()
                        + " loan application has been submitted successfully. "
                        + "Your application is pending approval."
        );

        return mapToDTO(savedLoan);
    }

    // 2. Get My Loans
    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> getMyLoans(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return loanRepository
                .findByUserUserIdOrderByApplicationDateDesc(
                        user.getUserId())
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // 3. Get All Loans (Admin)
    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> getAllLoans() {

        return loanRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // 4. Update Loan Status (Admin Approval/Rejection)
    @Override
    @Transactional
    public LoanResponseDTO updateLoanStatus(
            Long loanId, String status, String remarks) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException("Loan not found"));

        LoanStatus newStatus;

        try {
            newStatus = LoanStatus.valueOf(
                    status.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "Invalid loan status");
        }

        if (loan.getLoanStatus() != LoanStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending loans can be reviewed");
        }

        loan.setLoanStatus(newStatus);
        loan.setRemarks(remarks);
        loan.setDecisionDate(LocalDateTime.now());

        // Save updated loan
        Loan updatedLoan = loanRepository.save(loan);

        // Notify customer about approval or rejection
        notificationService.createNotification(
                updatedLoan.getUser().getUserId(),
                "Loan Application Update",
                "Your loan application " + updatedLoan.getLoanId()
                        + " has been " + updatedLoan.getLoanStatus().name()
        );

        return mapToDTO(updatedLoan);
    }

    // 5. Convert Entity to DTO
    private LoanResponseDTO mapToDTO(Loan loan) {

        LoanResponseDTO response = new LoanResponseDTO();

        response.setLoanId(loan.getLoanId());
        response.setCustomerName(loan.getUser().getFullName());
        response.setLoanType(loan.getLoanType().name());
        response.setLoanAmount(loan.getLoanAmount());
        response.setTenureMonths(loan.getTenureMonths());
        response.setLoanStatus(loan.getLoanStatus().name());
        response.setRemarks(loan.getRemarks());
        response.setApplicationDate(loan.getApplicationDate());
        response.setDecisionDate(loan.getDecisionDate());

        return response;
    }
}