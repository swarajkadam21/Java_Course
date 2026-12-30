package com.shop.hospital.dto;

import com.shop.hospital.entity.Appointment;
import com.shop.hospital.entity.AppointmentStatus;
import java.time.LocalDateTime;

public record AppointmentResponse(Long id, Long doctorId, String doctorName,
                                  Long patientId, String patientName,
                                  LocalDateTime appointmentDateTime, String reason,
                                  AppointmentStatus status) {
    public static AppointmentResponse from(Appointment a) {
        return new AppointmentResponse(a.getId(),
                a.getDoctor().getId(), a.getDoctor().getName(),
                a.getPatient().getId(), a.getPatient().getFullName(),
                a.getAppointmentDateTime(), a.getReason(), a.getStatus());
    }
}
