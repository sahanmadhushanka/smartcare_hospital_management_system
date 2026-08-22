package com.hospitalmanagement.smartcare.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "lab_tests")
public class LabTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "test_name", nullable = false)
    private String testName;

    @Column(name = "test_cost", nullable = false)
    private double cost;

    @Column(name = "test_date", nullable = false)
    private LocalDate testDate = LocalDate.now();

    private String result;

    @Column(name = "technician_name")
    private String technicianName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LabTestStatus status = LabTestStatus.PENDING;

    public enum LabTestStatus {
        PENDING, COMPLETED
    }

    public LabTest() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public String getTechnicianName() { return technicianName; }
    public void setTechnicianName(String technicianName) { this.technicianName = technicianName; }

    public LabTestStatus getStatus() { return status; }
    public void setStatus(LabTestStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LabTest labTest = (LabTest) o;
        return Objects.equals(id, labTest.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}