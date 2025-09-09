package com.microfinance.microfinance.Management.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanRequestDto {
    @NotNull
    private Long borrowerId;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal principal;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal interestRate; // annual rate as decimal (0.12)

    @NotNull
    @Min(1)
    private Integer termMonths;

    private String startDate; // ISO date string - optional
}