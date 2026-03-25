package io.github.bhimsur.learnspringkafka.repository;

import io.github.bhimsur.learnspringkafka.entity.Loan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoanRepository extends JpaRepository<Loan, UUID> {
	Page<Loan> findByStatus(String status, Pageable pageable);

}