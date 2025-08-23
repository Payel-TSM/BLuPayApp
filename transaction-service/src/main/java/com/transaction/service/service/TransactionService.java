package com.transaction.service.service;

import java.util.List;
import java.util.Optional;

import com.transaction.service.entity.Transaction;


public interface TransactionService {

    Transaction createTransaction(Transaction transaction);

    Transaction updateTransaction(Long transactionId, Transaction transaction);

    void deleteTransaction(Long transactionId);

    Optional<Transaction> getTransactionById(Long transactionId);

    List<Transaction> getAllTransactions();
}
