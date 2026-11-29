package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.MedicalReport;
import com.nibm.mothercare.repository.MedicalReportRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class MedicalReportService {

    private final MedicalReportRepository repository;

    private final Path uploadDirectory =
            Paths.get("uploads", "medical-reports")
                    .toAbsolutePath()
                    .normalize();

    public MedicalReportService(MedicalReportRepository repository) {
        this.repository = repository;
    }

    // Upload PDF and save details in database
    public MedicalReport uploadReport(
            Integer doctorId,
            Integer motherId,
            String reportTitle,
            MultipartFile file) throws IOException {

        if (doctorId == null || doctorId <= 0 ||
                motherId == null || motherId <= 0) {
            throw new IllegalArgumentException("Invalid doctor or mother ID");
        }

        if (reportTitle == null || reportTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Report title is required");
        }

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a PDF file");
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                !originalName.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("Only PDF files are allowed");
        }

        if (file.getContentType() != null &&
                !file.getContentType().equalsIgnoreCase("application/pdf")) {
            throw new IllegalArgumentException("Invalid PDF content type");
        }

        Files.createDirectories(uploadDirectory);

        String fileName = UUID.randomUUID() + ".pdf";

        Path destination = uploadDirectory.resolve(fileName).normalize();

        if (!destination.startsWith(uploadDirectory)) {
            throw new SecurityException("Invalid file path");
        }

        Files.copy(file.getInputStream(), destination,
                StandardCopyOption.REPLACE_EXISTING);

        MedicalReport report = new MedicalReport();

        report.setDoctorId(doctorId);
        report.setMotherId(motherId);
        report.setReportTitle(reportTitle.trim());
        report.setReportFile(fileName);
        report.setUploadDate(LocalDate.now().toString());

        return repository.save(report);
    }

    // Get reports belonging to a mother
    public List<MedicalReport> getMotherReports(Integer motherId) {

        if (motherId == null || motherId <= 0) {
            throw new IllegalArgumentException("Invalid mother ID");
        }

        return repository.findByMotherIdOrderByReportIdDesc(motherId);
    }
}