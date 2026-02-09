package com.oceanview.reservation.api;

import com.oceanview.reservation.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Very small login endpoint for demo purposes.
 * NOTE: This does not create a secure token/session for API usage.
 * It only returns success/failure.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthApiController {

    private final AuthService authService;

    public AuthApiController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String username = body.getOrDefault("username", "").trim();
        String password = body.getOrDefault("password", "");
        boolean ok = authService.authenticate(username, password);
        return ResponseEntity.ok(Map.of("success", ok));
    }
}
