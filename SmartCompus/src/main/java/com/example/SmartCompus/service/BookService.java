package com.example.SmartCompus.service;

import com.example.SmartCompus.dto.request.CreateBookRequest;
import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks(String search, Boolean available);
    Book getBookById(Integer id);
    Book createBook(CreateBookRequest request);
    Book updateBook(Integer id, CreateBookRequest request);
    void deleteBook(Integer id, Integer userId);
    Book borrowBook(Integer id, UserIdRequest request);
    Book returnBook(Integer id, UserIdRequest request);
}
