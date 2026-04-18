package com.incidents.authservice.controller;

import com.incidents.authservice.service.TokenService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/auth")
public class AuthController {
    private final TokenService tokenService;
    public AuthController(TokenService tokenService) { this.tokenService = tokenService; }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String userId = body.getOrDefault("userId", "anonymous");
        String token = tokenService.createToken(userId);
        return Map.of("token", token, "userId", userId);
    }

    @GetMapping("/validate")
    public ResponseEntity<Map<String, String>> validate(@RequestHeader(value = "Authorization", required = false) String auth) {
        if (auth == null || !auth.startsWith("Bearer ")) {
            return ResponseEntity.status(401).body(Map.of("error", "Missing or invalid Authorization header"));
        }
        String token = auth.substring(7);
        String userId = tokenService.validateToken(token);
        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid or expired token"));
        }
        return ResponseEntity.ok(Map.of("userId", userId, "valid", "true"));
    }

    @PostMapping("/logout")
    public Map<String, String> logout(@RequestHeader("Authorization") String auth) {
        String token = auth.substring(7);
        tokenService.revokeToken(token);
        return Map.of("status", "logged out");
    }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("status", "UP", "service", "auth-service"); }
}
