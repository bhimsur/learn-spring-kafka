package io.github.bhimsur.learnspringkafka.scheduler;

import io.github.bhimsur.learnspringkafka.entity.Loan;
import io.github.bhimsur.learnspringkafka.service.LoanService;
import io.github.bhimsur.learnspringkafka.service.kafka.KafkaProducerService;
import org.springframework.data.domain.Page;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SchedulerJob {
	private final KafkaProducerService producerService;
	private final LoanService loanService;

	public SchedulerJob(KafkaProducerService producerService, LoanService loanService) {
		this.producerService = producerService;
		this.loanService = loanService;
	}

	@Scheduled(cron = "0 0 0 * * *")
	public void run() {
		int page = 0;
		Page<Loan> loans;

		do {
			loans = loanService.findByStatus("ACTIVE", page, 100);

			for (Loan loan : loans) {
				producerService.send(loan.getId(), LocalDate.now());
			}

			page++;
		} while (loans.hasNext());
	}
}