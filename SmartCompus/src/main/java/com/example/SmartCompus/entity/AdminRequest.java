package com.example.SmartCompus.entity;

import com.example.SmartCompus.enums.RequestStatus;
import com.example.SmartCompus.enums.RequestType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "admin_requests")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AdminRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;

    @Column(nullable = false)
    private LocalDate submissionDate;

    private String refusalReason;
}
