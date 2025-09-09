package com.microfinance.microfinance.Management.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Borrower borrower;

    private BigDecimal principal;            // principal amount
    private BigDecimal interestRate;         // annual interest rate (e.g., 0.12 = 12%)
    private Integer termMonths;              // duration in months
    private LocalDate startDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private BigDecimal outstandingBalance;  // track outstanding balance

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<Payment> payments;
}