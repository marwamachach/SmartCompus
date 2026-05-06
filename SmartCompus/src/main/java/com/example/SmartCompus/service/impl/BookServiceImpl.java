package com.example.SmartCompus.service.impl;

import com.example.SmartCompus.dto.request.CreateBookRequest;
import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.Book;
import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.enums.UserRole;
import com.example.SmartCompus.exception.CampusException;
import com.example.SmartCompus.repository.BookRepository;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Override
    public List<Book> getAllBooks(String search, Boolean available) {
        if (search != null && !search.isBlank()) {
            return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(search, search);
        }
        if (available != null) {
            return bookRepository.findByAvailable(available);
        }
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new CampusException("Book not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    public Book createBook(CreateBookRequest request) {
        User librarian = requireRole(request.getUserId(), UserRole.LIBRARIAN);
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .available(true)
                .build();
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Integer id, CreateBookRequest request) {
        requireRole(request.getUserId(), UserRole.LIBRARIAN);
        Book book = getBookById(id);
        if (request.getTitle() != null) book.setTitle(request.getTitle());
        if (request.getAuthor() != null) book.setAuthor(request.getAuthor());
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Integer id, Integer userId) {
        requireRole(userId, UserRole.LIBRARIAN);
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    @Override
    public Book borrowBook(Integer id, UserIdRequest request) {
        User user = requireRole(request.getUserId(), UserRole.STUDENT);
        if (!user.getValid()) {
            throw new CampusException("Student is not valid.", HttpStatus.FORBIDDEN);
        }
        Book book = getBookById(id);
        if (!book.getAvailable()) {
            throw new CampusException("Book is not available.", HttpStatus.CONFLICT);
        }
        long borrowed = bookRepository.countByBorrowedByUserId(request.getUserId());
        if (borrowed >= 3) {
            throw new CampusException("Student cannot borrow more than 3 books.", HttpStatus.CONFLICT);
        }
        book.setAvailable(false);
        book.setBorrowedByUserId(request.getUserId());
        book.setExpectedReturnDate(LocalDate.now().plusDays(14));
        return bookRepository.save(book);
    }

    @Override
    public Book returnBook(Integer id, UserIdRequest request) {
        Book book = getBookById(id);
        if (book.getAvailable()) {
            throw new CampusException("Book is not currently borrowed.", HttpStatus.BAD_REQUEST);
        }
        book.setAvailable(true);
        book.setBorrowedByUserId(null);
        book.setExpectedReturnDate(null);
        return bookRepository.save(book);
    }

    // ── Helpers ──────────────────────────────────────────────
    private User requireRole(Integer userId, UserRole expectedRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
        if (user.getRole() != expectedRole) {
            throw new CampusException(
                    "Only " + expectedRole.name().toLowerCase() + "s can perform this action.",
                    HttpStatus.FORBIDDEN);
        }
        return user;
    }
}
