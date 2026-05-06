package com.example.SmartCompus.controller;

import com.example.SmartCompus.dto.request.CreateRoomRequest;
import com.example.SmartCompus.entity.Room;
import com.example.SmartCompus.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public List<Room> getAllRooms(@RequestParam(required = false) Integer minCapacity) {
        return roomService.getAllRooms(minCapacity);
    }

    @GetMapping("/{id}")
    public Room getRoom(@PathVariable Integer id) {
        return roomService.getRoomById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Room createRoom(@Valid @RequestBody CreateRoomRequest request) {
        return roomService.createRoom(request);
    }

    @PatchMapping("/{id}")
    public Room updateRoom(@PathVariable Integer id,
                           @Valid @RequestBody CreateRoomRequest request) {
        return roomService.updateRoom(id, request);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteRoom(@PathVariable Integer id,
                                          @RequestParam Integer userId) {
        roomService.deleteRoom(id, userId);
        return Map.of("detail", "Room deleted successfully.");
    }
}
