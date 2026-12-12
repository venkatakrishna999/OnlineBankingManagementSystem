package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.AdminAccountResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AdminCustomerResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AdminDashboardResponseDTO;

import com.vcube.OnlineBankingManagementSystem.entity.Account;
import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.LoanStatus;
import com.vcube.OnlineBankingManagementSystem.entity.Role;
import com.vcube.OnlineBankingManagementSystem.entity.User;

import com.vcube.OnlineBankingManagementSystem.repository.AccountRepository;
import com.vcube.OnlineBankingManagementSystem.repository.LoanRepository;
import com.vcube.OnlineBankingManagementSystem.repository.UserRepository;

import com.vcube.OnlineBankingManagementSystem.service.AdminService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;

    private final AccountRepository accountRepository;

    private final LoanRepository loanRepository;

    // View all customers

    @Override
    public List<AdminCustomerResponseDTO> getAllCustomers() {

        return userRepository.findByRoleOrderByCreatedAtDesc(Role.CUSTOMER)
                .stream()
                .map(this::convertToCustomerDTO)
                .collect(Collectors.toList());
    }

    // View customer by ID

    @Override
    public AdminCustomerResponseDTO getCustomerById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new RuntimeException("The requested user is not a customer");
        }

        return convertToCustomerDTO(user);
    }

    // Enable or disable customer

    @Override
    public AdminCustomerResponseDTO updateCustomerStatus(Long userId, boolean enabled) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new RuntimeException("Only customer accounts can be updated here");
        }

        user.setEnabled(enabled);

        User updatedUser = userRepository.save(user);

        return convertToCustomerDTO(updatedUser);
    }

    // View all bank accounts

    @Override
    @Transactional(readOnly = true)
    public List<AdminAccountResponseDTO> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(this::convertToAccountDTO)
                .collect(Collectors.toList());
    }

    // Block or unblock bank account

    @Override
    public AdminAccountResponseDTO updateAccountStatus(Long accountId, String status) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        AccountStatus newStatus;

        try {
            newStatus = AccountStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new RuntimeException("Invalid account status");
        }

        if (newStatus == AccountStatus.CLOSED) {
            throw new RuntimeException("Use a separate account-closing process to close accounts");
        }

        if (account.getAccountStatus() == AccountStatus.CLOSED) {
            throw new RuntimeException("Closed accounts cannot be reactivated");
        }

        account.setAccountStatus(newStatus);

        Account updatedAccount = accountRepository.save(account);

        return convertToAccountDTO(updatedAccount);
    }

    // Admin dashboard statistics

    @Override
    @Transactional(readOnly = true)
    public AdminDashboardResponseDTO getDashboardSummary() {

        long totalCustomers = userRepository.countByRole(Role.CUSTOMER);

        long totalAdmins = userRepository.countByRole(Role.ADMIN);

        long totalAccounts = accountRepository.count();

        long activeAccounts = accountRepository.countByAccountStatus(AccountStatus.ACTIVE);

        long blockedAccounts = accountRepository.countByAccountStatus(AccountStatus.BLOCKED);

        long pendingLoans = loanRepository.countByLoanStatus(LoanStatus.PENDING);

        long approvedLoans = loanRepository.countByLoanStatus(LoanStatus.APPROVED);

        long rejectedLoans = loanRepository.countByLoanStatus(LoanStatus.REJECTED);

        return new AdminDashboardResponseDTO(
                totalCustomers,
                totalAdmins,
                totalAccounts,
                activeAccounts,
                blockedAccounts,
                pendingLoans,
                approvedLoans,
                rejectedLoans
        );
    }

    // Convert User to DTO

    private AdminCustomerResponseDTO convertToCustomerDTO(User user) {

        AdminCustomerResponseDTO dto = new AdminCustomerResponseDTO();

        dto.setUserId(user.getUserId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setEnabled(user.isEnabled());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;
    }

    // Convert Account to DTO

    private AdminAccountResponseDTO convertToAccountDTO(Account account) {

        AdminAccountResponseDTO dto = new AdminAccountResponseDTO();

        dto.setAccountId(account.getAccountId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setAccountType(account.getAccountType());
        dto.setBalance(account.getBalance());
        dto.setAccountStatus(account.getAccountStatus());
        dto.setCreatedAt(account.getCreatedAt());

        dto.setCustomerName(account.getUser().getFullName());
        dto.setCustomerEmail(account.getUser().getEmail());

        return dto;
    }
}