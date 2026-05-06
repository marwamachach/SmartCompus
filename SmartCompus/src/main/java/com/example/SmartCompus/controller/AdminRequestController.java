package com.example.SmartCompus.controller;

import com.example.SmartCompus.dto.request.CreateAdminRequestDTO;
import com.example.SmartCompus.dto.request.RefuseAdminRequestDTO;
import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.AdminRequest;
import com.example.SmartCompus.service.AdminRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin-requests")
@RequiredArgsConstructor
public class AdminRequestController {

    private final AdminRequestService adminRequestService;

    @GetMapping
    public List<AdminRequest> getAll(
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type) {
        return adminRequestService.getAllRequests(userId, status, type);
    }

    @GetMapping("/user/{userId}")
    public List<AdminRequest> getByUser(@PathVariable Integer userId) {
        return adminRequestService.getRequestsByUser(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> createRequest(@Valid @RequestBody CreateAdminRequestDTO dto) {
        AdminRequest req = adminRequestService.createRequest(dto);
        return Map.of("message", "Administrative request submitted successfully.", "request", req);
    }

    @PatchMapping("/{id}/validate")
    public Map<String, Object> validate(@PathVariable Integer id,
                                        @Valid @RequestBody UserIdRequest request) {
        AdminRequest req = adminRequestService.validateRequest(id, request);
        return Map.of("message", "Administrative request validated successfully.", "request", req);
    }

    @PatchMapping("/{id}/refuse")
    public Map<String, Object> refuse(@PathVariable Integer id,
                                      @Valid @RequestBody RefuseAdminRequestDTO dto) {
        AdminRequest req = adminRequestService.refuseRequest(id, dto);
        return Map.of("message", "Administrative request refused successfully.", "request", req);
    }
}
