package com.shop.hospital.dto;

import com.shop.hospital.entity.Doctor;
import java.math.BigDecimal;

public record DoctorResponse(Long id, String name, String specialization,
                             BigDecimal consultationFee, boolean active) {
    public static DoctorResponse from(Doctor d) {
        return new DoctorResponse(d.getId(), d.getName(), d.getSpecialization(),
                d.getConsultationFee(), d.isActive());
    }
}
