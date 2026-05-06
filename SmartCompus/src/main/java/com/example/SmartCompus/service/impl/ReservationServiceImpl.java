package com.example.SmartCompus.service.impl;

import com.example.SmartCompus.dto.request.CreateReservationRequest;
import com.example.SmartCompus.entity.Reservation;
import com.example.SmartCompus.entity.Room;
import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.enums.ReservationStatus;
import com.example.SmartCompus.enums.UserRole;
import com.example.SmartCompus.exception.CampusException;
import com.example.SmartCompus.repository.ReservationRepository;
import com.example.SmartCompus.repository.RoomRepository;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Override
    public List<Reservation> getAllReservations(Integer userId, Integer roomId) {
        if (userId != null) return reservationRepository.findByUserId(userId);
        if (roomId != null) return reservationRepository.findByRoomId(roomId);
        return reservationRepository.findAll();
    }

    @Override
    public Reservation createReservation(CreateReservationRequest request) {
        // role & validity check
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
        if (user.getRole() != UserRole.STUDENT) {
            throw new CampusException("Only students can make reservations.", HttpStatus.FORBIDDEN);
        }
        if (!user.getValid()) {
            throw new CampusException("Student is not valid.", HttpStatus.FORBIDDEN);
        }
        if (!request.getStartTime().isBefore(request.getEndTime())) {
            throw new CampusException("startTime must be before endTime.", HttpStatus.BAD_REQUEST);
        }

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new CampusException("Room not found.", HttpStatus.NOT_FOUND));
        if (!room.getAvailable()) {
            throw new CampusException("Room is not available.", HttpStatus.CONFLICT);
        }

        if (reservationRepository.existsRoomConflict(request.getRoomId(), request.getStartTime(), request.getEndTime())) {
            throw new CampusException("Room is already reserved for this time slot.", HttpStatus.CONFLICT);
        }
        if (reservationRepository.existsStudentConflict(request.getUserId(), request.getStartTime(), request.getEndTime())) {
            throw new CampusException("Student already has a reservation during this time slot.", HttpStatus.CONFLICT);
        }

        Reservation reservation = Reservation.builder()
                .userId(request.getUserId())
                .room(room)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .status(ReservationStatus.ACTIVE)
                .build();
        return reservationRepository.save(reservation);
    }

    @Override
    public void cancelReservation(Integer id, Integer userId) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new CampusException("Reservation not found.", HttpStatus.NOT_FOUND));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
        // Admin can cancel any; student only their own
        if (user.getRole() != UserRole.ADMIN && !reservation.getUserId().equals(userId)) {
            throw new CampusException("You can only cancel your own reservations.", HttpStatus.FORBIDDEN);
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }
}
