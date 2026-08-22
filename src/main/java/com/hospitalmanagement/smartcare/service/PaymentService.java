package com.hospitalmanagement.smartcare.service;

@FunctionalInterface
public interface PaymentService {

    String processPayment(double amount);
}