package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.Appointment;
import com.nibm.mothercare.entity.Doctor;
import com.nibm.mothercare.repository.AppointmentRepository;
import com.nibm.mothercare.repository.DoctorRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository
    ) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    // ================= GET DOCTORS =================

    public List<Map<String, Object>> getDoctors() {

        List<Map<String, Object>> result = new ArrayList<>();

        List<Doctor> doctors = doctorRepository.findAll();

        for (Doctor doctor : doctors) {

            Map<String, Object> data = new HashMap<>();

            data.put("doctorId", doctor.getDoctorId());
            data.put("name", doctor.getName());
            data.put("email", doctor.getEmail());
            data.put("phone", doctor.getPhone());
            data.put("specialization", doctor.getSpecialization());

            result.add(data);
        }

        return result;
    }

    // ================= BOOK APPOINTMENT =================

    public Appointment bookAppointment(
            int motherId,
            int doctorId,
            String date,
            String time,
            String reason
    ) {

        if (motherId <= 0 || doctorId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid mother or doctor ID."
            );
        }

        if (date == null || date.trim().isEmpty()
                || time == null || time.trim().isEmpty()
                || reason == null || reason.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Date, time and reason are required."
            );
        }

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Doctor not found."
                        )
                );

        Appointment appointment = new Appointment();

        appointment.setMotherId(motherId);
        appointment.setDoctorId(doctor.getDoctorId());
        appointment.setAppointmentDate(date);
        appointment.setAppointmentTime(time);
        appointment.setReason(reason);
        appointment.setStatus("PENDING");

        return appointmentRepository.save(appointment);
    }

    // ================= GET MOTHER APPOINTMENTS =================

    public List<Map<String, Object>> getAppointments(int motherId) {

        List<Appointment> appointments =
                appointmentRepository
                        .findByMotherIdOrderByAppointmentDateAscAppointmentTimeAsc(
                                motherId
                        );

        List<Map<String, Object>> result = new ArrayList<>();

        for (Appointment appointment : appointments) {

            result.add(convertToResponse(appointment));
        }

        return result;
    }

    // ================= UPDATE APPOINTMENT =================

    @Transactional
    public Optional<Map<String, Object>> updateAppointment(
            int motherId,
            int appointmentId,
            String date,
            String time,
            String reason
    ) {

        Optional<Appointment> optional =
                appointmentRepository.findByAppointmentIdAndMotherId(
                        appointmentId,
                        motherId
                );

        if (optional.isEmpty()) {
            return Optional.empty();
        }

        if (date == null || date.trim().isEmpty()
                || time == null || time.trim().isEmpty()
                || reason == null || reason.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Date, time and reason are required."
            );
        }

        Appointment appointment = optional.get();

        appointment.setAppointmentDate(date);
        appointment.setAppointmentTime(time);
        appointment.setReason(reason);

        Appointment updated =
                appointmentRepository.save(appointment);

        return Optional.of(convertToResponse(updated));
    }

    // ================= DELETE APPOINTMENT =================

    public boolean deleteAppointment(
            int motherId,
            int appointmentId
    ) {

        Optional<Appointment> optional =
                appointmentRepository.findByAppointmentIdAndMotherId(
                        appointmentId,
                        motherId
                );

        if (optional.isEmpty()) {
            return false;
        }

        appointmentRepository.delete(optional.get());

        return true;
    }

    // ================= RESPONSE FORMAT =================

    private Map<String, Object> convertToResponse(
            Appointment appointment
    ) {

        Map<String, Object> data = new HashMap<>();

        data.put("appointmentId", appointment.getAppointmentId());
        data.put("motherId", appointment.getMotherId());
        data.put("doctorId", appointment.getDoctorId());

        Optional<Doctor> doctor =
                doctorRepository.findById(appointment.getDoctorId());

        data.put(
                "doctorName",
                doctor.map(Doctor::getName).orElse("Doctor")
        );

        data.put(
                "appointmentDate",
                appointment.getAppointmentDate()
        );

        data.put(
                "appointmentTime",
                appointment.getAppointmentTime()
        );

        data.put("reason", appointment.getReason());
        data.put("status", appointment.getStatus());

        return data;
    }
}