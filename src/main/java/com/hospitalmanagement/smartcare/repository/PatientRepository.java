package com.hospitalmanagement.smartcare.repository;

import com.hospitalmanagement.smartcare.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByPhoneNumber(String phoneNumber);

    Optional<Patient> findByEmail(String email);

    List<Patient> findByBloodGroup(String bloodGroup);

    @Query(value = "SELECT p.* FROM patients p JOIN appointments a ON p.id = a.patient_id GROUP BY p.id HAVING COUNT(a.id) > 1", nativeQuery = true)
    List<Patient> findPatientsWithMultipleAppointments();
}