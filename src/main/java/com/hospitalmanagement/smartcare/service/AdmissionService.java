package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Admission;
import com.hospitalmanagement.smartcare.entity.Room;
import com.hospitalmanagement.smartcare.repository.AdmissionRepository;
import com.hospitalmanagement.smartcare.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final RoomRepository roomRepository;

    public AdmissionService(AdmissionRepository admissionRepository, RoomRepository roomRepository) {
        this.admissionRepository = admissionRepository;
        this.roomRepository = roomRepository;
    }

    // 1. Create / Admit Patient
    public Admission createAdmission(Admission admission) {
        if (admission.getAdmitDate() == null) {
            admission.setAdmitDate(LocalDateTime.now());
        }
        if (admission.getStatus() == null) {
            admission.setStatus("ADMITTED");
        }

        if (admission.getRoom() != null && admission.getRoom().getId() != null) {
            Room room = roomRepository.findById(admission.getRoom().getId())
                    .orElseThrow(() -> new RuntimeException("Room not found with ID: " + admission.getRoom().getId()));

            room.setIsAvailable(false);
            roomRepository.save(room);
        }

        return admissionRepository.save(admission);
    }

    public Admission admitPatient(Admission admission) {
        return createAdmission(admission);
    }

    // 2. Get All Admissions
    @Transactional(readOnly = true)
    public List<Admission> getAllAdmissions() {
        return admissionRepository.findAll();
    }

    // 3. Get Admission By ID
    @Transactional(readOnly = true)
    public Admission getAdmissionById(Long id) {
        return admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admission record not found with ID: " + id));
    }

    // 4. Update Admission
    public Admission updateAdmission(Long id, Admission updatedAdmission) {
        Admission existing = getAdmissionById(id);

        if (updatedAdmission.getAdmitDate() != null) {
            existing.setAdmitDate(updatedAdmission.getAdmitDate());
        }
        if (updatedAdmission.getDischargeDate() != null) {
            existing.setDischargeDate(updatedAdmission.getDischargeDate());
        }
        if (updatedAdmission.getStatus() != null) {
            existing.setStatus(updatedAdmission.getStatus());

            if ("DISCHARGED".equalsIgnoreCase(updatedAdmission.getStatus()) && existing.getRoom() != null) {
                Room room = existing.getRoom();
                room.setIsAvailable(true);
                roomRepository.save(room);
            }
        }
        if (updatedAdmission.getPatient() != null) {
            existing.setPatient(updatedAdmission.getPatient());
        }
        if (updatedAdmission.getRoom() != null) {
            existing.setRoom(updatedAdmission.getRoom());
        }

        return admissionRepository.save(existing);
    }

    // 5. Delete Admission
    public void deleteAdmission(Long id) {
        Admission existing = getAdmissionById(id);
        admissionRepository.delete(existing);
    }

    // 6. Discharge Patient
    public Admission dischargePatient(Long admissionId) {
        Admission admission = getAdmissionById(admissionId);
        admission.setDischargeDate(LocalDateTime.now());
        admission.setStatus("DISCHARGED");

        if (admission.getRoom() != null) {
            Room room = admission.getRoom();
            room.setIsAvailable(true);
            roomRepository.save(room);
        }

        return admissionRepository.save(admission);
    }

    // 7. Check Available Rooms
    @Transactional(readOnly = true)
    public List<Room> getAvailableRooms() {
        return roomRepository.findByIsAvailableTrue();
    }

    // 8. Get Active ICU Admissions
    @Transactional(readOnly = true)
    public List<Admission> getActiveIcuAdmissions() {
        return admissionRepository.findActiveIcuAdmissions();
    }
}