package com.microfinance.microfinance.Management.repository;

import com.microfinance.microfinance.Management.entity.Borrower;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BorrowerRepository extends JpaRepository<Borrower, Long> {
}