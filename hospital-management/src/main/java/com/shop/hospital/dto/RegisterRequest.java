package com.shop.hospital.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank(message = "fullName is required")
        String fullName,

        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        String email,

        @NotBlank(message = "password is required")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s]).{8,}$",
                 message = "password must be at least 8 characters with uppercase, lowercase, digit and special character")
        String password) {
}
