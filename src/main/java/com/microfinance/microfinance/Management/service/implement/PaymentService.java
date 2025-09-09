package com.microfinance.microfinance.Management.service.implement;

import com.microfinance.microfinance.Management.dto.PaymentRequestDto;
import com.microfinance.microfinance.Management.entity.Loan;
import com.microfinance.microfinance.Management.entity.LoanStatus;
import com.microfinance.microfinance.Management.entity.Payment;
import com.microfinance.microfinance.Management.exception.ResourceNotFoundException;
import com.microfinance.microfinance.Management.repository.LoanRepository;
import com.microfinance.microfinance.Management.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final LoanRepository loanRepository;

    public PaymentService(PaymentRepository paymentRepository, LoanRepository loanRepository) {
        this.paymentRepository = paymentRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional
    public Payment recordPayment(PaymentRequestDto dto) {
        Loan loan = loanRepository.findById(dto.getLoanId())
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found: " + dto.getLoanId()));

        BigDecimal amount = dto.getAmount();
        Payment payment = Payment.builder()
                .loan(loan)
                .amount(amount)
                .paymentDate(LocalDateTime.now())
                .method(dto.getMethod())
                .note(dto.getNote())
                .build();

        // reduce outstanding
        BigDecimal newOutstanding = loan.getOutstandingBalance().subtract(amount);
        loan.setOutstandingBalance(newOutstanding);
        if (newOutstanding.compareTo(BigDecimal.ZERO) <= 0) {
            loan.setStatus(LoanStatus.PAID_OFF);
            loan.setOutstandingBalance(BigDecimal.ZERO);
        }

        loanRepository.save(loan);
        return paymentRepository.save(payment);
    }

    public
    List<Payment> getPaymentsForLoan(Long loanId) {
        return paymentRepository.findByLoanIdOrderByPaymentDateDesc(loanId);
    }
}