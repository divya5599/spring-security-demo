package com.example.springseciuritydemo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MeController {

    @GetMapping("/api/me")
    public Map<String, String> getCurrentUser(
            Authentication authentication) {

        return Map.of(
                "message", "Authentication successful",
                "email", authentication.getName()
        );
    }
}