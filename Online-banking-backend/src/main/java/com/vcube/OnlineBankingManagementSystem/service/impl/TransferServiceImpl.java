package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.TransferRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.TransferResponseDTO;

import com.vcube.OnlineBankingManagementSystem.entity.Account;
import com.vcube.OnlineBankingManagementSystem.entity.AccountStatus;
import com.vcube.OnlineBankingManagementSystem.entity.Transaction;
import com.vcube.OnlineBankingManagementSystem.entity.TransactionType;

import com.vcube.OnlineBankingManagementSystem.repository.AccountRepository;
import com.vcube.OnlineBankingManagementSystem.repository.TransactionRepository;
import com.vcube.OnlineBankingManagementSystem.service.NotificationService;
import com.vcube.OnlineBankingManagementSystem.service.TransferService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

    private final AccountRepository accountRepository;

    private final TransactionRepository transactionRepository;
    private final NotificationService notificationService;
    @Override
    @Transactional
    public TransferResponseDTO transfer(
            TransferRequestDTO request, String email) {

        String fromNumber = request.getFromAccountNumber();
        String toNumber = request.getToAccountNumber();

        // Prevent transferring to the same account
        if (fromNumber.equals(toNumber)) {
            throw new IllegalArgumentException(
                    "Sender and receiver accounts cannot be the same");
        }

        // Validate amount
        BigDecimal amount = request.getAmount();

        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.scale() > 2) {

            throw new IllegalArgumentException(
                    "Invalid transfer amount");
        }

        // Lock accounts in a consistent order to reduce deadlocks
        Account firstAccount;
        Account secondAccount;

        if (fromNumber.compareTo(toNumber) < 0) {

            firstAccount = accountRepository
                    .findByAccountNumberForUpdate(fromNumber)
                    .orElseThrow(() ->
                            new RuntimeException("Sender account not found"));

            secondAccount = accountRepository
                    .findByAccountNumberForUpdate(toNumber)
                    .orElseThrow(() ->
                            new RuntimeException("Receiver account not found"));

        } else {

            firstAccount = accountRepository
                    .findByAccountNumberForUpdate(toNumber)
                    .orElseThrow(() ->
                            new RuntimeException("Receiver account not found"));

            secondAccount = accountRepository
                    .findByAccountNumberForUpdate(fromNumber)
                    .orElseThrow(() ->
                            new RuntimeException("Sender account not found"));
        }

        // Identify sender and receiver
        Account sender = firstAccount.getAccountNumber()
                .equals(fromNumber) ? firstAccount : secondAccount;

        Account receiver = firstAccount.getAccountNumber()
                .equals(toNumber) ? firstAccount : secondAccount;

        // Verify sender ownership
        if (!sender.getUser().getEmail().equals(email)) {
            throw new RuntimeException(
                    "You are not authorized to transfer from this account");
        }

        // Check account statuses
        if (sender.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Sender account is not active");
        }

        if (receiver.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Receiver account is not active");
        }

        // Check sufficient balance
        BigDecimal senderPreviousBalance = sender.getBalance();

        if (senderPreviousBalance.compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient account balance");
        }

        BigDecimal receiverPreviousBalance = receiver.getBalance();

        // Calculate balances
        BigDecimal senderNewBalance =
                senderPreviousBalance.subtract(amount);

        BigDecimal receiverNewBalance =
                receiverPreviousBalance.add(amount);

        // Update both accounts
        sender.setBalance(senderNewBalance);
        receiver.setBalance(receiverNewBalance);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        // Generate transfer reference
        String referenceNumber = "TRF"
                + UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 12)
                        .toUpperCase();

        LocalDateTime now = LocalDateTime.now();

        // Create sender transaction
        Transaction senderTransaction = new Transaction();

        senderTransaction.setReferenceNumber(
                referenceNumber + "-OUT");

        senderTransaction.setTransactionType(
                TransactionType.TRANSFER_OUT);

        senderTransaction.setAmount(amount);

        senderTransaction.setBalanceAfter(senderNewBalance);

        senderTransaction.setDescription(
                "Money transferred to " + toNumber
                        + " | Reference: " + referenceNumber);

        senderTransaction.setCreatedAt(now);

        senderTransaction.setAccount(sender);

        // Create receiver transaction
        Transaction receiverTransaction = new Transaction();

        receiverTransaction.setReferenceNumber(
                referenceNumber + "-IN");

        receiverTransaction.setTransactionType(
                TransactionType.TRANSFER_IN);

        receiverTransaction.setAmount(amount);

        receiverTransaction.setBalanceAfter(receiverNewBalance);

        receiverTransaction.setDescription(
                "Money received from " + fromNumber
                        + " | Reference: " + referenceNumber);

        receiverTransaction.setCreatedAt(now);

        receiverTransaction.setAccount(receiver);

        // Save both transaction records
        transactionRepository.save(senderTransaction);
        transactionRepository.save(receiverTransaction);

        // Prepare response
        TransferResponseDTO response = new TransferResponseDTO();

        response.setReferenceNumber(referenceNumber);

        response.setFromAccountNumber(fromNumber);

        response.setToAccountNumber(toNumber);

        response.setTransferredAmount(amount);

        response.setSenderBalance(senderNewBalance);
        
        notificationService.createNotification(
                sender.getUser().getUserId(),
                "Money Transfer Successful",
                "Rs. " + request.getAmount()
                        + " transferred successfully to account "
                        + receiver.getAccountNumber()
        );

        response.setReceiverBalance(receiverNewBalance);
        
        notificationService.createNotification(
                receiver.getUser().getUserId(),
                "Money Received",
                "You received Rs. " + request.getAmount()
                        + " from account "
                        + sender.getAccountNumber()
        );

        response.setTransactionType("TRANSFER");

        response.setMessage("Money transferred successfully");

        response.setTransactionDate(now);

        return response;
    }
}