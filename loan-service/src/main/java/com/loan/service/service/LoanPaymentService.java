package com.loan.service.service;

import java.util.List;
import java.util.Optional;

import com.loan.service.entity.LoanPayment;

public interface LoanPaymentService {
    LoanPayment createPayment(LoanPayment payment);
    Optional<LoanPayment> getPaymentById(Long paymentId);
    List<LoanPayment> getPaymentsByLoanId(Long loanId);
    LoanPayment updatePayment(Long paymentId, LoanPayment paymentDetails);
    void deletePayment(Long paymentId);
}
