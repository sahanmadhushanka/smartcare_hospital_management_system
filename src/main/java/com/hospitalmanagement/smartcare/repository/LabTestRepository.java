package com.hospitalmanagement.smartcare.repository;

import com.hospitalmanagement.smartcare.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {

    List<LabTest> findByPatientId(Long patientId);
}