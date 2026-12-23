package com.example.springseciuritydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AdminController {

    @GetMapping("/api/admin/test")
    public Map<String, String> adminTest() {
        return Map.of(
                "message", "Admin access successful"
        );
    }
}
