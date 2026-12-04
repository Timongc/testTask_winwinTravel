package com.example.auth_api.service;

import com.example.auth_api.client.DataApiClient;
import org.springframework.stereotype.Service;

@Service
public class ProcessingService {

    private final DataApiClient dataApiClient;

    public ProcessingService(DataApiClient dataApiClient) {
        this.dataApiClient = dataApiClient;
    }

    public String process(String text) {
        return dataApiClient.transform(text);
    }
}
