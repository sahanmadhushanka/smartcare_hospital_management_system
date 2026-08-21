package com.hospitalmanagement.smartcare.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "admissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
//    private Room room;

    @Column(name = "admit_date", nullable = false)
    private LocalDateTime admitDate;

    @Column(name = "discharge_date")
    private LocalDateTime dischargeDate;

    @Column(name = "status", length = 20)
    private String status = "ADMITTED";
}