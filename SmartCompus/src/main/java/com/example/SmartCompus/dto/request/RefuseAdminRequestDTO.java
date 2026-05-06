package com.example.SmartCompus.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RefuseAdminRequestDTO {
    @NotNull
    private Integer userId;
    @NotBlank
    private String refusalReason;
}
