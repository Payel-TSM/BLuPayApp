package com.transaction.service.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.transaction.service.entity.Transaction;
import com.transaction.service.repository.TransactionRepository;
import com.transaction.service.service.TransactionService;


@Service
public class TransactionServiceImpl implements TransactionService {

	@Autowired
    private TransactionRepository transactionRepository;

    @Override
    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction updateTransaction(Long transactionId, Transaction transaction) {
        Optional<Transaction> existing = transactionRepository.findById(transactionId);
        if (existing.isPresent()) {
            Transaction updated = existing.get();
            updated.setAmount(transaction.getAmount());
            updated.setTransactionType(transaction.getTransactionType());
            updated.setDateAndTime(transaction.getDateAndTime());
            updated.setUpdatedBy(transaction.getUpdatedBy());
            updated.setUpdatedAt(transaction.getUpdatedAt());
            updated.setAccountId(transaction.getAccountId());
            return transactionRepository.save(updated);
        } else {
            throw new RuntimeException("Transaction not found with ID " + transactionId);
        }
    }

    @Override
    public void deleteTransaction(Long transactionId) {
        if (transactionRepository.existsById(transactionId)) {
            transactionRepository.deleteById(transactionId);
        } else {
            throw new RuntimeException("Transaction not found with ID " + transactionId);
        }
    }

    @Override
    public Optional<Transaction> getTransactionById(Long transactionId) {
        return transactionRepository.findById(transactionId);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
