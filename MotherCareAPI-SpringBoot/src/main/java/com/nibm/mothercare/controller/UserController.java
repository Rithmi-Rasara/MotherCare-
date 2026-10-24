package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.User;
import com.nibm.mothercare.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller for general user profile management.
 * Endpoints under /api/users
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /** GET /api/users/{id} - get user profile */
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable int id) {
        return userService.getUserById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** PUT /api/users/{id} - update user profile */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(userService.updateUser(
                id,
                body.get("name"),
                body.get("phone"),
                body.get("address"),
                body.get("dateOfBirth")));
    }

    /** PUT /api/users/{id}/password - change password */
    @PutMapping("/{id}/password")
    public ResponseEntity<Map<String, Object>> changePassword(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        boolean changed = userService.changePassword(
                id,
                body.get("currentPassword"),
                body.get("newPassword"));

        if (changed) {
            return ResponseEntity.ok(Map.of("success", true, "message", "Password changed successfully"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Current password is incorrect"));
        }
    }
}
