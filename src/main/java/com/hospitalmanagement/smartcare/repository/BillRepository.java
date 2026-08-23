package com.hospitalmanagement.smartcare.repository;

import com.hospitalmanagement.smartcare.entity.Bill;
import com.hospitalmanagement.smartcare.entity.Bill.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BillRepository extends JpaRepository<Bill, Long> {

    Optional<Bill> findByPatientIdAndPaymentStatus(Long patientId, PaymentStatus paymentStatus);
}