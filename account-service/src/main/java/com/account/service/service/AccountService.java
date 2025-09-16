package com.account.service.service;

import com.account.service.entity.Account;
import java.util.List;

public interface AccountService {
    Account createAccount(Account account);
    Account updateAccount(Long id, Account account);
    void deleteAccount(Long id);
    Account getAccountById(Long id);
    List<Account> getAllAccounts();
    
    public void validateAccountDependencies(Account account);
}
