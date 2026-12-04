package com.example.auth_api.service;

import com.example.auth_api.client.DataApiClient;
import com.example.auth_api.entity.ProcessingLog;
import com.example.auth_api.repository.ProcessingLogRepository;
import com.example.auth_api.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProcessingService {

    private final DataApiClient dataApiClient;
    private final UserRepository userRepository;
    private final ProcessingLogRepository processingLogRepository;

    public ProcessingService(
            DataApiClient dataApiClient,
            UserRepository userRepository,
            ProcessingLogRepository processingLogRepository) {
        this.dataApiClient = dataApiClient;
        this.userRepository = userRepository;
        this.processingLogRepository = processingLogRepository;
    }

    public String process(String text, String email) {
        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        String result = dataApiClient.transform(text);

        ProcessingLog log = new ProcessingLog(
                user.getId(),
                text,
                result
        );

        processingLogRepository.save(log);

        return result;
    }
}
