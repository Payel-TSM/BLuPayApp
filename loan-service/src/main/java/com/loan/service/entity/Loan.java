package com.loan.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "LOAN")
public class Loan {

	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name = "LOAN_ID")
	  private Long loanId;

	  @NotBlank(message = "Loan type is required")
	  @Size(max = 50, message = "Loan type should not exceed 50 characters")
	  @Column(name = "LOAN_TYPE", nullable = false, length = 50)
	  private String loanType;

	  @Positive(message = "Loan amount must be greater than 0")
	  @Digits(integer = 15, fraction = 2, message = "Amount should be a valid monetary value")
	  @Column(name = "AMOUNT", nullable = false)
	  private BigDecimal amount;

	  @DecimalMin(value = "0.1", message = "Interest rate must be at least 0.1%")
	  @DecimalMax(value = "100.0", message = "Interest rate cannot exceed 100%")
	  @Column(name = "INTEREST_RATE", nullable = false)
	  private BigDecimal interestRate;

	  @NotNull(message = "Start date is required")
	  @Column(name = "START_DATE", nullable = false)
	  private Date startDate;

	  @NotNull(message = "End date is required")
	  @Column(name = "END_DATE", nullable = false)
	  private Date endDate;

	  @NotBlank(message = "Status is required")
	  @Pattern(regexp = "^(ACTIVE|CLOSED|DEFAULTED|PENDING)$", message = "Status must be one of: ACTIVE, CLOSED, DEFAULTED, PENDING")
	  @Column(name = "STATUS", nullable = false, length = 20)
	  private String status;

	  @NotBlank(message = "Updated By cannot be empty")
	  @Size(max = 50, message = "Updated By should not exceed 50 characters")
	  @Column(name = "UPDATED_BY", nullable = false, length = 50)
	  private String updatedBy;

	  @Column(name = "UPDATED_AT")
	  private LocalDateTime updatedAt = LocalDateTime.now();

	  @NotNull(message = "Customer ID is required")
	  @Min(value = 1, message = "Customer ID must be positive")
	  @Column(name = "CUSTOMER_ID", nullable = false)
	  private Long customerId;

	  @NotNull(message = "Branch ID is required")
	  @Min(value = 1, message = "Branch ID must be positive")
	  @Column(name = "BRANCH_ID", nullable = false)
	  private Long branchId;

	  @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true)
	  private List<LoanPayment> payments;

	public Long getLoanId() {
		return loanId;
	}

	public void setLoanId(Long loanId) {
		this.loanId = loanId;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(BigDecimal interestRate) {
		this.interestRate = interestRate;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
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

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

	public List<LoanPayment> getPayments() {
		return payments;
	}

	public void setPayments(List<LoanPayment> payments) {
		this.payments = payments;
	}
    
    
}
