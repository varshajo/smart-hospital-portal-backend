package com.hospital.portal.repository;

import com.hospital.portal.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Double booking check panna
    boolean existsByDoctorIdAndAppointmentDateAndTimeSlotAndStatusNot(
        Long doctorId, LocalDate appointmentDate, LocalTime timeSlot, String status
    );
    List<Appointment> findByDoctorIdAndAppointmentDate(Long doctorId, LocalDate date);
}
