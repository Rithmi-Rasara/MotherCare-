package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.*;
import com.nibm.mothercare.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // ===================== PATIENTS =====================

    /** GET /api/doctors/{id}/patients */
    @GetMapping("/{id}/patients")
    public ResponseEntity<List<Map<String, Object>>> getPatients(@PathVariable int id) {
        return ResponseEntity.ok(doctorService.getPatients(id));
    }

    // ===================== APPOINTMENTS =====================

    /** GET /api/doctors/{id}/appointments */
    @GetMapping("/{id}/appointments")
    public ResponseEntity<List<Appointment>> getAppointments(@PathVariable int id) {
        return ResponseEntity.ok(doctorService.getAppointments(id));
    }

    /** PUT /api/doctors/{id}/appointments/{apptId} - update appointment status */
    @PutMapping("/{id}/appointments/{apptId}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable int id,
            @PathVariable int apptId,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(doctorService.updateAppointmentStatus(apptId, body.get("status")));
    }

    // ===================== DIAGNOSES =====================

    /** POST /api/doctors/{id}/diagnose */
    @PostMapping("/{id}/diagnose")
    public ResponseEntity<Diagnosis> diagnose(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {
        int appointmentId = ((Number) body.get("appointmentId")).intValue();
        return ResponseEntity.ok(doctorService.diagnose(
                appointmentId, id,
                (String) body.get("diagnosis"),
                (String) body.get("notes")));
    }

    /** GET /api/doctors/{id}/diagnoses - view all diagnoses by this doctor */
    @GetMapping("/{id}/diagnoses")
    public ResponseEntity<List<Diagnosis>> getDiagnoses(@PathVariable int id) {
        return ResponseEntity.ok(doctorService.getDiagnosesByDoctor(id));
    }

    // ===================== PRESCRIPTIONS =====================

    /** POST /api/doctors/{id}/prescribe */
    @PostMapping("/{id}/prescribe")
    public ResponseEntity<Prescription> prescribe(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {
        int diagnosisId = ((Number) body.get("diagnosisId")).intValue();
        return ResponseEntity.ok(doctorService.prescribe(
                diagnosisId,
                (String) body.get("medicineName"),
                (String) body.get("dosage"),
                (String) body.get("frequency"),
                (String) body.get("duration")));
    }

    /** GET /api/doctors/{id}/diagnoses/{diagnosisId}/prescriptions */
    @GetMapping("/{id}/diagnoses/{diagnosisId}/prescriptions")
    public ResponseEntity<List<Prescription>> getPrescriptions(
            @PathVariable int id,
            @PathVariable int diagnosisId) {
        return ResponseEntity.ok(doctorService.getPrescriptionsByDiagnosis(diagnosisId));
    }

    // ===================== MEDICAL REPORTS =====================

    /** POST /api/doctors/{id}/reports - upload medical report */
    @PostMapping("/{id}/reports")
    public ResponseEntity<MedicalReport> uploadReport(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {
        int motherId = ((Number) body.get("motherId")).intValue();
        return ResponseEntity.ok(doctorService.uploadMedicalReport(
                id, motherId,
                (String) body.get("reportTitle"),
                (String) body.get("reportFile")));
    }

    /** GET /api/doctors/{id}/reports */
    @GetMapping("/{id}/reports")
    public ResponseEntity<List<MedicalReport>> getReports(@PathVariable int id) {
        return ResponseEntity.ok(doctorService.getReportsByDoctor(id));
    }

    // ===================== PATIENT HEALTH =====================

    /** GET /api/doctors/{id}/patients/{motherId}/health */
    @GetMapping("/{id}/patients/{motherId}/health")
    public ResponseEntity<List<HealthRecord>> getPatientHealth(
            @PathVariable int id,
            @PathVariable int motherId) {
        return ResponseEntity.ok(doctorService.getPatientHealthRecords(motherId));
    }
}
