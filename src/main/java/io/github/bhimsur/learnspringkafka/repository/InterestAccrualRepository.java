package io.github.bhimsur.learnspringkafka.repository;

import io.github.bhimsur.learnspringkafka.entity.InterestAccrual;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.UUID;

public interface InterestAccrualRepository extends JpaRepository<InterestAccrual, UUID> {
	boolean existsByLoanIdAndAccrualDate(UUID loanId, LocalDate accrualDate);

}