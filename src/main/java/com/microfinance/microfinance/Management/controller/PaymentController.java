package com.microfinance.microfinance.Management.controller;

import com.microfinance.microfinance.Management.dto.PaymentRequestDto;
import com.microfinance.microfinance.Management.entity.Payment;
import com.microfinance.microfinance.Management.service.implement.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<Payment> pay(@Valid @RequestBody PaymentRequestDto dto) {
        return ResponseEntity.ok(paymentService.recordPayment(dto));
    }

    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<Payment>> listForLoan(@PathVariable Long loanId) {
        return ResponseEntity.ok(paymentService.getPaymentsForLoan(loanId));
    }
}