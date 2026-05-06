package com.example.SmartCompus.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserIdRequest {
    @NotNull
    private Integer userId;
}
