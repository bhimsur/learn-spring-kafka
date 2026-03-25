package io.github.bhimsur.learnspringkafka.dto;

import java.time.LocalDate;
import java.util.UUID;

public record InterestEvent(
		UUID loanId,
		LocalDate date
) {
}