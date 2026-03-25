package io.github.bhimsur.learnspringkafka.service.kafka;

import io.github.bhimsur.learnspringkafka.dto.InterestEvent;
import io.github.bhimsur.learnspringkafka.entity.InterestAccrual;
import io.github.bhimsur.learnspringkafka.entity.Loan;
import io.github.bhimsur.learnspringkafka.exception.KafkaApplicationException;
import io.github.bhimsur.learnspringkafka.service.InterestAccrualService;
import io.github.bhimsur.learnspringkafka.service.LoanService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;

@Service
public class KafkaConsumerService {
	private final InterestAccrualService interestAccrualService;

	public KafkaConsumerService(InterestAccrualService interestAccrualService) {
		this.interestAccrualService = interestAccrualService;
	}

	@Transactional
	@KafkaListener(topics = "loan-interest-calculation", groupId = "interest-group")
	public void consume(InterestEvent event) {
		interestAccrualService.loanInterestCalculation(event);
	}
}