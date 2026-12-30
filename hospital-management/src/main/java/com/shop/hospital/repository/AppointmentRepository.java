package com.shop.hospital.repository;

import com.shop.hospital.entity.Appointment;
import com.shop.hospital.entity.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // cancelled appointments free the slot, so only BOOKED ones block it
    boolean existsByDoctorIdAndAppointmentDateTimeAndStatus(Long doctorId, LocalDateTime dateTime,
                                                            AppointmentStatus status);

    List<Appointment> findByPatientIdOrderByAppointmentDateTimeDesc(Long patientId);

    List<Appointment> findByDoctorIdOrderByAppointmentDateTimeAsc(Long doctorId);
}
