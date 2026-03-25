package io.github.bhimsur.learnspringkafka.service;

import io.github.bhimsur.learnspringkafka.dto.InterestEvent;
import io.github.bhimsur.learnspringkafka.entity.InterestAccrual;
import io.github.bhimsur.learnspringkafka.entity.Loan;
import io.github.bhimsur.learnspringkafka.exception.KafkaApplicationException;
import io.github.bhimsur.learnspringkafka.repository.InterestAccrualRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;

@Service
@Transactional(readOnly = true)
public class InterestAccrualService {
	private final InterestAccrualRepository interestAccrualRepository;
	private final LoanService loanService;

	public InterestAccrualService(InterestAccrualRepository interestAccrualRepository, LoanService loanService) {
		this.interestAccrualRepository = interestAccrualRepository;
		this.loanService = loanService;
	}

	@Transactional
	public void loanInterestCalculation(InterestEvent event) {
		Loan loan = loanService.findById(event.loanId())
				.orElseThrow(() -> new KafkaApplicationException("Invalid Loan Id"));

		if (interestAccrualRepository.existsByLoanIdAndAccrualDate(event.loanId(), event.date())) return;

		int day = event.date().isLeapYear() ? 366 : 365;

		BigDecimal interest = loan.getPrincipal()
				.multiply(loan.getAnnualInterestRate())
				.divide(BigDecimal.valueOf(day), RoundingMode.HALF_UP);

		InterestAccrual interestAccrual = new InterestAccrual();
		interestAccrual.setLoanId(loan.getId());
		interestAccrual.setAccrualDate(event.date());
		interestAccrual.setInterestAmount(interest);

		InterestAccrual save = interestAccrualRepository.save(interestAccrual);
		loan.setOutstandingBalance(loan.getOutstandingBalance().add(interest));

		loanService.save(loan);
	}
}