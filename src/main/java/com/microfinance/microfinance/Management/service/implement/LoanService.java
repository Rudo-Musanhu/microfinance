package com.microfinance.microfinance.Management.service.implement;


import com.microfinance.microfinance.Management.dto.LoanRequestDto;
import com.microfinance.microfinance.Management.entity.Borrower;
import com.microfinance.microfinance.Management.entity.Loan;
import com.microfinance.microfinance.Management.entity.LoanStatus;
import com.microfinance.microfinance.Management.exception.ResourceNotFoundException;
import com.microfinance.microfinance.Management.repository.BorrowerRepository;
import com.microfinance.microfinance.Management.repository.LoanRepository;
import com.microfinance.microfinance.Management.service.InterestCalculator;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final BorrowerRepository borrowerRepository;

    public LoanService(LoanRepository loanRepository, BorrowerRepository borrowerRepository) {
        this.loanRepository = loanRepository;
        this.borrowerRepository = borrowerRepository;
    }

    @Transactional
    public Loan createLoan(LoanRequestDto dto) {
        Borrower borrower = borrowerRepository.findById(dto.getBorrowerId())
                .orElseThrow(() -> new ResourceNotFoundException("Borrower not found: " + dto.getBorrowerId()));

        BigDecimal principal = dto.getPrincipal();
        BigDecimal annualRate = dto.getInterestRate();
        int months = dto.getTermMonths();

        BigDecimal totalInterest = InterestCalculator.calculateTotalInterest(principal, annualRate, months);
        BigDecimal outstanding = principal.add(totalInterest);

        Loan loan = Loan.builder()
                .borrower(borrower)
                .principal(principal)
                .interestRate(annualRate)
                .termMonths(months)
                .startDate(dto.getStartDate() == null ? LocalDate.now() : LocalDate.parse(dto.getStartDate()))
                .status(LoanStatus.ACTIVE)
                .outstandingBalance(outstanding)
                .build();

        return loanRepository.save(loan);
    }

    public Loan getLoan(Long id) {
        return loanRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Loan not found: " + id));
    }

    public List<Loan> listAll() { return loanRepository.findAll(); }

    public List<Loan> listByStatus(LoanStatus status) { return loanRepository.findByStatus(status); }
}
