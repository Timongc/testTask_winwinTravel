package com.example.auth_api.dto;

import jakarta.validation.constraints.NotBlank;

public record ProcessingRequest(
        @NotBlank String text
) {
}
