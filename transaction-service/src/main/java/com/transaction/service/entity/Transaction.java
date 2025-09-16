package com.transaction.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "TRANSACTIONS")
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	@Column(name = "TRANSACTION_ID")
	private Long transactionId;

	@Column(name = "ACCOUNT_ID", nullable = false)
	@NotNull(message = "Account ID is required")
	@Positive(message = "Account ID must be a positive number")
	private Long accountId;

	@Column(name = "DATE_AND_TIME", nullable = false)
	@NotNull(message = "Date and time is required")
	@PastOrPresent(message = "Transaction date cannot be in the future")
	private Timestamp dateAndTime;

	@Column(name = "AMOUNT", nullable = false)
	@NotNull(message = "Amount is required")
	@DecimalMin(value = "0.01", message = "Amount must be greater than 0")
	private Double amount;

	@Column(name = "TRANSACTION_TYPE", nullable = false)
	@NotBlank(message = "Transaction type is required")
	@Pattern(regexp = "^(DEPOSIT|WITHDRAWAL|TRANSFER|PAYMENT)$", 
	         message = "Transaction type must be one of: DEPOSIT, WITHDRAWAL, TRANSFER, PAYMENT")
	private String transactionType;

	@Column(name = "STATUS", nullable = false)
	@NotBlank(message = "Status is required")
	@Pattern(regexp = "^(SUCCESS|FAILED|PENDING)$", 
	         message = "Status must be one of: SUCCESS, FAILED, PENDING")
	private String status;

	@Column(name = "UPDATED_BY")
	@Size(max = 50, message = "Updated by must be less than 50 characters")
	private String updatedBy;

	@Column(name = "UPDATED_AT")
	@PastOrPresent(message = "Updated date cannot be in the future")
	private LocalDateTime updatedAt;


	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}

	public Timestamp getDateAndTime() {
		return dateAndTime;
	}

	public void setDateAndTime(Timestamp dateAndTime) {
		this.dateAndTime = dateAndTime;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
    
    
}
