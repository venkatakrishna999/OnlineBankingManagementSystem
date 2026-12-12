package com.vcube.OnlineBankingManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.OnlineBankingManagementSystem.entity.Loan;
import com.vcube.OnlineBankingManagementSystem.entity.LoanStatus;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByUserUserIdOrderByApplicationDateDesc(Long userId);

    List<Loan> findByLoanStatusOrderByApplicationDateDesc(
            LoanStatus loanStatus);
    
    long countByLoanStatus(LoanStatus loanStatus);

}