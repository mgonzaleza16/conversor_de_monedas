package com.finance.exchange.service;

import com.finance.exchange.config.Settings;
import com.finance.exchange.model.ApiResponse;
import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiHandler {
    private final String apiKey;
    private final String apiUrl;
    private final HttpClient client;
    private final Gson gson;

    public ApiHandler(Settings settings) {
        this.apiKey = settings.getProperty("api.key");
        this.apiUrl = settings.getProperty("api.url");
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public ApiResponse fetchExchangeRate(String baseCode, String targetCode) {
        String address = String.format("%s%s/pair/%s/%s", apiUrl, apiKey, baseCode, targetCode);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(address))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return gson.fromJson(response.body(), ApiResponse.class);
        } catch (Exception e) {
            System.err.println("Error contacting the API: " + e.getLocalizedMessage());
            return null;
        }
    }
}