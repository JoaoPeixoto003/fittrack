package com.joaopeixoto.fittrack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
public class HelloController {

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/api/hello")
    public String hello() {
        return "Bem-vindo ao FitTrack!";
    }

}