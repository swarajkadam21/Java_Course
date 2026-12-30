package com.shop.employee.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank(message = "fullName is required") String fullName,
        @NotBlank(message = "email is required") @Email(message = "email must be valid") String email,
        @NotBlank(message = "password is required")
        @Size(min = 8, message = "password must be at least 8 characters") String password) {
}
