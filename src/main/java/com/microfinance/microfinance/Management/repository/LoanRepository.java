package com.microfinance.microfinance.Management.repository;

import com.microfinance.microfinance.Management.entity.Loan;
import com.microfinance.microfinance.Management.entity.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByStatus(LoanStatus status);
}