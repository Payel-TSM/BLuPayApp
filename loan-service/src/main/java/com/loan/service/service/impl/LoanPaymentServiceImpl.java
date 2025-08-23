package com.loan.service.service.impl;


import org.springframework.stereotype.Service;

import com.loan.service.entity.LoanPayment;
import com.loan.service.repository.LoanPaymentRepository;
import com.loan.service.service.LoanPaymentService;

import java.util.List;
import java.util.Optional;

@Service
public class LoanPaymentServiceImpl implements LoanPaymentService {

    private final LoanPaymentRepository paymentRepository;

    public LoanPaymentServiceImpl(LoanPaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public LoanPayment createPayment(LoanPayment payment) {
        return paymentRepository.save(payment);
    }

    @Override
    public Optional<LoanPayment> getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId);
    }

    @Override
    public List<LoanPayment> getPaymentsByLoanId(Long loanId) {
        return paymentRepository.findByLoan_LoanId(loanId);
    }

    @Override
    public LoanPayment updatePayment(Long paymentId, LoanPayment paymentDetails) {
        return paymentRepository.findById(paymentId).map(existing -> {
            existing.setPaymentDate(paymentDetails.getPaymentDate());
            existing.setAmount(paymentDetails.getAmount());
            existing.setModeOfPayment(paymentDetails.getModeOfPayment());
            existing.setUpdatedBy(paymentDetails.getUpdatedBy());
            existing.setUpdatedAt(paymentDetails.getUpdatedAt());
            return paymentRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Payment not found with id " + paymentId));
    }

    @Override
    public void deletePayment(Long paymentId) {
        paymentRepository.deleteById(paymentId);
    }
}
