package com.shop.employee.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank(message = "employeeCode is required") String employeeCode,
        @NotBlank(message = "fullName is required") String fullName,
        @NotBlank(message = "email is required") @Email(message = "email must be valid") String email,
        String department,
        String designation,
        LocalDate joiningDate,
        @NotNull(message = "salary is required")
        @DecimalMin(value = "0.0", message = "salary cannot be negative") BigDecimal salary,
        Boolean active) {
}
