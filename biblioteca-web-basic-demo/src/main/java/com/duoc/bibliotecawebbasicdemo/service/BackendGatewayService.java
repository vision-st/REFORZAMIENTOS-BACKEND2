package com.duoc.bibliotecawebbasicdemo.service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;

@Service
public class BackendGatewayService {

    private final RestClient restClient;

    public BackendGatewayService(@Value("${backend.demo.base-url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public GatewayResponse consultarLibros(String category) {
        String path = (category == null || category.isBlank()) ? "/api/books" : "/api/books?category=" + category;
        return ejecutarGet(path, null, "Sin cabecera Authorization");
    }

    public GatewayResponse consultarPrestamosActivos(String username, String password) {
        String authorizationHeader = basicAuthHeader(username, password);
        return ejecutarGet("/api/loans/active", authorizationHeader, maskedAuthorization(username, password));
    }

    private GatewayResponse ejecutarGet(String path, String authorizationHeader, String authorizationPreview) {
        RequestTrace trace = new RequestTrace("GET", path, authorizationPreview);
        try {
            String body = restClient.get().uri(path).headers(h -> applyAuthorization(h, authorizationHeader)).retrieve().body(String.class);
            return new GatewayResponse(200, body, false, trace);
        } catch (HttpStatusCodeException ex) {
            return new GatewayResponse(ex.getStatusCode().value(), safeBody(ex), true, trace);
        } catch (Exception ex) {
            return new GatewayResponse(500, "No fue posible conectar con el backend: " + ex.getMessage(), true, trace);
        }
    }

    private void applyAuthorization(HttpHeaders headers, String authorizationHeader) { if (authorizationHeader != null && !authorizationHeader.isBlank()) headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader); }
    private String basicAuthHeader(String username, String password) { String credentials = (username == null ? "" : username) + ":" + (password == null ? "" : password); return "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8)); }
    private String maskedAuthorization(String username, String password) { String safeUser = username == null || username.isBlank() ? "(vacío)" : username; int passLength = password == null ? 0 : password.length(); return "Authorization: Basic " + safeUser + ":" + "*".repeat(passLength); }
    private String safeBody(HttpStatusCodeException ex) { String body = ex.getResponseBodyAsString(); return body != null && !body.isBlank() ? body : "El backend respondió con estado " + ex.getStatusCode().value() + "."; }

    public record GatewayResponse(int status, String body, boolean error, RequestTrace requestTrace) {}
    public record RequestTrace(String method, String path, String authorizationPreview) {}
}
