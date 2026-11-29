package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.*;
import com.nibm.mothercare.service.MotherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

/**
 * REST controller for Pregnant Mother use-cases.
 * All endpoints under /api/mothers
 */
@RestController
@RequestMapping("/api/mothers")
public class MotherProfileController {

    private final MotherService motherService;
    private final com.nibm.mothercare.service.MotherRegistrationService motherRegistrationService;

    public MotherProfileController(
            MotherService motherService,
            com.nibm.mothercare.service.MotherRegistrationService motherRegistrationService) {
        this.motherService = motherService;
        this.motherRegistrationService = motherRegistrationService;
    }

    // ===================== REGISTRATION =====================

    /** POST /api/mothers/register */
    @PostMapping("/register")
    public ResponseEntity<?> registerMother(@RequestBody Map<String, String> body) {
        try {
            PregnantMother mother = motherRegistrationService.registerMother(
                    body.get("name"),
                    body.get("email"),
                    body.get("password"),
                    body.get("phone"),
                    body.get("address"),
                    body.get("dateOfBirth"));
            return ResponseEntity.ok(mother);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // ===================== UPDATE WATER INTAKE =====================

    @PutMapping("/{pregnancyId}/water-intake")
    public ResponseEntity<?> updateWaterIntake(
            @PathVariable int pregnancyId,
            @RequestParam Double amount
    ) {

        try {

            HealthRecord record =
                    motherService.updateWaterIntake(
                            pregnancyId,
                            amount
                    );

            return ResponseEntity.ok(record);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "message",
                            "Unable to update water intake"
                    ));
        }
    }

    // ===================== DASHBOARD =====================

    /** GET /api/mothers/{id}/dashboard */
    @GetMapping("/{id}/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getDashboard(id));
    }

    /** GET /api/mothers/dashboard?user_id={id} */
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardByQuery(
            @RequestParam(value = "user_id", required = false) Integer userId) {
        int id = userId != null ? userId : 1;
        return ResponseEntity.ok(motherService.getDashboard(id));
    }

