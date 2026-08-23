package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Appointment;
import com.hospitalmanagement.smartcare.entity.Appointment.AppointmentStatus;
import com.hospitalmanagement.smartcare.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // 1. Book Appointment
    public Appointment bookAppointment(Appointment appointment) {
        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past!");
        }

        boolean isClashed = appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                AppointmentStatus.CANCELLED
        );

        if (isClashed) {
            throw new IllegalStateException("Doctor is already booked at this date and time!");
        }

        appointment.setStatus(AppointmentStatus.BOOKED);
        return appointmentRepository.save(appointment);
    }

    // 2. Get All Appointments
    @Transactional(readOnly = true)
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // 3. Get Appointment By ID
    @Transactional(readOnly = true)
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with ID: " + id));
    }

    // 4. Update Appointment
    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        Appointment existing = getAppointmentById(id);

        existing.setAppointmentDate(updatedAppointment.getAppointmentDate());
        existing.setAppointmentTime(updatedAppointment.getAppointmentTime());
        existing.setConsultationRoom(updatedAppointment.getConsultationRoom());
        if (updatedAppointment.getStatus() != null) {
            existing.setStatus(updatedAppointment.getStatus());
        }
        existing.setPatientId(updatedAppointment.getPatientId());
        existing.setDoctorId(updatedAppointment.getDoctorId());

        return appointmentRepository.save(existing);
    }

    // 5. Cancel Appointment
    public Appointment cancelAppointment(Long id) {
        return appointmentRepository.findById(id)
                .map(appointment -> {
                    appointment.setStatus(AppointmentStatus.CANCELLED);
                    return appointmentRepository.save(appointment);
                })
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with ID: " + id));
    }

    // 6. View Doctor Schedule
    @Transactional(readOnly = true)
    public List<Appointment> getDoctorSchedule(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }
}