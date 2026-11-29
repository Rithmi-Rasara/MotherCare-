package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.MedicalReport;
import com.nibm.mothercare.service.MedicalReportService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/medical-reports")
@CrossOrigin(origins = "*")
public class MedicalReportController {

    private final MedicalReportService service;

    public MedicalReportController(MedicalReportService service) {
        this.service = service;
    }

    // Doctor uploads a medical report
    @PostMapping(
            value = "/upload",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<?> uploadReport(

            @RequestParam("doctorId") Integer doctorId,
            @RequestParam("motherId") Integer motherId,
            @RequestParam("reportTitle") String reportTitle,
            @RequestParam("file") MultipartFile file

    ) {

        try {

            MedicalReport report = service.uploadReport(
                    doctorId,
                    motherId,
                    reportTitle,
                    file
            );

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(report);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));

        } catch (IOException e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "PDF upload failed"));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Unable to save medical report"));
        }
    }

    // Mother views her medical reports
    @GetMapping("/mother/{motherId}")
    public ResponseEntity<?> getMotherReports(
            @PathVariable Integer motherId) {

        try {

            List<MedicalReport> reports =
                    service.getMotherReports(motherId);

            return ResponseEntity.ok(reports);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Unable to load medical reports"));
        }
    }
}