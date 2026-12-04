package com.example.auth_api.dto;

import java.time.Instant;
import java.util.UUID;

public record ProcessingLogResponse(
        UUID id,
        String inputText,
        String outputText,
        Instant createdAt) {
}
