package com.duoc.bibliotecabaseapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BibliotecaBaseApiIntegrationTests {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${local.server.port}")
    private int port;

    @Test
    void debeListarLibrosIniciales() throws Exception {
        HttpResponse<String> response = sendGet("/api/books");
        JsonNode body = objectMapper.readTree(response.body());

        assertEquals(200, response.statusCode());
        assertTrue(body.isArray());
        assertTrue(body.size() >= 5);
    }

    @Test
    void debeCrearPrestamoYMarcarLibroComoNoDisponible() throws Exception {
        String payload = """
                {
                  "bookId": 1,
                  "borrowerName": "Ana Torres"
                }
                """;

        HttpResponse<String> loanResponse = sendPost("/api/loans", payload);
        HttpResponse<String> bookResponse = sendGet("/api/books/1");
        JsonNode bookBody = objectMapper.readTree(bookResponse.body());

        assertEquals(201, loanResponse.statusCode());
        assertEquals(200, bookResponse.statusCode());
        assertFalse(bookBody.get("available").asBoolean());
    }

    @Test
    void debeDevolverPrestamoYMarcarLibroComoDisponible() throws Exception {
        String createPayload = """
                {
                  "bookId": 2,
                  "borrowerName": "Pedro Soto"
                }
                """;

        HttpResponse<String> createdLoan = sendPost("/api/loans", createPayload);
        Long loanId = objectMapper.readTree(createdLoan.body()).get("id").asLong();

        HttpResponse<String> returnResponse = sendPost("/api/loans/" + loanId + "/return", "");
        HttpResponse<String> bookResponse = sendGet("/api/books/2");
        JsonNode bookBody = objectMapper.readTree(bookResponse.body());

        assertEquals(200, returnResponse.statusCode());
        assertTrue(bookBody.get("available").asBoolean());
    }

    private HttpResponse<String> sendGet(String path) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl() + path))
                .GET()
                .build();
        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> sendPost(String path, String payload) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl() + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(payload))
                .build();
        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private String baseUrl() {
        return "http://localhost:" + port;
    }
}
