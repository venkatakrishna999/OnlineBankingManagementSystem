package com.vcube.OnlineBankingManagementSystem.service.impl;



import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.AccountRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.AccountResponseDTO;
import com.vcube.OnlineBankingManagementSystem.entity.Account;
import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.User;
import com.vcube.OnlineBankingManagementSystem.repository.AccountRepository;
import com.vcube.OnlineBankingManagementSystem.repository.UserRepository;
import com.vcube.OnlineBankingManagementSystem.service.AccountService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    private final UserRepository userRepository;

    @Override
    @Transactional
    public AccountResponseDTO createAccount(
            AccountRequestDTO request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = new Account();

        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(request.getAccountType());
        account.setBalance(BigDecimal.ZERO);
        account.setAccountStatus(AccountStatus.ACTIVE);
        account.setCreatedAt(LocalDateTime.now());
        account.setUser(user);

        Account savedAccount = accountRepository.save(account);

        return mapToDTO(savedAccount);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponseDTO> getMyAccounts(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return accountRepository.findByUserUserId(user.getUserId())
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private String generateAccountNumber() {

        String accountNumber;

        do {
            accountNumber = "1000" +
                    UUID.randomUUID().toString()
                    .replace("-", "")
                    .substring(0, 12);
        } while (accountRepository.existsByAccountNumber(accountNumber));

        return accountNumber;
    }

    private AccountResponseDTO mapToDTO(Account account) {

        AccountResponseDTO response = new AccountResponseDTO();

        response.setAccountId(account.getAccountId());
        response.setAccountNumber(account.getAccountNumber());
        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());
        response.setAccountStatus(account.getAccountStatus());
        response.setCreatedAt(account.getCreatedAt());
        response.setUserId(account.getUser().getUserId());

        return response;
    }
}
