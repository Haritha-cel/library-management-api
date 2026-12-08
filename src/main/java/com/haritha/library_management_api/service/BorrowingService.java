package com.haritha.library_management_api.service;

import com.haritha.library_management_api.entity.*;
import com.haritha.library_management_api.repository.BookRepository;
import com.haritha.library_management_api.repository.MemberRepository;
import com.haritha.library_management_api.repository.BorrowingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowingService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowingRepository borrowingRepository;

    public BorrowingService(
            BookRepository bookRepository,
            MemberRepository memberRepository,
            BorrowingRepository borrowingRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowingRepository = borrowingRepository;
    }

    // Borrow a book
    @Transactional
    public Borrowing borrowBook(Long bookId, Long memberId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No available copies of this book");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Borrowing borrowing = new Borrowing();
        borrowing.setBook(book);
        borrowing.setMember(member);
        borrowing.setBorrowDate(LocalDate.now());
        borrowing.setDueDate(LocalDate.now().plusDays(14));
        borrowing.setStatus(BorrowingStatus.BORROWED);

        return borrowingRepository.save(borrowing);
    }

    // Return a book
    @Transactional
    public Borrowing returnBook(Long borrowingId) {

        Borrowing borrowing = borrowingRepository.findById(borrowingId)
                .orElseThrow(() -> new RuntimeException("Borrowing record not found"));

        if (borrowing.getStatus() == BorrowingStatus.RETURNED) {
            throw new RuntimeException("This book has already been returned");
        }

        Book book = borrowing.getBook();

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        borrowing.setReturnDate(LocalDate.now());
        borrowing.setStatus(BorrowingStatus.RETURNED);

        return borrowingRepository.save(borrowing);
    }

    // Get all borrowing records
    public List<Borrowing> getAllBorrowings() {
        return borrowingRepository.findAll();
    }

    // Get borrowing records by member
    public List<Borrowing> getBorrowingsByMember(Long memberId) {
        return borrowingRepository.findByMemberId(memberId);
    }

    // Get borrowing records by book
    public List<Borrowing> getBorrowingsByBook(Long bookId) {
        return borrowingRepository.findByBookId(bookId);
    }

    // Get currently borrowed books
    public List<Borrowing> getActiveBorrowings() {
        return borrowingRepository.findByStatus(BorrowingStatus.BORROWED);
    }
}

