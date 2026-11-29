package com.nibm.mothercare.repository;

import com.nibm.mothercare.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    // Get appointments belonging to a mother
    List<Appointment> findByMotherId(Integer motherId);

    // Get appointments belonging to a doctor
    List<Appointment> findByDoctorId(Integer doctorId);

    // Get mother's appointments ordered by date and time
    List<Appointment> findByMotherIdOrderByAppointmentDateAscAppointmentTimeAsc(
            Integer motherId
    );

    // Find a specific appointment belonging to a mother
    Optional<Appointment> findByAppointmentIdAndMotherId(
            Integer appointmentId,
            Integer motherId
    );
}