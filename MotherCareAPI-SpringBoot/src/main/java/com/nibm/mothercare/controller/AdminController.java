package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.*;
import com.nibm.mothercare.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ===================== USERS =====================

    /** GET /api/admin/users?role=DOCTOR */
    @GetMapping("/users")
    public ResponseEntity<?> getUsers(@RequestParam(required = false) String role) {
        if (role != null && !role.isBlank()) {
            return ResponseEntity.ok(adminService.getUsersByRole(role));
        }
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    /** GET /api/admin/users/{id} */
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable int id) {
        return adminService.getUserById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** PUT /api/admin/users/{id} */
    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(adminService.updateUser(
                id,
                body.get("name"),
                body.get("phone"),
                body.get("address"),
                body.get("dateOfBirth")));
    }

    /** DELETE /api/admin/users/{id} */
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        adminService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== DOCTORS / MIDWIVES =====================

    /** GET /api/admin/doctors */
    @GetMapping("/doctors")
    public ResponseEntity<List<Doctor>> getDoctors() {
        return ResponseEntity.ok(adminService.getAllDoctors());
    }

    /** GET /api/admin/midwives */
    @GetMapping("/midwives")
    public ResponseEntity<List<Midwife>> getMidwives() {
        return ResponseEntity.ok(adminService.getAllMidwives());
    }

    // ===================== APPOINTMENTS =====================

    /** GET /api/admin/appointments */
    @GetMapping("/appointments")
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(adminService.getAllAppointments());
    }

    // ===================== ARTICLES =====================

    /** GET /api/admin/articles */
    @GetMapping("/articles")
    public ResponseEntity<List<Article>> getArticles() {
        return ResponseEntity.ok(adminService.getAllArticles());
    }

    /** POST /api/admin/articles */
    @PostMapping("/articles")
    public ResponseEntity<Article> createArticle(@RequestBody Map<String, Object> body) {
        int adminId = ((Number) body.get("adminId")).intValue();
        return ResponseEntity.ok(adminService.createArticle(
                adminId,
                (String) body.get("title"),
                (String) body.get("content"),
                (String) body.get("imageUrl")));
    }

    /** PUT /api/admin/articles/{id} */
    @PutMapping("/articles/{id}")
    public ResponseEntity<Article> updateArticle(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(adminService.updateArticle(
                id,
                body.get("title"),
                body.get("content"),
                body.get("imageUrl")));
    }

    /** DELETE /api/admin/articles/{id} */
    @DeleteMapping("/articles/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable int id) {
        adminService.deleteArticle(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== EXERCISE PLANS =====================

    /** GET /api/admin/exercise */
    @GetMapping("/exercise")
    public ResponseEntity<List<ExercisePlan>> getExercisePlans() {
        return ResponseEntity.ok(adminService.getAllExercisePlans());
    }

    /** POST /api/admin/exercise */
    @PostMapping("/exercise")
    public ResponseEntity<ExercisePlan> createExercisePlan(@RequestBody Map<String, Object> body) {
        int adminId = ((Number) body.get("adminId")).intValue();
        return ResponseEntity.ok(adminService.createExercisePlan(
                adminId,
                (String) body.get("title"),
                (String) body.get("description"),
                (String) body.get("imageUrl")));
    }

    /** PUT /api/admin/exercise/{id} */
    @PutMapping("/exercise/{id}")
    public ResponseEntity<ExercisePlan> updateExercisePlan(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(adminService.updateExercisePlan(
                id,
                body.get("title"),
                body.get("description"),
                body.get("imageUrl")));
    }

    /** DELETE /api/admin/exercise/{id} */
    @DeleteMapping("/exercise/{id}")
    public ResponseEntity<Void> deleteExercisePlan(@PathVariable int id) {
        adminService.deleteExercisePlan(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== NUTRITION GUIDES =====================

    /** GET /api/admin/nutrition */
    @GetMapping("/nutrition")
    public ResponseEntity<List<NutritionGuide>> getNutritionGuides() {
        return ResponseEntity.ok(adminService.getAllNutritionGuides());
    }

    /** POST /api/admin/nutrition */
    @PostMapping("/nutrition")
    public ResponseEntity<NutritionGuide> createNutritionGuide(@RequestBody Map<String, Object> body) {
        int adminId = ((Number) body.get("adminId")).intValue();
        return ResponseEntity.ok(adminService.createNutritionGuide(
                adminId,
                (String) body.get("title"),
                (String) body.get("description"),
                (String) body.get("imageUrl")));
    }

    /** PUT /api/admin/nutrition/{id} */
    @PutMapping("/nutrition/{id}")
    public ResponseEntity<NutritionGuide> updateNutritionGuide(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(adminService.updateNutritionGuide(
                id,
                body.get("title"),
                body.get("description"),
                body.get("imageUrl")));
    }

    /** DELETE /api/admin/nutrition/{id} */
    @DeleteMapping("/nutrition/{id}")
    public ResponseEntity<Void> deleteNutritionGuide(@PathVariable int id) {
        adminService.deleteNutritionGuide(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== NOTIFICATIONS =====================

    /** GET /api/admin/notifications */
    @GetMapping("/notifications")
    public ResponseEntity<List<Notification>> getNotifications() {
        return ResponseEntity.ok(adminService.getAllNotifications());
    }

    /** POST /api/admin/notifications */
    @PostMapping("/notifications")
    public ResponseEntity<Notification> sendNotification(@RequestBody Map<String, Object> body) {
        int motherId = ((Number) body.get("motherId")).intValue();
        String type = body.get("type") != null ? (String) body.get("type") : "GENERAL";
        return ResponseEntity.ok(adminService.sendNotification(
                motherId,
                (String) body.get("title"),
                (String) body.get("message"),
                type));
    }

    // ===================== FEEDBACK =====================

    /** GET /api/admin/feedback */
    @GetMapping("/feedback")
    public ResponseEntity<List<Feedback>> getFeedback() {
        return ResponseEntity.ok(adminService.getAllFeedback());
    }

    // ===================== MIDWIFE ASSIGNMENTS =====================

    /** POST /api/admin/assignments - assign midwife to mother */
    @PostMapping("/assignments")
    public ResponseEntity<MotherAssignment> assignMidwife(@RequestBody Map<String, Object> body) {
        int midwifeId = ((Number) body.get("midwifeId")).intValue();
        int motherId = ((Number) body.get("motherId")).intValue();
        return ResponseEntity.ok(adminService.assignMidwifeToMother(midwifeId, motherId));
    }

    /** GET /api/admin/assignments */
    @GetMapping("/assignments")
    public ResponseEntity<List<MotherAssignment>> getAllAssignments() {
        return ResponseEntity.ok(adminService.getAllAssignments());
    }

    // ===================== SYSTEM REPORTS =====================

    /** GET /api/admin/reports */
    @GetMapping("/reports")
    public ResponseEntity<Map<String, Object>> getSystemReport() {
        return ResponseEntity.ok(adminService.getSystemReport());
    }
}
