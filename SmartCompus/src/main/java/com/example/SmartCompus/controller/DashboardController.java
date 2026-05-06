package com.example.SmartCompus.controller;

import com.example.SmartCompus.enums.RequestStatus;
import com.example.SmartCompus.enums.ReservationStatus;
import com.example.SmartCompus.enums.UserRole;
import com.example.SmartCompus.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;
    private final AdminRequestRepository adminRequestRepository;

    @GetMapping("/overview")
    public Map<String, Object> overview() {
        long totalUsers = userRepository.count();
        long students = userRepository.findAll().stream()
                .filter(u -> u.getRole() == UserRole.STUDENT).count();
        long admins = userRepository.findAll().stream()
                .filter(u -> u.getRole() == UserRole.ADMIN).count();
        long librarians = userRepository.findAll().stream()
                .filter(u -> u.getRole() == UserRole.LIBRARIAN).count();

        long totalBooks = bookRepository.count();
        long availableBooks = bookRepository.findByAvailable(true).size();

        long totalRooms = roomRepository.count();
        long totalReservations = reservationRepository.count();
        long activeReservations = reservationRepository.countByStatus(ReservationStatus.ACTIVE);

        long totalRequests = adminRequestRepository.count();
        long pending = adminRequestRepository.countByStatus(RequestStatus.EN_ATTENTE);
        long validated = adminRequestRepository.countByStatus(RequestStatus.VALIDEE);
        long refused = adminRequestRepository.countByStatus(RequestStatus.REFUSEE);

        return Map.of(
                "users", Map.of("total", totalUsers, "students", students,
                        "admins", admins, "librarians", librarians),
                "books", Map.of("total", totalBooks, "available", availableBooks,
                        "borrowed", totalBooks - availableBooks),
                "rooms", Map.of("total", totalRooms),
                "reservations", Map.of("total", totalReservations, "active", activeReservations),
                "adminRequests", Map.of("total", totalRequests, "pending", pending,
                        "validated", validated, "refused", refused)
        );
    }
}
