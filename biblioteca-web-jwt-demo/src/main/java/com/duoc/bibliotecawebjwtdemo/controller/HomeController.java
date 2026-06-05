package com.duoc.bibliotecawebjwtdemo.controller;

import com.duoc.bibliotecawebjwtdemo.model.DemoRequest;
import com.duoc.bibliotecawebjwtdemo.service.BackendGatewayService;
import com.duoc.bibliotecawebjwtdemo.service.BackendGatewayService.GatewayResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    private final BackendGatewayService backendGatewayService;
    private final String backendUrl;

    public HomeController(BackendGatewayService backendGatewayService, @Value("${backend.demo.base-url}") String backendUrl) {
        this.backendGatewayService = backendGatewayService;
        this.backendUrl = backendUrl;
    }

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        loadBase(model, new DemoRequest());
        return "index";
    }

    @PostMapping("/books")
    public String books(@ModelAttribute DemoRequest request, Model model) {
        loadBase(model, request);
        showResult(model, backendGatewayService.consultarLibros(request.getCategory()), "Consulta de libros al backend");
        return "index";
    }

    @PostMapping("/auth/login")
    public String login(@ModelAttribute DemoRequest request, Model model) {
        loadBase(model, request);
        GatewayResponse response = backendGatewayService.hacerLogin(request.getUsername(), request.getPassword());
        if (response.extractedToken() != null && !response.extractedToken().isBlank()) {
            request.setToken(response.extractedToken());
            model.addAttribute("tokenGenerado", response.extractedToken());
        }
        showResult(model, response, "Solicitud de login para obtener JWT");
        return "index";
    }

    @PostMapping("/loans/active")
    public String activeLoans(@ModelAttribute DemoRequest request, Model model) {
        loadBase(model, request);
        showResult(model, backendGatewayService.consultarPrestamosActivos(request.getToken()), "Consulta de préstamos activos con Bearer token");
        return "index";
    }

    private void loadBase(Model model, DemoRequest request) { model.addAttribute("demoRequest", request); model.addAttribute("backendUrl", backendUrl); }
    private void showResult(Model model, GatewayResponse response, String action) {
        model.addAttribute("accion", action); model.addAttribute("status", response.status()); model.addAttribute("respuesta", response.body()); model.addAttribute("esError", response.error());
        model.addAttribute("requestMethod", response.requestTrace().method()); model.addAttribute("requestPath", response.requestTrace().path()); model.addAttribute("requestAuthorization", response.requestTrace().authorizationPreview()); model.addAttribute("requestBody", response.requestTrace().requestBody());
    }
}
