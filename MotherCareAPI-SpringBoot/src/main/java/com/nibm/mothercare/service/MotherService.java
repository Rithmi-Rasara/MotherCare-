package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.*;
import com.nibm.mothercare.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MotherService {

    private final PregnantMotherRepository motherRepository;
    private final PregnancyRepository pregnancyRepository;
    private final HealthRecordRepository healthRecordRepository;
    private final BabyGrowthRepository babyGrowthRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalReportRepository medicalReportRepository;
    private final NutritionGuideRepository nutritionGuideRepository;
    private final ExercisePlanRepository exercisePlanRepository;
    private final ReminderRepository reminderRepository;
    private final VaccinationRepository vaccinationRepository;
    private final FeedbackRepository feedbackRepository;
    private final NotificationRepository notificationRepository;
    private final DiagnosisRepository diagnosisRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final DoctorRepository doctorRepository;

    public MotherService(
            PregnantMotherRepository motherRepository,
            PregnancyRepository pregnancyRepository,
            HealthRecordRepository healthRecordRepository,
            BabyGrowthRepository babyGrowthRepository,
            AppointmentRepository appointmentRepository,
            MedicalReportRepository medicalReportRepository,
            NutritionGuideRepository nutritionGuideRepository,
            ExercisePlanRepository exercisePlanRepository,
            ReminderRepository reminderRepository,
            VaccinationRepository vaccinationRepository,
            FeedbackRepository feedbackRepository,
            NotificationRepository notificationRepository,
            DiagnosisRepository diagnosisRepository,
            PrescriptionRepository prescriptionRepository,
            DoctorRepository doctorRepository) {
        this.motherRepository = motherRepository;
        this.pregnancyRepository = pregnancyRepository;
        this.healthRecordRepository = healthRecordRepository;
        this.babyGrowthRepository = babyGrowthRepository;
        this.appointmentRepository = appointmentRepository;
        this.medicalReportRepository = medicalReportRepository;
        this.nutritionGuideRepository = nutritionGuideRepository;
        this.exercisePlanRepository = exercisePlanRepository;
        this.reminderRepository = reminderRepository;
        this.vaccinationRepository = vaccinationRepository;
        this.feedbackRepository = feedbackRepository;
        this.notificationRepository = notificationRepository;
        this.diagnosisRepository = diagnosisRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.doctorRepository = doctorRepository;
    }

    // ===================== PROFILE =====================

    public Optional<PregnantMother> getProfile(int motherId) {
        return motherRepository.findById(motherId);
    }

    public PregnantMother updateProfile(int motherId, String phone, String address, String name, String dateOfBirth) {
        PregnantMother m = motherRepository.findById(motherId)
                .orElseThrow(() -> new RuntimeException("Mother not found: " + motherId));
        if (phone != null && !phone.isBlank()) m.setPhone(phone);
        if (address != null && !address.isBlank()) m.setAddress(address);
        if (name != null && !name.isBlank()) m.setName(name);
        if (dateOfBirth != null && !dateOfBirth.isBlank()) m.setDateOfBirth(dateOfBirth);
        return motherRepository.save(m);
    }

    // ===================== PREGNANCY =====================

    public Optional<Pregnancy> getPregnancy(int motherId) {
        return pregnancyRepository.findFirstByMotherIdOrderByPregnancyIdDesc(motherId);
    }

    public Pregnancy startPregnancy(int motherId, String startDate, String dueDate) {
        Pregnancy p = new Pregnancy();
        p.setMotherId(motherId);
        p.setStartDate(startDate);
        p.setDueDate(dueDate);
        p.setCurrentWeek(1);
        p.setStatus("Normal");
        return pregnancyRepository.save(p);
    }

    // ===================== HEALTH RECORDS =====================

    public List<HealthRecord> getHealthRecords(int pregnancyId) {
        return healthRecordRepository.findByPregnancyId(pregnancyId);
    }

    public HealthRecord addHealthRecord(int pregnancyId, Double weight, String bloodPressure,
                                         Double bloodSugar, Double waterIntake, String notes) {
        HealthRecord hr = new HealthRecord();
        hr.setPregnancyId(pregnancyId);
        hr.setRecordDate(LocalDate.now().toString());
        hr.setWeight(weight);
        hr.setBloodPressure(bloodPressure);
        hr.setBloodSugar(bloodSugar);
        hr.setWaterIntake(waterIntake);
        hr.setNotes(notes);
        return healthRecordRepository.save(hr);
    }

    // ===================== BABY GROWTH =====================

    public List<BabyGrowth> getBabyGrowth(int pregnancyId) {
        return babyGrowthRepository.findByPregnancyId(pregnancyId);
    }

    public BabyGrowth addBabyGrowth(int pregnancyId, int week, Double weight, Double length, String notes) {
        BabyGrowth bg = new BabyGrowth();
        bg.setPregnancyId(pregnancyId);
        bg.setWeek(week);
        bg.setWeight(weight);
        bg.setLength(length);
        bg.setNotes(notes);
        return babyGrowthRepository.save(bg);
    }

    // ===================== APPOINTMENTS =====================

    public List<Appointment> getAppointments(int motherId) {
        return appointmentRepository.findByMotherId(motherId);
    }

    public Appointment bookAppointment(int motherId, int doctorId, String appointmentDate,
                                        String appointmentTime, String reason) {
        Appointment a = new Appointment();
        a.setMotherId(motherId);
        a.setDoctorId(doctorId);
        a.setAppointmentDate(appointmentDate);
        a.setAppointmentTime(appointmentTime);
        a.setReason(reason);
        a.setStatus("SCHEDULED");
        return appointmentRepository.save(a);
    }

    public Appointment updateAppointment(int motherId, int appointmentId, String appointmentDate,
                                          String appointmentTime, String reason) {
        Appointment a = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + appointmentId));
        if (appointmentDate != null && !appointmentDate.isEmpty()) a.setAppointmentDate(appointmentDate);
        if (appointmentTime != null && !appointmentTime.isEmpty()) a.setAppointmentTime(appointmentTime);
        if (reason != null && !reason.isEmpty()) a.setReason(reason);
        return appointmentRepository.save(a);
    }

    public void cancelAppointment(int motherId, int appointmentId) {
        Appointment a = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + appointmentId));
        appointmentRepository.delete(a);
    }

    // ===================== MEDICAL REPORTS =====================

    public List<MedicalReport> getMedicalReports(int motherId) {
        return medicalReportRepository.findByMotherId(motherId);
    }

    // ===================== DIAGNOSES =====================

    public List<Diagnosis> getDiagnosesByMother(int motherId) {
        // Get all appointments for this mother, then collect diagnoses
        List<Appointment> appointments = appointmentRepository.findByMotherId(motherId);
        return appointments.stream()
                .flatMap(appt -> diagnosisRepository.findByAppointmentId(appt.getAppointmentId()).stream())
                .toList();
    }

    public List<Prescription> getPrescriptionsByDiagnosis(int diagnosisId) {
        return prescriptionRepository.findByDiagnosisId(diagnosisId);
    }

    // ===================== REMINDERS =====================

    public List<Reminder> getReminders(int motherId) {
        return reminderRepository.findByMotherIdOrderByReminderDateAscReminderTimeAsc(motherId);
    }

    public Reminder addReminder(int motherId, Integer prescriptionId, String type,
                                String reminderDate, String reminderTime) {
        Reminder r = new Reminder();
        r.setMotherId(motherId);
        r.setPrescriptionId(prescriptionId);
        r.setType(type != null ? type : "MEDICINE");
        r.setReminderDate(reminderDate);
        r.setReminderTime(reminderTime);
        r.setStatus("PENDING");
        return reminderRepository.save(r);
    }

    public Reminder updateReminderStatus(int reminderId, String status) {
        Reminder r = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new RuntimeException("Reminder not found: " + reminderId));
        r.setStatus(status);
        return reminderRepository.save(r);
    }

    // ===================== VACCINATIONS =====================

    public List<Vaccination> getVaccinations(int motherId) {
        return vaccinationRepository.findByMotherIdOrderByVaccinationDateAsc(motherId);
    }

    public Vaccination addVaccination(int motherId, String vaccineName, String vaccinationDate,
                                       String nextDate, String status) {
        Vaccination v = new Vaccination();
        v.setMotherId(motherId);
        v.setVaccineName(vaccineName);
        v.setVaccinationDate(vaccinationDate != null ? vaccinationDate : LocalDate.now().toString());
        v.setNextDate(nextDate);
        v.setStatus(status != null ? status : "SCHEDULED");
        return vaccinationRepository.save(v);
    }

    public Vaccination updateVaccination(int vaccinationId, String status, String nextDate) {
        Vaccination v = vaccinationRepository.findById(vaccinationId)
                .orElseThrow(() -> new RuntimeException("Vaccination not found: " + vaccinationId));
        if (status != null && !status.isBlank()) v.setStatus(status);
        if (nextDate != null && !nextDate.isBlank()) v.setNextDate(nextDate);
        return vaccinationRepository.save(v);
    }

    // ===================== NOTIFICATIONS =====================

    public List<Notification> getNotifications(int motherId) {
        return notificationRepository.findByMotherIdOrderByCreatedAtDesc(motherId);
    }

    public Notification markNotificationRead(int notificationId) {
        Notification n = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found: " + notificationId));
        n.setIsRead(true);
        return notificationRepository.save(n);
    }

    // ===================== FEEDBACK =====================

    public List<Feedback> getFeedbackByMother(int motherId) {
        return feedbackRepository.findByMotherIdOrderByCreatedAtDesc(motherId);
    }

    public Feedback submitFeedback(int motherId, Integer rating, String message) {
        Feedback f = new Feedback();
        f.setMotherId(motherId);
        f.setRating(rating);
        f.setMessage(message);
        f.setCreatedAt(LocalDate.now().toString());
        return feedbackRepository.save(f);
    }

    // ===================== CONTENT =====================

    public List<NutritionGuide> getNutritionGuides() {
        return nutritionGuideRepository.findAll();
    }

    public List<ExercisePlan> getExercisePlans() {
        return exercisePlanRepository.findAll();
    }

    // ===================== DOCTORS LIST =====================

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // ===================== MOTHER DASHBOARD =====================

    public Map<String, Object> getDashboard(int userId) {
        Map<String, Object> data = new HashMap<>();
        Optional<PregnantMother> motherOpt = motherRepository.findById(userId);
        if (motherOpt.isEmpty()) {
            motherOpt = motherRepository.findByUser_UserId(userId);
        }
        if (motherOpt.isEmpty()) {
            data.put("success", false);
            data.put("message", "Mother not found");
            return data;
        }
        PregnantMother mother = motherOpt.get();
        data.put("success", true);
        data.put("motherId", mother.getMotherId());
        data.put("name", mother.getUser() != null ? mother.getUser().getName() : "Mother");

        Optional<Pregnancy> pregnancyOpt = pregnancyRepository.findFirstByMotherIdOrderByPregnancyIdDesc(mother.getMotherId());
        if (pregnancyOpt.isPresent()) {
            Pregnancy p = pregnancyOpt.get();
            data.put("pregnancyId", p.getPregnancyId());
            data.put("currentWeek", p.getCurrentWeek() != null ? p.getCurrentWeek() : 28);
            data.put("dueDate", p.getDueDate() != null ? p.getDueDate().toString() : "2026-12-20");
            data.put("status", p.getStatus() != null ? p.getStatus() : "Active");
            int week = p.getCurrentWeek() != null ? p.getCurrentWeek() : 28;
            String trimester = week <= 12 ? "1st Trimester" : (week <= 27 ? "2nd Trimester" : "3rd Trimester");
            data.put("trimester", trimester);

            List<HealthRecord> records = healthRecordRepository.findByPregnancyId(p.getPregnancyId());
            if (!records.isEmpty()) {
                HealthRecord latest = records.get(records.size() - 1);
                data.put("latestWeight", latest.getWeight());
                data.put("latestBloodPressure", latest.getBloodPressure());
                data.put("latestBloodSugar", latest.getBloodSugar());
                data.put("latestWaterIntake", latest.getWaterIntake());
            }
        } else {
            data.put("currentWeek", 28);
            data.put("trimester", "2nd Trimester");
            data.put("dueDate", "2026-12-20");
        }

        List<Appointment> appts = appointmentRepository.findByMotherId(mother.getMotherId());
        data.put("appointments", appts);

        List<Reminder> reminders = reminderRepository.findByMotherIdOrderByReminderDateAscReminderTimeAsc(mother.getMotherId());
        data.put("reminders", reminders);

        List<Vaccination> vaccinations = vaccinationRepository.findByMotherIdOrderByVaccinationDateAsc(mother.getMotherId());
        data.put("vaccinations", vaccinations);

        return data;
    }
}
