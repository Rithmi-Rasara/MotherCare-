package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.Appointment;
import com.nibm.mothercare.entity.Diagnosis;
import com.nibm.mothercare.entity.Prescription;
import com.nibm.mothercare.entity.Reminder;

import com.nibm.mothercare.repository.AppointmentRepository;
import com.nibm.mothercare.repository.DiagnosisRepository;
import com.nibm.mothercare.repository.PrescriptionRepository;
import com.nibm.mothercare.repository.ReminderRepository;
import com.nibm.mothercare.repository.PregnantMotherRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MedicationService {

    private final AppointmentRepository appointmentRepository;
    private final DiagnosisRepository diagnosisRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final ReminderRepository reminderRepository;
    private final PregnantMotherRepository motherRepository;

    public MedicationService(
            AppointmentRepository appointmentRepository,
            DiagnosisRepository diagnosisRepository,
            PrescriptionRepository prescriptionRepository,
            ReminderRepository reminderRepository,
            PregnantMotherRepository motherRepository
    ) {
        this.appointmentRepository = appointmentRepository;
        this.diagnosisRepository = diagnosisRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.reminderRepository = reminderRepository;
        this.motherRepository = motherRepository;
    }

    // Get prescriptions and their reminders for a mother
    public List<Map<String, Object>> getMedications(int motherId) {

        if (!motherRepository.existsById(motherId)) {
            throw new RuntimeException("Mother not found");
        }

        List<Map<String, Object>> result = new ArrayList<>();

        // Get mother's appointments
        List<Appointment> appointments =
                appointmentRepository.findByMotherId(motherId);

        for (Appointment appointment : appointments) {

            // Get diagnoses for each appointment
            List<Diagnosis> diagnoses =
                    diagnosisRepository.findByAppointmentId(
                            appointment.getAppointmentId()
                    );

            for (Diagnosis diagnosis : diagnoses) {

                // Get prescriptions for each diagnosis
                List<Prescription> prescriptions =
                        prescriptionRepository.findByDiagnosisId(
                                diagnosis.getDiagnosisId()
                        );

                for (Prescription prescription : prescriptions) {

                    // Get reminders connected to this prescription
                    List<Reminder> reminders =
                            reminderRepository
                                    .findByMotherIdAndPrescriptionIdOrderByReminderDateAscReminderTimeAsc(
                                            motherId,
                                            prescription.getPrescriptionId()
                                    );

                    // Include prescription even if no reminder exists
                    if (reminders.isEmpty()) {

                        Map<String, Object> item = createMedicationItem(
                                appointment,
                                diagnosis,
                                prescription,
                                null
                        );

                        result.add(item);

                    } else {

                        // Include each reminder
                        for (Reminder reminder : reminders) {

                            Map<String, Object> item = createMedicationItem(
                                    appointment,
                                    diagnosis,
                                    prescription,
                                    reminder
                            );

                            result.add(item);
                        }
                    }
                }
            }
        }

        return result;
    }

    private Map<String, Object> createMedicationItem(
            Appointment appointment,
            Diagnosis diagnosis,
            Prescription prescription,
            Reminder reminder
    ) {

        Map<String, Object> item = new HashMap<>();

        item.put("prescriptionId", prescription.getPrescriptionId());
        item.put("diagnosisId", diagnosis.getDiagnosisId());

        item.put("medicineName", prescription.getMedicineName());
        item.put("dosage", prescription.getDosage());
        item.put("frequency", prescription.getFrequency());
        item.put("duration", prescription.getDuration());

        item.put("diagnosis", diagnosis.getDiagnosis());
        item.put("diagnosisDate", diagnosis.getDiagnosisDate());

        item.put("appointmentId", appointment.getAppointmentId());
        item.put("appointmentDate", appointment.getAppointmentDate());

        if (reminder != null) {

            item.put("reminderId", reminder.getReminderId());
            item.put("reminderDate", reminder.getReminderDate());
            item.put("reminderTime", reminder.getReminderTime());
            item.put("status", reminder.getStatus());

        } else {

            item.put("reminderId", null);
            item.put("reminderDate", null);
            item.put("reminderTime", null);
            item.put("status", "NO REMINDER");
        }

        return item;
    }

    // Update reminder status belonging to the correct mother
    public Reminder updateReminderStatus(
            int motherId,
            int reminderId,
            String status
    ) {

        if (!status.equalsIgnoreCase("PENDING")
                && !status.equalsIgnoreCase("COMPLETED")) {

            throw new IllegalArgumentException("Invalid reminder status");
        }

        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() ->
                        new RuntimeException("Reminder not found")
                );

        if (!reminder.getMotherId().equals(motherId)) {
            throw new RuntimeException("Reminder does not belong to this mother");
        }

        reminder.setStatus(status.toUpperCase());

        return reminderRepository.save(reminder);
    }
}