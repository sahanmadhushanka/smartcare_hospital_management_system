package com.hospitalmanagement.smartcare.dto;

public record PaymentRequest(
        double amount,
        String paymentMethod
) {}