package com.example.SmartCompus.service;

import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.Book;
import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.enums.UserRole;
import com.example.SmartCompus.exception.CampusException;
import com.example.SmartCompus.repository.BookRepository;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.impl.BookServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock BookRepository bookRepository;
    @Mock UserRepository userRepository;
    @InjectMocks BookServiceImpl bookService;

    @Test
    void borrow_shouldFail_whenBookNotAvailable() {
        User student = User.builder().id(1).role(UserRole.STUDENT).valid(true).build();
        Book book = Book.builder().id(1).available(false).build();

        when(userRepository.findById(1)).thenReturn(Optional.of(student));
        when(bookRepository.findById(1)).thenReturn(Optional.of(book));

        UserIdRequest req = new UserIdRequest();
        req.setUserId(1);

        assertThrows(CampusException.class, () -> bookService.borrowBook(1, req));
    }

    @Test
    void borrow_shouldFail_whenStudentExceedsLimit() {
        User student = User.builder().id(1).role(UserRole.STUDENT).valid(true).build();
        Book book = Book.builder().id(1).available(true).build();

        when(userRepository.findById(1)).thenReturn(Optional.of(student));
        when(bookRepository.findById(1)).thenReturn(Optional.of(book));
        when(bookRepository.countByBorrowedByUserId(1)).thenReturn(3L);

        UserIdRequest req = new UserIdRequest();
        req.setUserId(1);

        assertThrows(CampusException.class, () -> bookService.borrowBook(1, req));
    }

    @Test
    void borrow_shouldFail_whenStudentNotValid() {
        User student = User.builder().id(1).role(UserRole.STUDENT).valid(false).build();
        when(userRepository.findById(1)).thenReturn(Optional.of(student));

        UserIdRequest req = new UserIdRequest();
        req.setUserId(1);

        assertThrows(CampusException.class, () -> bookService.borrowBook(1, req));
    }
}
