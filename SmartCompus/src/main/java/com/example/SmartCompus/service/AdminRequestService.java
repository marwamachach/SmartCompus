package com.example.SmartCompus.service;

import com.example.SmartCompus.dto.request.CreateAdminRequestDTO;
import com.example.SmartCompus.dto.request.RefuseAdminRequestDTO;
import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.AdminRequest;

import java.util.List;

public interface AdminRequestService {
    List<AdminRequest> getAllRequests(Integer userId, String status, String type);
    List<AdminRequest> getRequestsByUser(Integer userId);
    AdminRequest createRequest(CreateAdminRequestDTO dto);
    AdminRequest validateRequest(Integer id, UserIdRequest request);
    AdminRequest refuseRequest(Integer id, RefuseAdminRequestDTO dto);
}
