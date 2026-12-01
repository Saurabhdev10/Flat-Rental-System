package com.rental.rentalbackend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleTestController {

    @GetMapping("/api/admin/ping")
    public Map<String, String> admin() { return Map.of("message", "Hello ADMIN"); }

    @GetMapping("/api/owner/ping")
    public Map<String, String> owner() { return Map.of("message", "Hello OWNER"); }

    @GetMapping("/api/tenant/ping")
    public Map<String, String> tenant() { return Map.of("message", "Hello TENANT"); }
}