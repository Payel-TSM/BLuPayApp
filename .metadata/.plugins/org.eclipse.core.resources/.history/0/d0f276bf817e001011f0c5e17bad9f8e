package com.card.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.sql.Date;

@Entity
@Table(name = "card")
public class Card {

    @Id
    @Column(name = "CARD_ID")
    //@NotNull(message = "Card ID cannot be null")
    //@Positive(message = "Card ID must be positive")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    @Column(name = "CARD_TYPE")
    @NotBlank(message = "Card type is required")
    private String cardType;

    @Column(name = "ISSUE_DATE")
    private Date issueDate;

    @Column(name = "EXPIRY_DATE")
    private Date expiryDate;

    @Column(name = "CVV")
    @NotNull(message = "CVV cannot be null")
    private Long cvv;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "ACCOUNT_ID") 
    @NotNull(message = "Account ID is required")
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
