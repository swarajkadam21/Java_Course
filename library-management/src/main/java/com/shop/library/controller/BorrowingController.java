package com.shop.library.controller;

import com.shop.library.dto.BorrowingResponse;
import com.shop.library.service.BorrowingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowings")
public class BorrowingController {

    private final BorrowingService service;

    public BorrowingController(BorrowingService service) {
        this.service = service;
    }

    @PostMapping("/{bookId}")
    public ResponseEntity<BorrowingResponse> borrow(@PathVariable Long bookId,
                                                    @AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.borrow(bookId, principal.getUsername()));
    }

    @PatchMapping("/{id}/return")
    public ResponseEntity<BorrowingResponse> returnBook(@PathVariable Long id,
                                                        @AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(service.returnBook(id, principal.getUsername()));
    }

    @GetMapping("/my")
    public ResponseEntity<List<BorrowingResponse>> mine(@AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(service.myBorrowings(principal.getUsername()));
    }
}
