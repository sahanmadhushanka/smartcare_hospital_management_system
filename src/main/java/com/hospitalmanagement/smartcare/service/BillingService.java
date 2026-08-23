package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Bill;
import com.hospitalmanagement.smartcare.entity.Bill.PaymentStatus;
import com.hospitalmanagement.smartcare.entity.LabTest;
import com.hospitalmanagement.smartcare.repository.BillRepository;
import com.hospitalmanagement.smartcare.repository.LabTestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BillingService {

    private final BillRepository billRepository;
    private final LabTestRepository labTestRepository;

    public BillingService(BillRepository billRepository,
                          LabTestRepository labTestRepository) {
        this.billRepository = billRepository;
        this.labTestRepository = labTestRepository;
    }

    @Transactional(readOnly = true)
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill addBill(Bill bill) {
        return billRepository.save(bill);
    }

    @Transactional(readOnly = true)
    public Bill getBillById(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Bill not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<LabTest> getAllLabTests() {
        return labTestRepository.findAll();
    }

    public LabTest addLabTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    // Generate total bill
    public Bill generateBill(Long patientId,
                             double consultationFee,
                             double roomCharges,
                             double medicineCharges) {

        // DB level query usage instead of fetching all records to memory
        List<LabTest> labTests = labTestRepository.findByPatientId(patientId);

        double labCharges = labTests.stream()
                .mapToDouble(LabTest::getCost)
                .sum();

        double totalAmount = consultationFee
                + roomCharges
                + labCharges
                + medicineCharges;

        Bill bill = new Bill();
        bill.setPatientId(patientId);
        bill.setConsultationFee(consultationFee);
        bill.setRoomCharges(roomCharges);
        bill.setLabCharges(labCharges);
        bill.setMedicineCharges(medicineCharges);
        bill.setTotalAmount(totalAmount);
        bill.setPaymentStatus(PaymentStatus.UNPAID); // Type-Safe Enum usage

        return billRepository.save(bill);
    }
}