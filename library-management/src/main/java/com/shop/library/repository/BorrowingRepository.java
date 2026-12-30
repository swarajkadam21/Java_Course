package com.shop.library.repository;

import com.shop.library.model.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    boolean existsByUserIdAndBookIdAndReturnedAtIsNull(Long userId, Long bookId);
    long countByBookIdAndReturnedAtIsNull(Long bookId);
    List<Borrowing> findByUserIdOrderByBorrowedAtDesc(Long userId);
    void deleteByBookId(Long bookId);
}
