package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.Treatment;
import com.hospitalmanagement.smartcare.service.TreatmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/treatments")
public class TreatmentController {

    private final TreatmentService treatmentService;

    // Constructor Injection (Modern Spring & Java 25 Best Practice)
    public TreatmentController(TreatmentService treatmentService) {
        this.treatmentService = treatmentService;
    }

    // 1. Record Diagnosis and Treatment End-Point
    @PostMapping("/add")
    public ResponseEntity<Treatment> addTreatment(@RequestBody Treatment treatment) {
        Treatment createdTreatment = treatmentService.addTreatment(treatment);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTreatment);
    }

    // 2. View Patient Medical History End-Point
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Treatment>> getPatientMedicalHistory(@PathVariable("patientId") Long patientId) {
        List<Treatment> history = treatmentService.getPatientMedicalHistory(patientId);
        return ResponseEntity.ok(history);
    }
}