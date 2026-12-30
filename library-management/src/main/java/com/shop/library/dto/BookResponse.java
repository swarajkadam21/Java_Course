package com.shop.library.dto;

import com.shop.library.model.Book;

public record BookResponse(Long id, String title, String author, String isbn,
                           Integer totalCopies, Integer availableCopies) {
    public static BookResponse from(Book b) {
        return new BookResponse(b.getId(), b.getTitle(), b.getAuthor(), b.getIsbn(),
                b.getTotalCopies(), b.getAvailableCopies());
    }
}
