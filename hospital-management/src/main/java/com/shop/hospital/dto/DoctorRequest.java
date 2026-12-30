package com.shop.hospital.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/** ADMIN creates a doctor together with the doctor's login account. */
public record DoctorRequest(
        @NotBlank(message = "name is required") String name,
        @NotBlank(message = "specialization is required") String specialization,
        @NotNull(message = "consultationFee is required")
        @DecimalMin(value = "0.0", message = "consultationFee cannot be negative") BigDecimal consultationFee,
        Boolean active,

        @NotBlank(message = "email is required")
        @Email(message = "email must be valid") String email,

        @NotBlank(message = "password is required")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s]).{8,}$",
                 message = "password must be at least 8 characters with uppercase, lowercase, digit and special character")
        String password) {
}
