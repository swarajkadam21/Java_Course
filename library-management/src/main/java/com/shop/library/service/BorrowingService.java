package com.shop.library.service;

import com.shop.library.dto.BorrowingResponse;
import com.shop.library.exception.ConflictException;
import com.shop.library.exception.ResourceNotFoundException;
import com.shop.library.model.Book;
import com.shop.library.model.Borrowing;
import com.shop.library.model.User;
import com.shop.library.repository.BookRepository;
import com.shop.library.repository.BorrowingRepository;
import com.shop.library.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowingService {

    private final BorrowingRepository borrowings;
    private final BookRepository books;
    private final UserRepository users;

    public BorrowingService(BorrowingRepository borrowings, BookRepository books, UserRepository users) {
        this.borrowings = borrowings;
        this.books = books;
        this.users = users;
    }

    @Transactional
    public BorrowingResponse borrow(Long bookId, String email) {
        User user = currentUser(email);
        Book book = books.findByIdForUpdate(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + bookId));

        if (borrowings.existsByUserIdAndBookIdAndReturnedAtIsNull(user.getId(), bookId)) {
            throw new ConflictException("You already have an active borrowing for this book");
        }
        if (book.getAvailableCopies() <= 0) {
            throw new ConflictException("No copies of this book are available");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        Borrowing br = new Borrowing();
        br.setUser(user);
        br.setBook(book);
        br.setBorrowedAt(LocalDateTime.now());
        return BorrowingResponse.from(borrowings.save(br));
    }

    @Transactional
    public BorrowingResponse returnBook(Long borrowingId, String email) {
        Borrowing br = borrowings.findById(borrowingId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrowing not found with id " + borrowingId));
        if (!br.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException("You can only return your own borrowings");
        }
        if (br.getReturnedAt() != null) {
            throw new ConflictException("This borrowing has already been returned");
        }

        Book book = books.findByIdForUpdate(br.getBook().getId()).orElseThrow();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        br.setReturnedAt(LocalDateTime.now());
        return BorrowingResponse.from(br);
    }

    @Transactional(readOnly = true)
    public List<BorrowingResponse> myBorrowings(String email) {
        User user = currentUser(email);
        return borrowings.findByUserIdOrderByBorrowedAtDesc(user.getId())
                .stream().map(BorrowingResponse::from).toList();
    }

    private User currentUser(String email) {
        return users.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
