package com.example.SmartCompus.controller;

import com.example.SmartCompus.dto.request.CreateReservationRequest;
import com.example.SmartCompus.entity.Reservation;
import com.example.SmartCompus.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping
    public List<Reservation> getAll(
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) Integer roomId) {
        return reservationService.getAllReservations(userId, roomId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> createReservation(@Valid @RequestBody CreateReservationRequest request) {
        Reservation r = reservationService.createReservation(request);
        return Map.of("message", "Room reserved successfully.", "reservation", r);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> cancelReservation(@PathVariable Integer id,
                                                  @RequestParam Integer userId) {
        reservationService.cancelReservation(id, userId);
        return Map.of("detail", "Reservation cancelled successfully.");
    }
}
