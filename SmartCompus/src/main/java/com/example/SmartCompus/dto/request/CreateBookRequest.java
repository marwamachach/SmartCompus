package com.example.SmartCompus.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBookRequest {
    @NotNull
    private Integer userId;
    @NotBlank
    private String title;
    @NotBlank
    private String author;
}
