package com.shop.library.dto;

import com.shop.library.model.Borrowing;
import java.time.LocalDateTime;

public record BorrowingResponse(Long id, Long bookId, String bookTitle,
                                LocalDateTime borrowedAt, LocalDateTime returnedAt, String status) {
    public static BorrowingResponse from(Borrowing b) {
        return new BorrowingResponse(b.getId(), b.getBook().getId(), b.getBook().getTitle(),
                b.getBorrowedAt(), b.getReturnedAt(),
                b.getReturnedAt() == null ? "BORROWED" : "RETURNED");
    }
}
