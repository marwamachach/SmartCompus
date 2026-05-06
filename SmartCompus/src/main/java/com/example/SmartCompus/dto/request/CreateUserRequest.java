package com.example.SmartCompus.dto.request;

import com.example.SmartCompus.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotBlank
    private String fullName;
    @Email @NotBlank
    private String email;
    @NotNull
    private UserRole role;
    @NotNull
    private Boolean valid;
}
