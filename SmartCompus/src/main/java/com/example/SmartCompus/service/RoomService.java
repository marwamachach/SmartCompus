package com.example.SmartCompus.service;

import com.example.SmartCompus.dto.request.CreateRoomRequest;
import com.example.SmartCompus.entity.Room;

import java.util.List;

public interface RoomService {
    List<Room> getAllRooms(Integer minCapacity);
    Room getRoomById(Integer id);
    Room createRoom(CreateRoomRequest request);
    Room updateRoom(Integer id, CreateRoomRequest request);
    void deleteRoom(Integer id, Integer userId);
}
