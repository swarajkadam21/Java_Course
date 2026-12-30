package com.shop.library.dto;

import jakarta.validation.constraints.*;

public record BookRequest(
        @NotBlank(message = "title is required") String title,
        @NotBlank(message = "author is required") String author,
        String isbn,
        @NotNull(message = "totalCopies is required")
        @Min(value = 0, message = "totalCopies cannot be negative") Integer totalCopies) {
}
