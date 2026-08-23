package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.Bill;
import com.hospitalmanagement.smartcare.entity.LabTest;
import com.hospitalmanagement.smartcare.service.BillingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping("/bills")
    public ResponseEntity<List<Bill>> getAllBills() {
        return ResponseEntity.ok(billingService.getAllBills());
    }

    @PostMapping("/bills")
    public ResponseEntity<Bill> addBill(@RequestBody Bill bill) {
        return ResponseEntity.status(HttpStatus.CREATED).body(billingService.addBill(bill));
    }

    @GetMapping("/lab-tests")
    public ResponseEntity<List<LabTest>> getAllLabTests() {
        return ResponseEntity.ok(billingService.getAllLabTests());
    }

    @PostMapping("/lab-tests")
    public ResponseEntity<LabTest> addLabTest(@RequestBody LabTest labTest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(billingService.addLabTest(labTest));
    }

    @PostMapping("/bills/generate/{patientId}")
    public ResponseEntity<Bill> generateBill(
            @PathVariable("patientId") Long patientId,
            @RequestParam("consultationFee") double consultationFee,
            @RequestParam("roomCharges") double roomCharges,
            @RequestParam("medicineCharges") double medicineCharges) {

        Bill generatedBill = billingService.generateBill(
                patientId,
                consultationFee,
                roomCharges,
                medicineCharges
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(generatedBill);
    }
}