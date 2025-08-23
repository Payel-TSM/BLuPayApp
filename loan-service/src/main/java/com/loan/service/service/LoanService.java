package com.loan.service.service;

import java.util.List;
import java.util.Optional;

import com.loan.service.entity.Loan;

public interface LoanService {
    Loan createLoan(Loan loan);
    Optional<Loan> getLoanById(Long loanId);
    List<Loan> getAllLoans();
    Loan updateLoan(Long loanId, Loan loanDetails);
    void deleteLoan(Long loanId);
}
