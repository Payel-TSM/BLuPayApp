package com.loan.service.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.loan.service.entity.LoanPayment;
import com.loan.service.service.LoanPaymentService;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class LoanPaymentController {

    private final LoanPaymentService paymentService;

    public LoanPaymentController(LoanPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<LoanPayment> createPayment(@RequestBody LoanPayment payment) {
        return ResponseEntity.ok(paymentService.createPayment(payment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanPayment> getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<LoanPayment>> getPaymentsByLoanId(@PathVariable Long loanId) {
        return ResponseEntity.ok(paymentService.getPaymentsByLoanId(loanId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanPayment> updatePayment(@PathVariable Long id, @RequestBody LoanPayment paymentDetails) {
        return ResponseEntity.ok(paymentService.updatePayment(id, paymentDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}
