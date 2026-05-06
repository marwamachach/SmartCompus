package com.example.SmartCompus.service.impl;

import com.example.SmartCompus.dto.request.CreateRoomRequest;
import com.example.SmartCompus.entity.Room;
import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.enums.UserRole;
import com.example.SmartCompus.exception.CampusException;
import com.example.SmartCompus.repository.RoomRepository;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Override
    public List<Room> getAllRooms(Integer minCapacity) {
        if (minCapacity != null) {
            return roomRepository.findByCapacityGreaterThanEqual(minCapacity);
        }
        return roomRepository.findAll();
    }

    @Override
    public Room getRoomById(Integer id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new CampusException("Room not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    public Room createRoom(CreateRoomRequest request) {
        requireAdmin(request.getUserId());
        Room room = Room.builder()
                .name(request.getName())
                .capacity(request.getCapacity())
                .available(request.getAvailable())
                .build();
        return roomRepository.save(room);
    }

    @Override
    public Room updateRoom(Integer id, CreateRoomRequest request) {
        requireAdmin(request.getUserId());
        Room room = getRoomById(id);
        if (request.getName() != null) room.setName(request.getName());
        if (request.getCapacity() != null) room.setCapacity(request.getCapacity());
        if (request.getAvailable() != null) room.setAvailable(request.getAvailable());
        return roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Integer id, Integer userId) {
        requireAdmin(userId);
        Room room = getRoomById(id);
        roomRepository.delete(room);
    }

    private void requireAdmin(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
        if (user.getRole() != UserRole.ADMIN) {
            throw new CampusException("Only admins can perform this action.", HttpStatus.FORBIDDEN);
        }
    }
}
