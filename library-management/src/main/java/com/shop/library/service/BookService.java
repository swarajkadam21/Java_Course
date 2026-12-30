package com.shop.library.service;

import com.shop.library.dto.BookRequest;
import com.shop.library.dto.BookResponse;
import com.shop.library.exception.ConflictException;
import com.shop.library.exception.ResourceNotFoundException;
import com.shop.library.model.Book;
import com.shop.library.repository.BookRepository;
import com.shop.library.repository.BorrowingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository books;
    private final BorrowingRepository borrowings;

    public BookService(BookRepository books, BorrowingRepository borrowings) {
        this.books = books;
        this.borrowings = borrowings;
    }

    public List<BookResponse> findAll() {
        return books.findAll().stream().map(BookResponse::from).toList();
    }

    public BookResponse findById(Long id) {
        return BookResponse.from(find(id));
    }

    public BookResponse create(BookRequest req) {
        Book b = new Book();
        b.setTitle(req.title());
        b.setAuthor(req.author());
        b.setIsbn(req.isbn());
        b.setTotalCopies(req.totalCopies());
        b.setAvailableCopies(req.totalCopies());
        return BookResponse.from(books.save(b));
    }

    @Transactional
    public BookResponse update(Long id, BookRequest req) {
        Book b = find(id);
        long active = borrowings.countByBookIdAndReturnedAtIsNull(id);
        if (req.totalCopies() < active) {
            throw new ConflictException("totalCopies cannot be less than copies currently borrowed (" + active + ")");
        }
        b.setTitle(req.title());
        b.setAuthor(req.author());
        b.setIsbn(req.isbn());
        b.setTotalCopies(req.totalCopies());
        b.setAvailableCopies(req.totalCopies() - (int) active);
        return BookResponse.from(books.save(b));
    }

    @Transactional
    public void delete(Long id) {
        Book b = find(id);
        if (borrowings.countByBookIdAndReturnedAtIsNull(id) > 0) {
            throw new ConflictException("Book cannot be deleted while copies are borrowed");
        }
        borrowings.deleteByBookId(id); // remove returned-history rows first (foreign key)
        books.delete(b);
    }

    private Book find(Long id) {
        return books.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
    }
}