    /** GET /api/mothers/{id}/profile */
    @GetMapping("/{id}/profile")
    public ResponseEntity<?> getProfile(@PathVariable int id) {
        return motherService.getProfile(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** PUT /api/mothers/{id}/profile - JSON body */
    @PutMapping("/{id}/profile")
    public ResponseEntity<PregnantMother> updateProfile(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(motherService.updateProfile(
                id,
                body.get("phone"),
                body.get("address"),
                body.get("name"),
                body.get("dateOfBirth")));
    }

    // ===================== PREGNANCY =====================

    /** GET /api/mothers/{id}/pregnancy */
    @GetMapping("/{id}/pregnancy")
    public ResponseEntity<?> getPregnancy(@PathVariable int id) {
        return motherService.getPregnancy(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/mothers/{id}/pregnancy */
    @PostMapping("/{id}/pregnancy")
    public ResponseEntity<Pregnancy> startPregnancy(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(motherService.startPregnancy(
                id,
                body.get("startDate"),
                body.get("dueDate")));
    }

    // ===================== DELIVERY INFORMATION =====================

    @GetMapping("/{id}/delivery")
    public ResponseEntity<Map<String, Object>> getDeliveryInfo(
            @PathVariable int id) {

        return ResponseEntity.ok(
                motherService.getDeliveryInfo(id)
        );
    }

    // ===================== HEALTH RECORDS =====================

    /** GET /api/mothers/{pregnancyId}/health-records */
    @GetMapping("/{pregnancyId}/health-records")
    public ResponseEntity<List<HealthRecord>> getHealthRecords(@PathVariable int pregnancyId) {
        return ResponseEntity.ok(motherService.getHealthRecords(pregnancyId));
    }

    /** POST /api/mothers/{pregnancyId}/health-records */
    @PostMapping("/{pregnancyId}/health-records")
    public ResponseEntity<HealthRecord> addHealthRecord(
            @PathVariable int pregnancyId,
            @RequestBody Map<String, Object> body) {
        Double weight = body.get("weight") != null ? ((Number) body.get("weight")).doubleValue() : null;
        Double bloodSugar = body.get("bloodSugar") != null ? ((Number) body.get("bloodSugar")).doubleValue() : null;
        Double waterIntake = body.get("waterIntake") != null ? ((Number) body.get("waterIntake")).doubleValue() : null;
        return ResponseEntity.ok(motherService.addHealthRecord(
                pregnancyId, weight,
                (String) body.get("bloodPressure"),
                bloodSugar, waterIntake,
                (String) body.get("notes")));
    }

    // ===================== BABY GROWTH =====================

    /** GET /api/mothers/{pregnancyId}/baby-growth */
    @GetMapping("/{pregnancyId}/baby-growth")
    public ResponseEntity<List<BabyGrowth>> getBabyGrowth(@PathVariable int pregnancyId) {
        return ResponseEntity.ok(motherService.getBabyGrowth(pregnancyId));
    }

    /** POST /api/mothers/{pregnancyId}/baby-growth */
    @PostMapping("/{pregnancyId}/baby-growth")
    public ResponseEntity<BabyGrowth> addBabyGrowth(
            @PathVariable int pregnancyId,
            @RequestBody Map<String, Object> body) {
        int week = body.get("week") != null ? ((Number) body.get("week")).intValue() : 1;
        Double weight = body.get("weight") != null ? ((Number) body.get("weight")).doubleValue() : null;
        Double length = body.get("length") != null ? ((Number) body.get("length")).doubleValue() : null;
        return ResponseEntity.ok(motherService.addBabyGrowth(
                pregnancyId, week, weight, length, (String) body.get("notes")));
    }

    // ===================== APPOINTMENTS =====================

    /** GET /api/mothers/{id}/appointments */
    @GetMapping("/{id}/appointments")
    public ResponseEntity<List<Appointment>> getAppointments(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getAppointments(id));
    }

    /** POST /api/mothers/{id}/appointments - book appointment */
    @PostMapping("/{id}/appointments")
    public ResponseEntity<Appointment> bookAppointment(
            @PathVariable int id,
            @RequestBody(required = false) Map<String, Object> body,
            @RequestParam(value = "doctorId", required = false) Integer queryDoctorId,
            @RequestParam(value = "appointmentDate", required = false) String queryAppointmentDate,
            @RequestParam(value = "appointmentTime", required = false) String queryAppointmentTime,
            @RequestParam(value = "reason", required = false) String queryReason) {
        int doctorId = queryDoctorId != null ? queryDoctorId : 1;
        String date = queryAppointmentDate;
        String time = queryAppointmentTime;
        String reason = queryReason;
        if (body != null) {
            if (body.get("doctorId") != null) doctorId = ((Number) body.get("doctorId")).intValue();
            if (body.get("appointmentDate") != null) date = (String) body.get("appointmentDate");
            if (body.get("appointmentTime") != null) time = (String) body.get("appointmentTime");
            if (body.get("reason") != null) reason = (String) body.get("reason");
        }
        return ResponseEntity.ok(motherService.bookAppointment(id, doctorId, date, time, reason));
    }

    /** PUT /api/mothers/{id}/appointments/{apptId} - update appointment */
    @PutMapping("/{id}/appointments/{apptId}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable int id,
            @PathVariable int apptId,
            @RequestBody(required = false) Map<String, String> body,
            @RequestParam(value = "appointmentDate", required = false) String queryDate,
            @RequestParam(value = "appointmentTime", required = false) String queryTime,
            @RequestParam(value = "reason", required = false) String queryReason) {
        String date = queryDate;
        String time = queryTime;
        String reason = queryReason;
        if (body != null) {
            if (body.get("appointmentDate") != null) date = body.get("appointmentDate");
            if (body.get("appointmentTime") != null) time = body.get("appointmentTime");
            if (body.get("reason") != null) reason = body.get("reason");
        }
        return ResponseEntity.ok(motherService.updateAppointment(id, apptId, date, time, reason));
    }

    /** DELETE /api/mothers/{id}/appointments/{apptId} - cancel/delete appointment */
    @DeleteMapping("/{id}/appointments/{apptId}")
    public ResponseEntity<Void> cancelAppointment(
            @PathVariable int id,
            @PathVariable int apptId) {
        motherService.cancelAppointment(id, apptId);
        return ResponseEntity.noContent().build();
    }

    // ===================== DIAGNOSES & PRESCRIPTIONS =====================

    /** GET /api/mothers/{id}/diagnoses */
    @GetMapping("/{id}/diagnoses")
    public ResponseEntity<List<Diagnosis>> getDiagnoses(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getDiagnosesByMother(id));
    }

    /** GET /api/mothers/{diagnosisId}/prescriptions */
    @GetMapping("/{diagnosisId}/prescriptions")
    public ResponseEntity<List<Prescription>> getPrescriptions(@PathVariable int diagnosisId) {
        return ResponseEntity.ok(motherService.getPrescriptionsByDiagnosis(diagnosisId));
    }

    // ===================== MEDICAL REPORTS =====================

    /** GET /api/mothers/{id}/medical-reports */
    @GetMapping("/{id}/medical-reports")
    public ResponseEntity<List<MedicalReport>> getMedicalReports(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getMedicalReports(id));
    }

    // ===================== REMINDERS =====================

    /** GET /api/mothers/{id}/reminders */
    @GetMapping("/{id}/reminders")
    public ResponseEntity<List<Reminder>> getReminders(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getReminders(id));
    }

