package com.example.auth_api.controller;

import com.example.auth_api.dto.ProcessingLogResponse;
import com.example.auth_api.dto.ProcessingRequest;
import com.example.auth_api.dto.ProcessingResponse;
import com.example.auth_api.service.ProcessingService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProcessingController {

    private final ProcessingService processingService;

    public ProcessingController(ProcessingService processingService) {
        this.processingService = processingService;
    }

    @PostMapping("/process")
    public ProcessingResponse response(
            @Valid @RequestBody ProcessingRequest request,
            Authentication authentication
            ) {
        String result = processingService.process(
                request.text(),
                authentication.getName());

        return new ProcessingResponse(result);
    }

    @GetMapping("/process/history")
    public List<ProcessingLogResponse> getHistory(Authentication authentication) {
        System.out.println("HISTORY ENDPOINT REACHED: " + authentication.getName());

        return processingService.getHistory(authentication.getName());
    }
}
