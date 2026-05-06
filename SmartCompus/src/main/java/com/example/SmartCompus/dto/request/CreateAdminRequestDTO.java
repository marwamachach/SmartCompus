package com.example.SmartCompus.dto.request;

import com.example.SmartCompus.enums.RequestType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAdminRequestDTO {
    @NotNull
    private Integer userId;
    @NotNull
    private RequestType type;
}