    /** POST /api/mothers/{id}/reminders */
    @PostMapping("/{id}/reminders")
    public ResponseEntity<Reminder> addReminder(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {
        Integer prescriptionId = body.get("prescriptionId") != null
                ? ((Number) body.get("prescriptionId")).intValue() : null;
        return ResponseEntity.ok(motherService.addReminder(
                id, prescriptionId,
                (String) body.get("type"),
                (String) body.get("reminderDate"),
                (String) body.get("reminderTime")));
    }

    /** PUT /api/mothers/{id}/reminders/{reminderId}/status */
    @PutMapping("/{id}/reminders/{reminderId}/status")
    public ResponseEntity<Reminder> updateReminderStatus(
            @PathVariable int id,
            @PathVariable int reminderId,
            @RequestParam String status) {
        return ResponseEntity.ok(motherService.updateReminderStatus(reminderId, status));
    }

    // ===================== VACCINATIONS =====================

    /** GET /api/mothers/{id}/vaccinations */
    @GetMapping("/{id}/vaccinations")
    public ResponseEntity<List<Vaccination>> getVaccinations(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getVaccinations(id));
    }

    /** POST /api/mothers/{id}/vaccinations */
    @PostMapping("/{id}/vaccinations")
    public ResponseEntity<Vaccination> addVaccination(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(motherService.addVaccination(
                id,
                (String) body.get("vaccineName"),
                (String) body.get("vaccinationDate"),
                (String) body.get("nextDate"),
                (String) body.get("status")));
    }

    /** PUT /api/mothers/{id}/vaccinations/{vaccinationId} */
    @PutMapping("/{id}/vaccinations/{vaccinationId}")
    public ResponseEntity<Vaccination> updateVaccination(
            @PathVariable int id,
            @PathVariable int vaccinationId,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(motherService.updateVaccination(
                vaccinationId,
                body.get("status"),
                body.get("nextDate")));
    }

    // ===================== NOTIFICATIONS =====================

    /** GET /api/mothers/{id}/notifications */
    @GetMapping("/{id}/notifications")
    public ResponseEntity<List<Notification>> getNotifications(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getNotifications(id));
    }

    /** PUT /api/mothers/{id}/notifications/{notificationId}/read */
    @PutMapping("/{id}/notifications/{notificationId}/read")
    public ResponseEntity<Notification> markNotificationRead(
            @PathVariable int id,
            @PathVariable int notificationId) {
        return ResponseEntity.ok(motherService.markNotificationRead(notificationId));
    }

    // ===================== FEEDBACK =====================

    /** GET /api/mothers/{id}/feedback */
    @GetMapping("/{id}/feedback")
    public ResponseEntity<List<Feedback>> getFeedback(@PathVariable int id) {
        return ResponseEntity.ok(motherService.getFeedbackByMother(id));
    }

    /** POST /api/mothers/{id}/feedback */
    @PostMapping("/{id}/feedback")
    public ResponseEntity<Feedback> submitFeedback(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {
        Integer rating = body.get("rating") != null ? ((Number) body.get("rating")).intValue() : null;
        return ResponseEntity.ok(motherService.submitFeedback(
                id, rating, (String) body.get("message")));
    }

    // ===================== CONTENT =====================

    /** GET /api/mothers/nutrition */
    @GetMapping("/nutrition")
    public ResponseEntity<List<NutritionGuide>> getNutritionGuides() {
        return ResponseEntity.ok(motherService.getNutritionGuides());
    }

    /** GET /api/mothers/exercise */
    @GetMapping("/exercise")
    public ResponseEntity<List<ExercisePlan>> getExercisePlans() {
        return ResponseEntity.ok(motherService.getExercisePlans());
    }

    // ===================== DOCTORS =====================

    /** GET /api/mothers/doctors - list of all doctors (for appointment booking) */
    @GetMapping("/doctors")
    public ResponseEntity<List<Doctor>> getDoctors() {
        return ResponseEntity.ok(motherService.getAllDoctors());
    }
}
