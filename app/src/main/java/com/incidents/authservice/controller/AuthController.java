package com.incidents.authservice.controller;

import com.incidents.authservice.service.EmailValidator;
import com.incidents.authservice.service.TokenService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/auth")
public class AuthController {
    private final TokenService tokenService;
    private final EmailValidator emailValidator;
    public AuthController(TokenService tokenService, EmailValidator emailValidator) {
        this.tokenService = tokenService;
        this.emailValidator = emailValidator;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> body) {
        String email = body.getOrDefault("email", "");
        // BUG: regex validation on user input → ReDoS
        if (!emailValidator.isValid(email)) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid email"));
        }
        String token = tokenService.createToken(email);
        return ResponseEntity.ok(Map.of("token", token, "email", email));
    }

    @GetMapping("/validate")
    public ResponseEntity<Map<String, String>> validate(@RequestHeader(value = "Authorization", required = false) String auth) {
        if (auth == null || !auth.startsWith("Bearer ")) return ResponseEntity.status(401).body(Map.of("error", "Missing token"));
        String userId = tokenService.validateToken(auth.substring(7));
        if (userId == null) return ResponseEntity.status(401).body(Map.of("error", "Invalid token"));
        return ResponseEntity.ok(Map.of("userId", userId, "valid", "true"));
    }

    @PostMapping("/logout")
    public Map<String, String> logout(@RequestHeader("Authorization") String auth) {
        tokenService.revokeToken(auth.substring(7));
        return Map.of("status", "logged out");
    }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("status", "UP", "service", "auth-service"); }
}
