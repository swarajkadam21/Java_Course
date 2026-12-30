package com.shop.hospital.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull(message = "doctorId is required") Long doctorId,
        @NotNull(message = "appointmentDateTime is required")
        @Future(message = "appointmentDateTime must be in the future") LocalDateTime appointmentDateTime,
        @NotBlank(message = "reason is required") String reason) {
}
