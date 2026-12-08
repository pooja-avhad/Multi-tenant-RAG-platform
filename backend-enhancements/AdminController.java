package com.loiane.spring_rag;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {

        this.adminService = adminService;
    }

    // Get Dashboard Statistics

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardDto> getDashboard() {

        return ResponseEntity.ok(
                adminService.getDashboardStatistics()
        );
    }

    // Get All Registered Users

    @GetMapping("/users")
    public ResponseEntity<List<AdminUserDto>> getAllUsers() {

        return ResponseEntity.ok(
                adminService.getAllUsers()
        );
    }

    // Get Specific User Details

    @GetMapping("/users/{userId}")
    public ResponseEntity<AdminUserDto> getUserById(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                adminService.getUserById(userId)
        );
    }

    // Enable or Disable User Account

    @PatchMapping("/users/{userId}/status")
    public ResponseEntity<AdminUserDto> updateUserStatus(

            @PathVariable Long userId,

            @RequestBody UpdateStatusRequest request,

            @AuthenticationPrincipal Jwt jwt) {

        if (request == null || request.enabled() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account status is required"
            );
        }

        Long adminId = Long.valueOf(jwt.getSubject());

        AdminUserDto updatedUser =
                adminService.updateUserStatus(
                        userId,
                        request.enabled(),
                        adminId
                );

        return ResponseEntity.ok(updatedUser);
    }

    // Request DTO

    public record UpdateStatusRequest(
            Boolean enabled
    ) {
    }

    // Handle API Errors

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleError(
            ResponseStatusException exception) {

        return ResponseEntity
                .status(exception.getStatusCode())
                .body(Map.of(
                        "message",
                        exception.getReason() != null
                                ? exception.getReason()
                                : "Request failed"
                ));
    }
}