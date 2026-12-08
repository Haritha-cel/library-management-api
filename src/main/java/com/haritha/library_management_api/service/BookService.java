package com.haritha.library_management_api.service;

import com.haritha.library_management_api.entity.Book;
import com.haritha.library_management_api.entity.BorrowingStatus;
import com.haritha.library_management_api.repository.BookRepository;
import com.haritha.library_management_api.repository.BorrowingRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BorrowingRepository borrowingRepository;

    public BookService(
            BookRepository bookRepository,
            BorrowingRepository borrowingRepository) {
        this.bookRepository = bookRepository;
        this.borrowingRepository = borrowingRepository;
    }

    public Book addBook(Book book) {

        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new RuntimeException("ISBN already registered");
        }

        book.setAvailableCopies(book.getTotalCopies());

        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> searchByCategory(String category) {
        return bookRepository.findByCategoryIgnoreCase(category);
    }

    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (bookRepository.existsByIsbnAndIdNot(
                updatedBook.getIsbn(), id)) {
            throw new RuntimeException("ISBN already registered");
        }

        long borrowedCopies = borrowingRepository
                .countByBookIdAndStatus(id, BorrowingStatus.BORROWED);

        if (updatedBook.getTotalCopies() < borrowedCopies) {
            throw new RuntimeException(
                "Total copies cannot be less than currently borrowed copies"
            );
       }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setTotalCopies(updatedBook.getTotalCopies());

        existingBook.setAvailableCopies(
                updatedBook.getTotalCopies() - (int) borrowedCopies
        );

        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }

        bookRepository.deleteById(id);
    }
}

