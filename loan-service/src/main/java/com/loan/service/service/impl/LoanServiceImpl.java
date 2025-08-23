package com.loan.service.service.impl;


import org.springframework.stereotype.Service;

import com.loan.service.entity.Loan;
import com.loan.service.repository.LoanRepository;
import com.loan.service.service.LoanService;

import java.util.List;
import java.util.Optional;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;

    public LoanServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public Loan createLoan(Loan loan) {
        return loanRepository.save(loan);
    }

    @Override
    public Optional<Loan> getLoanById(Long loanId) {
        return loanRepository.findById(loanId);
    }

    @Override
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    @Override
    public Loan updateLoan(Long loanId, Loan loanDetails) {
        return loanRepository.findById(loanId).map(existing -> {
            existing.setLoanType(loanDetails.getLoanType());
            existing.setAmount(loanDetails.getAmount());
            existing.setInterestRate(loanDetails.getInterestRate());
            existing.setStartDate(loanDetails.getStartDate());
            existing.setEndDate(loanDetails.getEndDate());
            existing.setStatus(loanDetails.getStatus());
            existing.setUpdatedBy(loanDetails.getUpdatedBy());
            existing.setUpdatedAt(loanDetails.getUpdatedAt());
            existing.setCustomerId(loanDetails.getCustomerId());
            existing.setBranchId(loanDetails.getBranchId());
            return loanRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Loan not found with id " + loanId));
    }

    @Override
    public void deleteLoan(Long loanId) {
        loanRepository.deleteById(loanId);
    }
}
