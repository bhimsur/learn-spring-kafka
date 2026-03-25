package io.github.bhimsur.learnspringkafka.service;

import io.github.bhimsur.learnspringkafka.entity.Loan;
import io.github.bhimsur.learnspringkafka.repository.LoanRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class LoanService {
	private final LoanRepository loanRepository;

	public LoanService(LoanRepository loanRepository) {
		this.loanRepository = loanRepository;
	}

	public Page<Loan> findByStatus(String status, int page, int size) {
		return loanRepository.findByStatus(status, PageRequest.of(page, size));
	}

	public Optional<Loan> findById(UUID id) {
		return loanRepository.findById(id);
	}

	@Transactional
	public void save(Loan loan) {
		loanRepository.save(loan);
	}
}