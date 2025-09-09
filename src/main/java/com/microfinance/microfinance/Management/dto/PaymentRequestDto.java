package com.microfinance.microfinance.Management.dto;

import jakarta.validation.constraints.DecimalMin;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequestDto {
    @NotNull
    private Long loanId;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    private String method;
    private String note;
}