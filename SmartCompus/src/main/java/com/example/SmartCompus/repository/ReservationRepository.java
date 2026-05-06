package com.example.SmartCompus.repository;

import com.example.SmartCompus.entity.Reservation;
import com.example.SmartCompus.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    List<Reservation> findByUserId(Integer userId);
    List<Reservation> findByRoomId(Integer roomId);

    // Check room conflict: any ACTIVE reservation overlapping the slot
    @Query("SELECT COUNT(r) > 0 FROM Reservation r WHERE r.room.id = :roomId " +
           "AND r.status = 'ACTIVE' " +
           "AND r.startTime < :endTime AND r.endTime > :startTime")
    boolean existsRoomConflict(@Param("roomId") Integer roomId,
                               @Param("startTime") LocalDateTime startTime,
                               @Param("endTime") LocalDateTime endTime);

    // Check student double-booking
    @Query("SELECT COUNT(r) > 0 FROM Reservation r WHERE r.userId = :userId " +
           "AND r.status = 'ACTIVE' " +
           "AND r.startTime < :endTime AND r.endTime > :startTime")
    boolean existsStudentConflict(@Param("userId") Integer userId,
                                  @Param("startTime") LocalDateTime startTime,
                                  @Param("endTime") LocalDateTime endTime);

    long countByStatus(ReservationStatus status);
}
