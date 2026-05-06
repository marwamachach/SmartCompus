package com.example.SmartCompus.controller;

import com.example.SmartCompus.dto.request.CreateBookRequest;
import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.Book;
import com.example.SmartCompus.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public List<Book> getAllBooks(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean available) {
        return bookService.getAllBooks(search, available);
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Integer id) {
        return bookService.getBookById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book createBook(@Valid @RequestBody CreateBookRequest request) {
        return bookService.createBook(request);
    }

    @PatchMapping("/{id}")
    public Book updateBook(@PathVariable Integer id,
                           @Valid @RequestBody CreateBookRequest request) {
        return bookService.updateBook(id, request);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteBook(@PathVariable Integer id,
                                          @RequestParam Integer userId) {
        bookService.deleteBook(id, userId);
        return Map.of("detail", "Book deleted successfully.");
    }

    @PostMapping("/{id}/borrow")
    public Map<String, Object> borrowBook(@PathVariable Integer id,
                                          @Valid @RequestBody UserIdRequest request) {
        Book book = bookService.borrowBook(id, request);
        return Map.of("message", "Book borrowed successfully.", "book", book);
    }

    @PostMapping("/{id}/return")
    public Map<String, Object> returnBook(@PathVariable Integer id,
                                          @Valid @RequestBody UserIdRequest request) {
        Book book = bookService.returnBook(id, request);
        return Map.of("message", "Book returned successfully.", "book", book);
    }
}
