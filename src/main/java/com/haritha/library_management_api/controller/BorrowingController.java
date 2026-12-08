package com.haritha.library_management_api.controller;

import com.haritha.library_management_api.entity.Borrowing;
import com.haritha.library_management_api.service.BorrowingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowings")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    // Borrow a book
    @PostMapping("/borrow")
    public ResponseEntity<Borrowing> borrowBook(
            @RequestParam Long bookId,
            @RequestParam Long memberId) {

        Borrowing borrowing = borrowingService.borrowBook(bookId, memberId);

        return new ResponseEntity<>(borrowing, HttpStatus.CREATED);
    }

    // Return a borrowed book
    @PutMapping("/return/{borrowingId}")
    public ResponseEntity<Borrowing> returnBook(
            @PathVariable Long borrowingId) {

        return ResponseEntity.ok(
                borrowingService.returnBook(borrowingId)
        );
    }

    // Get all borrowing records
    @GetMapping
    public ResponseEntity<List<Borrowing>> getAllBorrowings() {
        return ResponseEntity.ok(borrowingService.getAllBorrowings());
    }

    // Get borrowing records by member
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByMember(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                borrowingService.getBorrowingsByMember(memberId)
        );
    }

    // Get borrowing records by book
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByBook(
            @PathVariable Long bookId) {

        return ResponseEntity.ok(
                borrowingService.getBorrowingsByBook(bookId)
        );
    }

    // Get currently borrowed books
    @GetMapping("/active")
    public ResponseEntity<List<Borrowing>> getActiveBorrowings() {
        return ResponseEntity.ok(
                borrowingService.getActiveBorrowings()
        );
    }
}
