package com.example.data_api.controller;

import com.example.data_api.dto.TransformRequest;
import com.example.data_api.dto.TransformResponse;
import com.example.data_api.service.TransformService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TransformController {

    private final TransformService transformService;

    public TransformController(TransformService transformService) {
        this.transformService = transformService;
    }

    @PostMapping("/transform")
    public TransformResponse transform(@Valid @RequestBody TransformRequest request) {
        String result = transformService.transform(request.text());

        return new TransformResponse(result);
    }
}
