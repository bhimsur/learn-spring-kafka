package io.github.bhimsur.learnspringkafka.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "loan")
public class Loan {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "id", nullable = false)
	private UUID id;

	@Column(name = "principal", precision = 19, scale = 2)
	private BigDecimal principal;

	@Column(name = "annual_interest_rate", precision = 5, scale = 4)
	private BigDecimal annualInterestRate;

	@Column(name = "outstanding_balance", precision = 19, scale = 2)
	private BigDecimal outstandingBalance;

	@Column(name = "status", length = 20)
	private String status;

	public Loan() {
	}

	public Loan(UUID id, BigDecimal principal, BigDecimal annualInterestRate, BigDecimal outstandingBalance, String status) {
		this.id = id;
		this.principal = principal;
		this.annualInterestRate = annualInterestRate;
		this.outstandingBalance = outstandingBalance;
		this.status = status;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public BigDecimal getPrincipal() {
		return principal;
	}

	public void setPrincipal(BigDecimal principal) {
		this.principal = principal;
	}

	public BigDecimal getAnnualInterestRate() {
		return annualInterestRate;
	}

	public void setAnnualInterestRate(BigDecimal annualInterestRate) {
		this.annualInterestRate = annualInterestRate;
	}

	public BigDecimal getOutstandingBalance() {
		return outstandingBalance;
	}

	public void setOutstandingBalance(BigDecimal outstandingBalance) {
		this.outstandingBalance = outstandingBalance;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Loan{" +
				"id=" + id +
				", principal=" + principal +
				", annualInterestRate=" + annualInterestRate +
				", outstandingBalance=" + outstandingBalance +
				", status='" + status + '\'' +
				'}';
	}
}