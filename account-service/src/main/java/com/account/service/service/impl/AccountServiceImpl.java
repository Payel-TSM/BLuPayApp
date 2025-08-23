package com.account.service.service.impl;

import com.account.service.entity.Account;
import com.account.service.repository.AccountRepo;
import com.account.service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepo accountRepository;

    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        Account existing = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));

        existing.setAccountType(account.getAccountType());
        existing.setBalance(account.getBalance());
        existing.setStatus(account.getStatus());
        existing.setOpenDate(account.getOpenDate());
        existing.setOpenTime(account.getOpenTime());
        existing.setCustomerId(account.getCustomerId());
        existing.setCardIds(account.getCardIds());
        existing.setTransactionIds(account.getTransactionIds());

        return accountRepository.save(existing);
    }

    @Override
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}
