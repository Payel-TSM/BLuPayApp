package com.card.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.sql.Date;

@Entity
@Table(name = "card")
public class Card {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CARD_ID")
    private Long cardId;
	
	@NotNull(message = "Card Number cannot be null")
	private Long cardNumber;

    @Column(name = "CARD_TYPE", nullable = false)
    @NotBlank(message = "Card type is required")
    @Pattern(
        regexp = "DEBIT|CREDIT|PREPAID", 
        message = "Card type must be DEBIT, CREDIT, or PREPAID"
    )
    private String cardType;

    @Column(name = "ISSUE_DATE", nullable = false)
    @NotNull(message = "Issue date is required")
    @PastOrPresent(message = "Issue date cannot be in the future")
    private Date issueDate;

    @Column(name = "EXPIRY_DATE", nullable = false)
    @NotNull(message = "Expiry date is required")
    @Future(message = "Expiry date must be in the future")
    private Date expiryDate;

    @Column(name = "CVV", nullable = false, length = 3)
    @NotNull(message = "CVV cannot be null")
    @Min(value = 100, message = "CVV must be a 3-digit number")
    @Max(value = 999, message = "CVV must be a 3-digit number")
    private Long cvv;

    @Column(name = "STATUS", nullable = false)
    @NotBlank(message = "Status is required")
    @Pattern(
        regexp = "ACTIVE|BLOCKED|EXPIRED", 
        message = "Status must be ACTIVE, BLOCKED, or EXPIRED"
    )
    private String status;

    @Column(name = "ACCOUNT_ID", nullable = false)
    @NotNull(message = "Account ID is required")
    @Positive(message = "Account ID must be a positive number")
    private Long accountId;

	public Long getCardId() {
		return cardId;
	}

	public void setCardId(Long cardId) {
		this.cardId = cardId;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Long getCvv() {
		return cvv;
	}

	public void setCvv(Long cvv) {
		this.cvv = cvv;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}
    
    
}
