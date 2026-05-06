package com.example.SmartCompus.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateRoomRequest {
    @NotNull
    private Integer userId;
    @NotBlank
    private String name;
    @NotNull
    private Integer capacity;
    @NotNull
    private Boolean available;
}
