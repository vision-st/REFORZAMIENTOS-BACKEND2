package com.duoc.bibliotecawebjwtdemo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;

@Service
public class BackendGatewayService {

    private final RestClient restClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public BackendGatewayService(@Value("${backend.demo.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public GatewayResponse consultarLibros(String category) {
        String path = (category == null || category.isBlank())
                ? "/api/books"
                : "/api/books?category=" + category;

        return ejecutarGet(path, null, "Sin cabecera Authorization");
    }

    public GatewayResponse hacerLogin(String username, String password) {
        String payload = buildLoginPayload(username, password);
        RequestTrace requestTrace = new RequestTrace(
                "POST",
                "/auth/login",
                "Content-Type: application/json",
                payload
        );

        try {
            String body = restClient.post()
                    .uri("/auth/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .body(String.class);

            return new GatewayResponse(200, body, false, requestTrace, extractToken(body));
        } catch (HttpStatusCodeException ex) {
            return new GatewayResponse(ex.getStatusCode().value(), safeBody(ex), true, requestTrace, null);
        } catch (Exception ex) {
            return new GatewayResponse(500,
                    "No fue posible conectar con el backend: " + ex.getMessage(),
                    true,
                    requestTrace,
                    null);
        }
    }

    public GatewayResponse consultarPrestamosActivos(String token) {
        return ejecutarGet("/api/loans/active", bearerHeader(token), maskedBearer(token));
    }

    private GatewayResponse ejecutarGet(String path, String authorizationHeader, String authorizationPreview) {
        RequestTrace trace = new RequestTrace("GET", path, authorizationPreview, null);

        try {
            String body = restClient.get()
                    .uri(path)
                    .headers(headers -> applyAuthorization(headers, authorizationHeader))
                    .retrieve()
                    .body(String.class);

            return new GatewayResponse(200, body, false, trace, null);
        } catch (HttpStatusCodeException ex) {
            return new GatewayResponse(ex.getStatusCode().value(), safeBody(ex), true, trace, null);
        } catch (Exception ex) {
            return new GatewayResponse(500,
                    "No fue posible conectar con el backend: " + ex.getMessage(),
                    true,
                    trace,
                    null);
        }
    }

    private void applyAuthorization(HttpHeaders headers, String authorizationHeader) {
        if (authorizationHeader != null && !authorizationHeader.isBlank()) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }

    private String buildLoginPayload(String username, String password) {
        String safeUsername = escapeJson(username);
        String safePassword = escapeJson(password);
        return String.format("{\"username\":\"%s\",\"password\":\"%s\"}", safeUsername, safePassword);
    }

    private String bearerHeader(String token) {
        return token == null || token.isBlank() ? null : "Bearer " + token;
    }

    private String maskedBearer(String token) {
        if (token == null || token.isBlank()) {
            return "Sin cabecera Authorization";
        }

        return "Authorization: Bearer " + token.substring(0, Math.min(18, token.length())) + "...";
    }

    private String extractToken(String body) throws Exception {
        JsonNode json = objectMapper.readTree(body);
        JsonNode tokenNode = json.get("token");
        return tokenNode == null ? null : tokenNode.asText();
    }

    private String safeBody(HttpStatusCodeException ex) {
        String body = ex.getResponseBodyAsString();
        return body != null && !body.isBlank()
                ? body
                : "El backend respondió con estado " + ex.getStatusCode().value() + ".";
    }

    private String escapeJson(String value) {
        return value == null ? "" : value.replace("\"", "\\\"");
    }

    public record GatewayResponse(int status, String body, boolean error, RequestTrace requestTrace, String extractedToken) {
    }

    public record RequestTrace(String method, String path, String authorizationPreview, String requestBody) {
    }
}
