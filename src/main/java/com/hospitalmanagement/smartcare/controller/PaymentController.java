package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.dto.PaymentRequest;
import com.hospitalmanagement.smartcare.service.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bills")
public class PaymentController {

    private final PaymentService cashPaymentService;
    private final PaymentService cardPaymentService;
    private final PaymentService onlinePaymentService;

    public PaymentController(
            @Qualifier("CASH") PaymentService cashPaymentService,
            @Qualifier("CARD") PaymentService cardPaymentService,
            @Qualifier("ONLINE") PaymentService onlinePaymentService) {

        this.cashPaymentService = cashPaymentService;
        this.cardPaymentService = cardPaymentService;
        this.onlinePaymentService = onlinePaymentService;
    }

    @PostMapping("/pay")
    public ResponseEntity<String> processPayment(@RequestBody PaymentRequest request) {
        if (request == null || request.paymentMethod() == null) {
            return ResponseEntity.badRequest().body("Payment method is required.");
        }

        // Java Record accessor usage: paymentMethod() instead of getPaymentMethod()
        String method = request.paymentMethod().toUpperCase();

        return switch (method) {
            case "CASH" -> ResponseEntity.ok(cashPaymentService.processPayment(request.amount()));
            case "CARD" -> ResponseEntity.ok(cardPaymentService.processPayment(request.amount()));
            case "ONLINE" -> ResponseEntity.ok(onlinePaymentService.processPayment(request.amount()));
            default -> ResponseEntity.badRequest().body("Invalid payment method. Use CASH, CARD or ONLINE.");
        };
    }
}