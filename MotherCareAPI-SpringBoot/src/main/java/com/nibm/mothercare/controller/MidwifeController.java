package com.nibm.mothercare.controller;

import com.nibm.mothercare.dto.DashboardResponse;
import com.nibm.mothercare.entity.HomeVisit;
import com.nibm.mothercare.entity.MotherAssignment;
import com.nibm.mothercare.entity.Pregnancy;
import com.nibm.mothercare.service.MidwifePatientService;
import com.nibm.mothercare.service.MidwifeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controller handling all Midwife endpoints.
 * Consolidates dashboard + patient management under /api/midwife
 */
@RestController
@RequestMapping("/api/midwife")
public class MidwifeController {

    private final MidwifeService midwifeService;
    private final MidwifePatientService midwifePatientService;

    public MidwifeController(MidwifeService midwifeService, MidwifePatientService midwifePatientService) {
        this.midwifeService = midwifeService;
        this.midwifePatientService = midwifePatientService;
    }

    // ===================== DASHBOARD =====================

    /** GET /api/midwife/dashboard?user_id={id} */
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponse> getDashboard(
            @RequestParam(value = "user_id", required = false) Integer userId) {
        if (userId == null) {
            DashboardResponse err = new DashboardResponse();
            err.setSuccess(false);
            err.setMessage("user_id is required");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }
        DashboardResponse response = midwifeService.getDashboard(userId);
        return ResponseEntity.ok(response);
    }

    // ===================== PATIENTS =====================

    /** GET /api/midwife/patients?user_id={id} - view assigned mothers */
    @GetMapping("/patients")
    public ResponseEntity<List<Map<String, Object>>> getPatients(
            @RequestParam("user_id") int userId) {
        return ResponseEntity.ok(midwifePatientService.getAssignedMothers(userId));
    }

    // ===================== PREGNANCY =====================

    /** GET /api/midwife/pregnancy?mother_id={id} - get pregnancy for a mother */
    @GetMapping("/pregnancy")
    public ResponseEntity<?> getPregnancy(@RequestParam("mother_id") int motherId) {
        return midwifePatientService.getPregnancyByMotherId(motherId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** PUT /api/midwife/pregnancy/{pregnancyId} - update pregnancy progress */
    @PutMapping("/pregnancy/{pregnancyId}")
    public ResponseEntity<Pregnancy> updatePregnancy(
            @PathVariable int pregnancyId,
            @RequestBody(required = false) Map<String, Object> body,
            @RequestParam(value = "currentWeek", required = false) Integer queryCurrentWeek,
            @RequestParam(value = "status", required = false) String queryStatus) {
        Integer currentWeek = queryCurrentWeek;
        String status = queryStatus;
        if (body != null) {
            if (body.get("currentWeek") != null) {
                currentWeek = ((Number) body.get("currentWeek")).intValue();
            }
            if (body.get("status") != null) {
                status = (String) body.get("status");
            }
        }
        return ResponseEntity.ok(midwifePatientService.updatePregnancyProgress(pregnancyId, currentWeek, status));
    }

    // ===================== HOME VISITS =====================

    /** POST /api/midwife/visits - record a home visit */
    @PostMapping("/visits")
    public ResponseEntity<?> recordVisit(

            @RequestBody(required = false) Map<String, Object> body,

            @RequestParam(value = "assignmentId", required = false)
            Integer queryAssignmentId,

            @RequestParam(value = "visitDate", required = false)
            String queryVisitDate,

            @RequestParam(value = "observations", required = false)
            String queryObservations,

            @RequestParam(value = "advice", required = false)
            String queryAdvice,

            @RequestParam(value = "pregnancyProgress", required = false)
            String queryPregnancyProgress) {

        Integer assignmentId = queryAssignmentId;
        String visitDate = queryVisitDate;
        String observations = queryObservations;
        String advice = queryAdvice;
        String pregnancyProgress = queryPregnancyProgress;

        if (body != null) {

            if (body.get("assignmentId") != null) {
                assignmentId =
                        ((Number) body.get("assignmentId")).intValue();
            }

            if (body.get("visitDate") != null) {
                visitDate = String.valueOf(body.get("visitDate"));
            }

            if (body.get("observations") != null) {
                observations = String.valueOf(body.get("observations"));
            }

            if (body.get("advice") != null) {
                advice = String.valueOf(body.get("advice"));
            }

            if (body.get("pregnancyProgress") != null) {
                pregnancyProgress =
                        String.valueOf(body.get("pregnancyProgress"));
            }
        }

        if (assignmentId == null || assignmentId <= 0) {
            return ResponseEntity.badRequest()
                    .body("Valid assignmentId is required");
        }

        if (visitDate == null || visitDate.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Visit date and time are required");
        }

        HomeVisit savedVisit = midwifePatientService.recordHomeVisit(
                assignmentId,
                visitDate,
                observations,
                advice,
                pregnancyProgress
        );

        return ResponseEntity.ok(savedVisit);
    }

    // ===================== ASSIGNMENTS =====================

    /** POST /api/midwife/assign - assign a mother to this midwife */
    @PostMapping("/assign")
    public ResponseEntity<MotherAssignment> assignMother(@RequestBody Map<String, Object> body) {
        int midwifeId = ((Number) body.get("midwifeId")).intValue();
        int motherId = ((Number) body.get("motherId")).intValue();
        return ResponseEntity.ok(midwifePatientService.assignMother(midwifeId, motherId));
    }
}
