package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Treatment;
import com.hospitalmanagement.smartcare.repository.TreatmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class TreatmentService {

    private final TreatmentRepository treatmentRepository;

    public TreatmentService(TreatmentRepository treatmentRepository) {
        this.treatmentRepository = treatmentRepository;
    }

    // 1. Record Diagnosis & Treatment
    public Treatment addTreatment(Treatment treatment) {
        if (treatment.getTreatmentDate() == null) {
            treatment.setTreatmentDate(LocalDateTime.now());
        }
        return treatmentRepository.save(treatment);
    }

    // 2. View Patient Medical History
    @Transactional(readOnly = true)
    public List<Treatment> getPatientMedicalHistory(Long patientId) {
        return treatmentRepository.findByPatientId(patientId);
    }
}