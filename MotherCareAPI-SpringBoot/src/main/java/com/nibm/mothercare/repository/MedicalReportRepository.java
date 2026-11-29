package com.nibm.mothercare.repository;

import com.nibm.mothercare.entity.MedicalReport;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalReportRepository
        extends JpaRepository<MedicalReport, Integer> {

    // Get reports by Mother ID
    List<MedicalReport> findByMotherId(Integer motherId);

    // Get reports by Mother ID - latest first
    List<MedicalReport> findByMotherIdOrderByReportIdDesc(Integer motherId);

    // Get reports uploaded by Doctor ID
    List<MedicalReport> findByDoctorId(Integer doctorId);

}