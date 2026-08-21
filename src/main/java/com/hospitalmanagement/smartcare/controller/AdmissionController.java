package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.Admission;
import com.hospitalmanagement.smartcare.service.AdmissionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admissions")
public class AdmissionController {

    private final AdmissionService admissionService;

    public AdmissionController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

    @PostMapping("/admit")
    public ResponseEntity<Admission> admitPatient(@RequestBody Admission admission) {
        Admission newAdmission = admissionService.admitPatient(admission);
        return new ResponseEntity<>(newAdmission, HttpStatus.CREATED);
    }

    @PutMapping("/discharge/{id}")
    public ResponseEntity<Admission> dischargePatient(@PathVariable Long id) {
        Admission dischargedAdmission = admissionService.dischargePatient(id);
        return ResponseEntity.ok(dischargedAdmission);
    }

    @GetMapping("/icu")
    public ResponseEntity<List<Admission>> getActiveIcuAdmissions() {
        return ResponseEntity.ok(admissionService.getActiveIcuAdmissions());
    }
}