package io.github.bhimsur.learnspringkafka.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "interest_accrual", uniqueConstraints = {
		@UniqueConstraint(name = "uk_loan_date", columnNames = {"loan_id", "accrual_date"})
})
public class InterestAccrual {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "id", nullable = false)
	private UUID id;

	@Column(name = "loan_id")
	private UUID loanId;

	@Column(name = "accrual_date")
	private LocalDate accrualDate;

	@Column(name = "interest_amount", precision = 19, scale = 2)
	private BigDecimal interestAmount;

	public InterestAccrual() {
	}

	public InterestAccrual(UUID id, UUID loanId, LocalDate accrualDate, BigDecimal interestAmount) {
		this.id = id;
		this.loanId = loanId;
		this.accrualDate = accrualDate;
		this.interestAmount = interestAmount;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getLoanId() {
		return loanId;
	}

	public void setLoanId(UUID loanId) {
		this.loanId = loanId;
	}

	public LocalDate getAccrualDate() {
		return accrualDate;
	}

	public void setAccrualDate(LocalDate accrualDate) {
		this.accrualDate = accrualDate;
	}

	public BigDecimal getInterestAmount() {
		return interestAmount;
	}

	public void setInterestAmount(BigDecimal interestAmount) {
		this.interestAmount = interestAmount;
	}

	@Override
	public String toString() {
		return "InterestAccrual{" +
				"id=" + id +
				", loanId=" + loanId +
				", accrualDate=" + accrualDate +
				", interestAmount=" + interestAmount +
				'}';
	}
}