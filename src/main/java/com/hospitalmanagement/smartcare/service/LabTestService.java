package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.LabTest;
import com.hospitalmanagement.smartcare.exception.LabTestNotFoundException;
import com.hospitalmanagement.smartcare.repository.LabTestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LabTestService {

    private final LabTestRepository labTestRepository;

    // Constructor Injection (Modern Spring & Java 25 Best Practice)
    public LabTestService(LabTestRepository labTestRepository) {
        this.labTestRepository = labTestRepository;
    }

    public LabTest addLabTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    public LabTest updateResult(Long id, String result) {
        return labTestRepository.findById(id)
                .map(labTest -> {
                    labTest.setResult(result);
                    return labTestRepository.save(labTest);
                })
                .orElseThrow(() -> new LabTestNotFoundException(
                        "Lab Test not found with ID: " + id
                ));
    }
}