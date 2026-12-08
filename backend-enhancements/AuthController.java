package com.loiane.spring_rag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;
    }

    // Registration Request

    public record RegisterRequest(
            String name,
            String email,
            String password
    ) {}

    // Login Request

    public record LoginRequest(
            String email,
            String password
    ) {}

    // User Registration API

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(
            @RequestBody RegisterRequest request) {

        Map<String, Object> response =
                authService.register(
                        request.name(),
                        request.email(),
                        request.password()
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // User Login API

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody LoginRequest request) {

        Map<String, Object> response =
                authService.login(
                        request.email(),
                        request.password()
                );

        return ResponseEntity.ok(response);
    }

    // Authentication Error Handling

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleError(
            ResponseStatusException exception) {

        return ResponseEntity
                .status(exception.getStatusCode())
                .body(Map.of(
                        "message",
                        exception.getReason() != null
                            ? exception.getReason()
                            : "Authentication failed"
                ));
    }
}