package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Admission;
import com.hospitalmanagement.smartcare.repository.AdmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final RoomRepository roomRepository;

    // Constructor Injection (Best Practice)
    public AdmissionService(AdmissionRepository admissionRepository, RoomRepository roomRepository) {
        this.admissionRepository = admissionRepository;
        this.roomRepository = roomRepository;
    }

    // 1. Check Room Availability
    public List<Room> getAvailableRooms() {
        return roomRepository.findByIsAvailableTrue();
    }

    // 2. Admit Patient
    @Transactional
    public Admission admitPatient(Admission admission) {
        Room room = roomRepository.findById(admission.getRoom().getId())
                .orElseThrow(() -> new RuntimeException("Room not found with ID: " + admission.getRoom().getId()));

        if (!room.getIsAvailable()) {
            throw new RuntimeException("Selected room is not available!");
        }

        // Room availability update
        room.setIsAvailable(false);
        roomRepository.save(room);

        admission.setAdmitDate(LocalDateTime.now());
        admission.setStatus("ADMITTED");
        return admissionRepository.save(admission);
    }

    // 3. Discharge Patient
    @Transactional
    public Admission dischargePatient(Long admissionId) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new RuntimeException("Admission record not found with ID: " + admissionId));

        admission.setDischargeDate(LocalDateTime.now());
        admission.setStatus("DISCHARGED");

        // Make room available again
        Room room = admission.getRoom();
        room.setIsAvailable(true);
        roomRepository.save(room);

        return admissionRepository.save(admission);
    }

    // 4. Get Active ICU Admissions
    public List<Admission> getActiveIcuAdmissions() {
        return admissionRepository.findActiveIcuAdmissions();
    }
}