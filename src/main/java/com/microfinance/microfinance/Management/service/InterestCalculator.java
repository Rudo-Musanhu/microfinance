package com.microfinance.microfinance.Management.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class InterestCalculator {
    // Simple interest over months: principal * rate * months/12
    public static BigDecimal calculateTotalInterest(BigDecimal principal, BigDecimal annualRate, int months) {
        return principal.multiply(annualRate).multiply(BigDecimal.valueOf(months)).divide(BigDecimal.valueOf(12), 8, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateMonthlyRepayment(BigDecimal principal, BigDecimal annualRate, int months) {
        // Use standard annuity formula for monthly payment
        if (annualRate.compareTo(BigDecimal.ZERO) == 0) {
            return principal.divide(BigDecimal.valueOf(months), 8, RoundingMode.HALF_UP);
        }
        BigDecimal monthlyRate = annualRate.divide(BigDecimal.valueOf(12), 16, RoundingMode.HALF_UP);
        BigDecimal onePlusRPowerN = (BigDecimal.ONE.add(monthlyRate)).pow(months);
        BigDecimal numerator = principal.multiply(monthlyRate).multiply(onePlusRPowerN);
        BigDecimal denominator = onePlusRPowerN.subtract(BigDecimal.ONE);
        return numerator.divide(denominator, 8, RoundingMode.HALF_UP);
    }
}