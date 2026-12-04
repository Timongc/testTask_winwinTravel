package com.example.auth_api.repository;

import com.example.auth_api.entity.ProcessingLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProcessingLogRepository
        extends JpaRepository<ProcessingLog, UUID> {

    List<ProcessingLog> findAllByUserIdOrderByCreatedAtDesc(UUID userId);
}
