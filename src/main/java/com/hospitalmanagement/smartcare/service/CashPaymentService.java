package com.hospitalmanagement.smartcare.service;

import org.springframework.stereotype.Service;

@Service("CASH")
public class CashPaymentService implements PaymentService {

    @Override
    public String processPayment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        }
        return "Processed LKR %.2f via CASH successfully.".formatted(amount);
    }
}