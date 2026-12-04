package com.example.auth_api.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "processing_logs")
public class ProcessingLog {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Getter
    @Column(name = "input_text", nullable = false, columnDefinition = "TEXT")
    private String inputText;

    @Getter
    @Column(name = "output_text", nullable = false, columnDefinition = "TEXT")
    private String outputText;

    @Getter
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected ProcessingLog() {

    }

    public ProcessingLog(UUID userId, String inputText, String outputText) {
        this.userId = userId;
        this.inputText = inputText;
        this.outputText = outputText;
        this.createdAt = Instant.now();
    }

}
