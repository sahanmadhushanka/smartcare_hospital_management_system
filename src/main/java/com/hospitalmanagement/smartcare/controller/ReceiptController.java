package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.Bill;
import com.hospitalmanagement.smartcare.service.BillingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/receipts")
public class ReceiptController {

    private final BillingService billingService;

    public ReceiptController(BillingService billingService) {
        this.billingService = billingService;
    }

    // Get receipt by bill ID
    @GetMapping("/{billId}")
    public ResponseEntity<Bill> getReceipt(@PathVariable("billId") Long billId) {
        Bill bill = billingService.getBillById(billId);
        return ResponseEntity.ok(bill);
    }
}