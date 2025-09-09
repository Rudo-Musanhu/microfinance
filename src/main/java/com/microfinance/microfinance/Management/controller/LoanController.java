package com.microfinance.microfinance.Management.controller;

import com.microfinance.microfinance.Management.dto.LoanRequestDto;
import com.microfinance.microfinance.Management.entity.Loan;
import com.microfinance.microfinance.Management.entity.LoanStatus;
import com.microfinance.microfinance.Management.service.implement.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<Loan> create(@Valid @RequestBody LoanRequestDto dto) {
        return ResponseEntity.ok(loanService.createLoan(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> get(@PathVariable Long id) {

        return ResponseEntity.ok(loanService.getLoan(id));
    }

    @GetMapping
    public ResponseEntity<List<Loan>> list(@RequestParam(value = "status", required = false) LoanStatus status) {
        if (status == null) return ResponseEntity.ok(loanService.listAll());
        return ResponseEntity.ok(loanService.listByStatus(status));
    }
}