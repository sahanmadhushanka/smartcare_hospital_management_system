package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.Admission;
import com.hospitalmanagement.smartcare.service.AdmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admissions")
public class AdmissionController {

    @Autowired
    private AdmissionService admissionService;

    // 1. Admit Patient
    @PostMapping
    public ResponseEntity<Admission> createAdmission(@RequestBody Admission admission) {
        return ResponseEntity.ok(admissionService.createAdmission(admission));
    }

    // 2. Get All Admissions
    @GetMapping
    public ResponseEntity<List<Admission>> getAllAdmissions() {
        return ResponseEntity.ok(admissionService.getAllAdmissions());
    }

    // 3. Get Admission By ID
    @GetMapping("/{id}")
    public ResponseEntity<Admission> getAdmissionById(@PathVariable Long id) {
        return ResponseEntity.ok(admissionService.getAdmissionById(id));
    }

    // 4. Update Admission
    @PutMapping("/{id}")
    public ResponseEntity<Admission> updateAdmission(@PathVariable Long id, @RequestBody Admission admission) {
        return ResponseEntity.ok(admissionService.updateAdmission(id, admission));
    }

    // 5. Delete Admission
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAdmission(@PathVariable Long id) {
        admissionService.deleteAdmission(id);
        return ResponseEntity.ok("Admission record deleted successfully.");
    }
}