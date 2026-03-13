package com.teorema.launcher.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.teorema.launcher.model.CheckResponse;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiService {

    private final String baseUrl;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public ApiService(String baseUrl) {
        this.baseUrl = baseUrl;
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    public CheckResponse check(String clientVersion, List<String> modules) throws IOException, InterruptedException {
        String modulesParam = String.join(",", modules);
        String url = baseUrl + "/api/v1/updater/check?clientVersion=" + clientVersion + "&modules=" + modulesParam;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        return objectMapper.readValue(response.body(), CheckResponse.class);
    }

    public void downloadModule(String fileId, String fileName, OutputStream outputStream) throws IOException, InterruptedException {
        String url = baseUrl + "/api/v1/updater/download/" + fileId + "?fileName=" + fileName;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<InputStream> response = httpClient.send(request, HttpResponse.BodyHandlers.ofInputStream());

        response.body().transferTo(outputStream);
    }
}