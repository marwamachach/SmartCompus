package com.example.SmartCompus.service.impl;

import com.example.SmartCompus.dto.request.CreateAdminRequestDTO;
import com.example.SmartCompus.dto.request.RefuseAdminRequestDTO;
import com.example.SmartCompus.dto.request.UserIdRequest;
import com.example.SmartCompus.entity.AdminRequest;
import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.enums.RequestStatus;
import com.example.SmartCompus.enums.RequestType;
import com.example.SmartCompus.enums.UserRole;
import com.example.SmartCompus.exception.CampusException;
import com.example.SmartCompus.repository.AdminRequestRepository;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.AdminRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminRequestServiceImpl implements AdminRequestService {

    private final AdminRequestRepository adminRequestRepository;
    private final UserRepository userRepository;

    @Override
    public List<AdminRequest> getAllRequests(Integer userId, String status, String type) {
        if (userId != null) return adminRequestRepository.findByUserId(userId);
        if (status != null) return adminRequestRepository.findByStatus(RequestStatus.valueOf(status));
        if (type != null) return adminRequestRepository.findByType(RequestType.valueOf(type));
        return adminRequestRepository.findAll();
    }

    @Override
    public List<AdminRequest> getRequestsByUser(Integer userId) {
        return adminRequestRepository.findByUserId(userId);
    }

    @Override
    public AdminRequest createRequest(CreateAdminRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
        if (user.getRole() != UserRole.STUDENT) {
            throw new CampusException("Only students can submit administrative requests.", HttpStatus.FORBIDDEN);
        }
        if (!user.getValid()) {
            throw new CampusException("Student is not valid.", HttpStatus.FORBIDDEN);
        }
        AdminRequest request = AdminRequest.builder()
                .userId(dto.getUserId())
                .type(dto.getType())
                .status(RequestStatus.EN_ATTENTE)
                .submissionDate(LocalDate.now())
                .build();
        return adminRequestRepository.save(request);
    }

    @Override
    public AdminRequest validateRequest(Integer id, UserIdRequest request) {
        requireAdmin(request.getUserId());
        AdminRequest adminRequest = getRequestOrThrow(id);
        if (adminRequest.getStatus() != RequestStatus.EN_ATTENTE) {
            throw new CampusException("Only pending requests can be validated.", HttpStatus.CONFLICT);
        }
        adminRequest.setStatus(RequestStatus.VALIDEE);
        return adminRequestRepository.save(adminRequest);
    }

    @Override
    public AdminRequest refuseRequest(Integer id, RefuseAdminRequestDTO dto) {
        requireAdmin(dto.getUserId());
        AdminRequest adminRequest = getRequestOrThrow(id);
        if (adminRequest.getStatus() != RequestStatus.EN_ATTENTE) {
            throw new CampusException("Only pending requests can be refused.", HttpStatus.CONFLICT);
        }
        adminRequest.setStatus(RequestStatus.REFUSEE);
        adminRequest.setRefusalReason(dto.getRefusalReason());
        return adminRequestRepository.save(adminRequest);
    }

    private AdminRequest getRequestOrThrow(Integer id) {
        return adminRequestRepository.findById(id)
                .orElseThrow(() -> new CampusException("Request not found.", HttpStatus.NOT_FOUND));
    }

    private void requireAdmin(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
        if (user.getRole() != UserRole.ADMIN) {
            throw new CampusException("Only admins can perform this action.", HttpStatus.FORBIDDEN);
        }
    }
}
