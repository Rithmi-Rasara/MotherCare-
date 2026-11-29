package com.nibm.mothercare.controller;

import com.nibm.mothercare.dto.LoginRequest;
import com.nibm.mothercare.dto.LoginResponse;
import com.nibm.mothercare.entity.PregnantMother;
import com.nibm.mothercare.service.AuthService;
import com.nibm.mothercare.service.MotherRegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller handling authentication endpoints.
 *
 * POST /api/auth/login   - login for all roles
 * POST /api/auth/register - mother self-registration
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final MotherRegistrationService motherRegistrationService;

    public AuthController(AuthService authService, MotherRegistrationService motherRegistrationService) {
        this.authService = authService;
        this.motherRegistrationService = motherRegistrationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        if (!response.isSuccess()) {

            if ("Email and password are required"
                    .equals(response.getMessage())) {

                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(response);
            }

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }

        return ResponseEntity.ok(response);
    }

    /** POST /api/auth/register - self-registration for pregnant mothers */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        try {
            PregnantMother mother = motherRegistrationService.registerMother(
                    body.get("name"),
                    body.get("email"),
                    body.get("password"),
                    body.get("phone"),
                    body.get("address"),
                    body.get("dateOfBirth"));
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Registration successful",
                    "motherId", mother.getMotherId(),
                    "name", mother.getName() != null ? mother.getName() : ""));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("success", false, "message", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "message", "Registration failed"));
        }
    }
}
