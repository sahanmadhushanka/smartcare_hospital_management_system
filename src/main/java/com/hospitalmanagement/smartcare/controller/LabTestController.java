package com.hospitalmanagement.smartcare.controller;

import com.hospitalmanagement.smartcare.entity.LabTest;
import com.hospitalmanagement.smartcare.service.LabTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lab-tests")
public class LabTestController {

    private final LabTestService labTestService;

    // Constructor Injection (Modern Spring & Java 25 Best Practice)
    public LabTestController(LabTestService labTestService) {
        this.labTestService = labTestService;
    }

    @PostMapping
    public ResponseEntity<LabTest> addLabTest(@RequestBody LabTest labTest) {
        LabTest createdTest = labTestService.addLabTest(labTest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTest);
    }

    @PutMapping("/{id}/result")
    public ResponseEntity<LabTest> updateResult(@PathVariable("id") Long id, @RequestBody String result) {
        LabTest updatedTest = labTestService.updateResult(id, result);
        return ResponseEntity.ok(updatedTest);
    }
}