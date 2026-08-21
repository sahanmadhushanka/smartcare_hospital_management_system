package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Patient;
import com.hospitalmanagement.smartcare.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    // Constructor Injection (Best Practice)
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    @Transactional
    public Patient updatePatient(Long id, Patient patientDetails) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

        // Person fields (Inherited)
        existingPatient.setFirstName(patientDetails.getFirstName());
        existingPatient.setLastName(patientDetails.getLastName());
        existingPatient.setGender(patientDetails.getGender());
        existingPatient.setAddress(patientDetails.getAddress());
        existingPatient.setEmail(patientDetails.getEmail());
        existingPatient.setPhoneNumber(patientDetails.getPhoneNumber());
        existingPatient.setDateOfBirth(patientDetails.getDateOfBirth());

        // Patient fields
        existingPatient.setBloodGroup(patientDetails.getBloodGroup());
        existingPatient.setEmergencyContact(patientDetails.getEmergencyContact());

        return patientRepository.save(existingPatient);
    }

    @Transactional
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient not found with ID: " + id);
        }
        patientRepository.deleteById(id);
    }

    public List<Patient> getPatientsWithMultipleAppointments() {
        return patientRepository.findPatientsWithMultipleAppointments();
    }
}