package com.example.auth_api.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class DataApiClient {

    private final RestClient restClient;

    public DataApiClient(
            @Value("${data.api.url}") String dataApiUrl,
            @Value("${internal.token}") String internalToken
    ) {
        this.restClient = RestClient
                .builder()
                .baseUrl(dataApiUrl)
                .defaultHeader("X-Internal-Token", internalToken)
                .build();
    }

    public String transform(String text) {
        Map<?, ?> response = restClient.post()
                .uri("/api/transform")
                .body(Map.of("text", text))
                .retrieve()
                .body(Map.class);

        return (String) response.get("result");
    }
}
