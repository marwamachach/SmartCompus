package com.example.SmartCompus.repository;

import com.example.SmartCompus.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {
    List<Room> findByCapacityGreaterThanEqual(Integer minCapacity);
}
