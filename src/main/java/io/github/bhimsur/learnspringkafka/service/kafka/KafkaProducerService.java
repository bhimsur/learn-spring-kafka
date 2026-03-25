package io.github.bhimsur.learnspringkafka.service.kafka;

import io.github.bhimsur.learnspringkafka.dto.InterestEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class KafkaProducerService {
	private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);
	private final KafkaTemplate<String, InterestEvent> kafkaTemplate;

	public KafkaProducerService(KafkaTemplate<String, InterestEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void send(UUID loanId, LocalDate date) {
		log.info("start publish kafka, loanId: {}, date: {}", loanId, date);
		kafkaTemplate.send("loan-interest-calculation", loanId.toString(), new InterestEvent(loanId, date));
	}
}