package com.example.SmartCompus.service;

import com.example.SmartCompus.dto.request.CreateReservationRequest;
import com.example.SmartCompus.entity.Reservation;

import java.util.List;

public interface ReservationService {
    List<Reservation> getAllReservations(Integer userId, Integer roomId);
    Reservation createReservation(CreateReservationRequest request);
    void cancelReservation(Integer id, Integer userId);
}
