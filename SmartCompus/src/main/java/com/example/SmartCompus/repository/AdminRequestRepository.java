package com.example.SmartCompus.repository;

import com.example.SmartCompus.entity.AdminRequest;
import com.example.SmartCompus.enums.RequestStatus;
import com.example.SmartCompus.enums.RequestType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRequestRepository extends JpaRepository<AdminRequest, Integer> {
    List<AdminRequest> findByUserId(Integer userId);
    List<AdminRequest> findByStatus(RequestStatus status);
    List<AdminRequest> findByType(RequestType type);
    long countByStatus(RequestStatus status);
}
