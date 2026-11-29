package com.nibm.mothercare.repository;

import com.nibm.mothercare.entity.HealthRecord;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HealthRecordRepository
        extends JpaRepository<HealthRecord, Integer> {

    List<HealthRecord> findByPregnancyId(Integer pregnancyId);

    Optional<HealthRecord>
    findFirstByPregnancyIdAndRecordDateOrderByHealthIdDesc(
            Integer pregnancyId,
            String recordDate
    );

    Optional<HealthRecord>
    findFirstByPregnancyIdOrderByRecordDateDescHealthIdDesc(
            Integer pregnancyId
    );
}