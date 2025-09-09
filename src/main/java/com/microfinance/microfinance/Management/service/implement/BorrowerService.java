package com.microfinance.microfinance.Management.service.implement;

import com.microfinance.microfinance.Management.entity.Borrower;
import com.microfinance.microfinance.Management.exception.ResourceNotFoundException;
import com.microfinance.microfinance.Management.repository.BorrowerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowerService {
    private final BorrowerRepository borrowerRepository;

    public BorrowerService(BorrowerRepository borrowerRepository) {
        this.borrowerRepository = borrowerRepository;
    }

    public Borrower create(Borrower b) {
        if (b.getRegisteredAt() == null) b.setRegisteredAt(LocalDate.now());
        return borrowerRepository.save(b);
    }

    public Borrower get(Long id) {
        return borrowerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Borrower not found: " + id));
    }

    public List<Borrower> list() { return borrowerRepository.findAll(); }
}