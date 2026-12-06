/// @(#)OllamaClient.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;

import com.uwe_hennig.ai.request.JavaSourcePromptBuilder;
import com.uwe_hennig.ai.request.JsonRequest;
import com.uwe_hennig.ai.request.SystemReviewPrompt;
import com.uwe_hennig.ai.system.OllamaConnectionConfig;
import com.uwe_hennig.ai.system.OllamaModelConfig;
import com.uwe_hennig.ai.system.OllamaRequestConfig;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/// OllamaClient
///
/// @author Uwe Hennig
public class OllamaClient {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final OllamaConnectionConfig connectionConfig;
    private final OllamaModelConfig      modelConfig;
    private final OllamaRequestConfig    requestConfig;
    private final HttpClient             httpClient;

    public OllamaClient(OllamaConnectionConfig connectionConfig, OllamaModelConfig modelConfig, OllamaRequestConfig requestConfig) {
        this.connectionConfig = Objects.requireNonNull(connectionConfig, "connectionConfig must not be null");
        this.modelConfig      = Objects.requireNonNull(modelConfig, "modelConfig must not be null");
        this.requestConfig    = Objects.requireNonNull(requestConfig, "requestConfig must not be null");

        this.httpClient = HttpClient.newBuilder()
            .connectTimeout(connectionConfig.connectTimeout())
            .build();
    }

    public String send(SystemReviewPrompt system, Path path) throws IOException, InterruptedException {
        if (path == null) {
            throw new IllegalArgumentException("path must not be null");
        }
        String fileSource = JavaSourcePromptBuilder.fromFile(path);
        return send(system, fileSource);
    }

    public String send(SystemReviewPrompt system, String fileSource) throws IOException, InterruptedException {
        Objects.requireNonNull(system, "system must not be null");
        Objects.requireNonNull(fileSource, "fileSource must not be null");

        JsonRequest jsonRequest = new JsonRequest(modelConfig, requestConfig);

        String content = jsonRequest.generate(system.systemPrompt(), fileSource);

        HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create(connectionConfig.url()))
            .timeout(connectionConfig.readTimeout())
            .header("Content-Type", "application/json; charset=utf-8")
            .POST(HttpRequest.BodyPublishers.ofString(content, StandardCharsets.UTF_8))
            .build();

        HttpResponse<String> response = httpClient.send(
            httpRequest,
            HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)
        );

        if (!isSuccessfulResponse(response)) {
            throw new IOException("Ollama HTTP " + response.statusCode() + ": " + response.body());
        }

        return parseResponse(response.body());
    }

    private static String parseResponse(String responseBody) {
        try {
            JsonNode rootNode = MAPPER.readTree(responseBody);
            return rootNode.path("response").asString();
        } catch (Exception e) {
            return responseBody;
        }
    }

    private static boolean isSuccessfulResponse(HttpResponse<String> response) {
        return response.statusCode() == 200;
    }
}
