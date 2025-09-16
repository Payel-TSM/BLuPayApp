package com.account.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.sql.Date;
import java.sql.Timestamp;

@Entity
@Table(name = "account")
public class Account {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACCOUNT_ID")
    private Long accountId;

    @NotBlank(message = "Account type cannot be blank")
    @Column(name = "ACCOUNT_TYPE", nullable = false)
    private String accountType;

    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance must be zero or positive")
    @Column(name = "BALANCE", nullable = false)
    private Double balance;

    @NotBlank(message = "Status cannot be blank")
    @Pattern(regexp = "ACTIVE|INACTIVE|CLOSED", message = "Status must be ACTIVE, INACTIVE or CLOSED")
    @Column(name = "STATUS", nullable = false)
    private String status;

    @NotNull(message = "Open date is required")
    @PastOrPresent(message = "Open date cannot be in the future")
    @Column(name = "OPEN_DATE", nullable = false)
    private Date openDate;

    @NotNull(message = "Open time is required")
    @Column(name = "OPEN_TIME", nullable = false)
    private Timestamp openTime;

    @NotNull(message = "Customer ID is required")
    @Positive(message = "Customer ID must be positive")
    @Column(name = "CUSTOMER_ID", nullable = false)
    private Long customerId;

    @Column(name = "CARD_IDS")
    private String cardIds;

    @Column(name = "TRANSACTION_IDS")
    private String transactionIds;


    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getOpenDate() {
        return openDate;
    }

    public void setOpenDate(Date openDate) {
        this.openDate = openDate;
    }

    public Timestamp getOpenTime() {
        return openTime;
    }

    public void setOpenTime(Timestamp openTime) {
        this.openTime = openTime;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCardIds() {
        return cardIds;
    }

    public void setCardIds(String cardIds) {
        this.cardIds = cardIds;
    }

    public String getTransactionIds() {
        return transactionIds;
    }

    public void setTransactionIds(String transactionIds) {
        this.transactionIds = transactionIds;
    }
}
