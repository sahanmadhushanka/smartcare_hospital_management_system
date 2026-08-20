package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Doctor;
import com.hospitalmanagement.smartcare.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor addDoctor(Doctor doctor) {
        // Validation: Empty names not allowed
        if (doctor.getFirstName() == null || doctor.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor first name cannot be empty");
        }
        // Validation: Consultation Fee > 0
        if (doctor.getConsultationFee() == null || doctor.getConsultationFee() <= 0) {
            throw new IllegalArgumentException("Consultation fee must be greater than zero");
        }
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));

        // Update details
        doctor.setFirstName(doctorDetails.getFirstName());
        doctor.setLastName(doctorDetails.getLastName());
        doctor.setPhoneNumber(doctorDetails.getPhoneNumber());
        doctor.setQualification(doctorDetails.getQualification());
        doctor.setSpecialization(doctorDetails.getSpecialization());

        // Validation for update
        if (doctorDetails.getConsultationFee() != null && doctorDetails.getConsultationFee() > 0) {
            doctor.setConsultationFee(doctorDetails.getConsultationFee());
        } else {
            throw new IllegalArgumentException("Consultation fee must be greater than zero");
        }

        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}