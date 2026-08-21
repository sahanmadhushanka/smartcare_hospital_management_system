package com.hospitalmanagement.smartcare.repository;

import com.hospitalmanagement.smartcare.entity.Admission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdmissionRepository extends JpaRepository<Admission, Long> {

    @Procedure(procedureName = "sp_discharge_patient")
    void spDischargePatient(@Param("p_admission_id") Long admissionId);

    @Query("SELECT a FROM Admission a JOIN a.room r WHERE r.roomType = 'ICU' AND a.status = 'ADMITTED'")
    List<Admission> findActiveIcuAdmissions();

    Optional<Admission> findByPatientIdAndStatus(Long patientId, String status);

    Optional<Admission> findByRoomIdAndStatus(Long roomId, String status);
}