package com.account.service.service.impl;

import com.account.service.entity.Account;
import com.account.service.feign.CardClient;
import com.account.service.feign.CustomerClient;
import com.account.service.feign.TransactionClient;
import com.account.service.repository.AccountRepo;
import com.account.service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepo accountRepository;
    
    @Autowired
    private CustomerClient customerClient;

    @Autowired
    private TransactionClient transactionClient;
    
    @Autowired
    private CardClient cardClient;
    
    @Override
    public void validateAccountDependencies(Account account) {
        // Check if customer exists in customer-service
        ResponseEntity<Map<String, Object>> responseCustomer = customerClient.getCustomerById(account.getCustomerId());

        if (!responseCustomer.getStatusCode().is2xxSuccessful() || responseCustomer.getBody() == null) {
            throw new RuntimeException("Customer not found in customer-service!");
        }

        Map<String, Object> customerData = responseCustomer.getBody();
        System.out.println("Customer Data from customer-service: " + customerData);
        
     // Check if transaction exists in transaction-service
        ResponseEntity<Map<String, Object>> responseTransaction = transactionClient.getTransactionById(account.getTransactionIds());

        if (!responseTransaction.getStatusCode().is2xxSuccessful() || responseTransaction.getBody() == null) {
            throw new RuntimeException("Customer not found in customer-service!");
        }

        Map<String, Object> transactionData = responseTransaction.getBody();
        System.out.println("Customer Data from customer-service: " + transactionData);
        
     // Check if card exists in transaction-service
        ResponseEntity<Map<String, Object>> responseCard = cardClient.getCardById(account.getCardIds());

        if (!responseCard.getStatusCode().is2xxSuccessful() || responseCard.getBody() == null) {
            throw new RuntimeException("Customer not found in customer-service!");
        }

        Map<String, Object> cardData = responseCard.getBody();
        System.out.println("Customer Data from customer-service: " + cardData);

    }
    
    @Override
    public Account createAccount(Account account) {
        // Reuse validation method
        validateAccountDependencies(account);

        // Save after validation passes
        return accountRepository.save(account);
    }


    @Override
    public Account updateAccount(Long id, Account account) {
    	validateAccountDependencies(account);
    	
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
    
    
    
//    @Override
//    public void validateAccountDependencies(Account account) {
//        // Validate Customer
//        ResponseEntity<Map<String, Object>> responseCustomer = customerClient.getCustomerById(account.getCustomerId());
//        if (!responseCustomer.getStatusCode().is2xxSuccessful() || responseCustomer.getBody() == null) {
//            throw new RuntimeException("Customer not found in customer-service!");
//        }
//        System.out.println("Customer validated: " + responseCustomer.getBody());
//
//        // Validate Transactions
//        if (account.getTransactionIds() != null) {
//            for (Long transactionId : account.getTransactionIds()) {
//                ResponseEntity<Map<String, Object>> responseTransaction = transactionClient.getTransactionById(transactionId);
//                if (!responseTransaction.getStatusCode().is2xxSuccessful() || responseTransaction.getBody() == null) {
//                    throw new RuntimeException("Transaction not found in transaction-service with ID: " + transactionId);
//                }
//                System.out.println("Transaction validated: " + responseTransaction.getBody());
//            }
//        }
//
//        // Validate Cards
//        if (account.getCardIds() != null) {
//            for (Long cardId : account.getCardIds()) {
//                ResponseEntity<Map<String, Object>> responseCard = cardClient.getCardById(cardId);
//                if (!responseCard.getStatusCode().is2xxSuccessful() || responseCard.getBody() == null) {
//                    throw new RuntimeException("Card not found in card-service with ID: " + cardId);
//                }
//                System.out.println("Card validated: " + responseCard.getBody());
//            }
//        }
//    }

}
