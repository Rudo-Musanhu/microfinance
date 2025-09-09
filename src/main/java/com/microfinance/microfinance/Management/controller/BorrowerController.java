package com.microfinance.microfinance.Management.controller;

import com.microfinance.microfinance.Management.entity.Borrower;
import com.microfinance.microfinance.Management.service.implement.BorrowerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {
    private final BorrowerService borrowerService;

    public BorrowerController(BorrowerService borrowerService) {
        this.borrowerService = borrowerService;
    }

    @PostMapping
    public ResponseEntity<Borrower> create(@RequestBody Borrower b) {
        return ResponseEntity.ok(borrowerService.create(b));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrower> get(@PathVariable Long id) {
        return ResponseEntity.ok(borrowerService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<Borrower>> list() {

        return ResponseEntity.ok(borrowerService.list());
    }
}