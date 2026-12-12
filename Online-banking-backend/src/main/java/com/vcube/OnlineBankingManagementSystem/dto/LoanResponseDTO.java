package com.vcube.OnlineBankingManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LoanResponseDTO {

    private Long loanId;

    private String customerName;

    private String loanType;

    private BigDecimal loanAmount;

    private Integer tenureMonths;

    private String loanStatus;

    private String remarks;

    private LocalDateTime applicationDate;

    private LocalDateTime decisionDate;
}