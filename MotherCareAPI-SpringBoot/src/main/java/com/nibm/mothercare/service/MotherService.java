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

    // ===================== DELIVERY INFORMATION =====================

    public Map<String, Object> getDeliveryInfo(int motherId) {

        Map<String, Object> data = new HashMap<>();

        Optional<Pregnancy> pregnancyOpt =
                pregnancyRepository.findFirstByMotherIdOrderByPregnancyIdDesc(motherId);

        data.put("motherId", motherId);

        if (pregnancyOpt.isEmpty()) {
            data.put("expectedDeliveryDate", null);
            data.put("status", "No pregnancy record found");
            return data;
        }

        Pregnancy pregnancy = pregnancyOpt.get();

        data.put("expectedDeliveryDate", pregnancy.getDueDate());
        data.put("status", pregnancy.getStatus());

        return data;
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

    public Map<String, Object> getDashboard(int motherId) {

        Map<String, Object> data = new HashMap<>();

        Optional<PregnantMother> motherOpt =
                motherRepository.findById(motherId);

        if (motherOpt.isEmpty()) {
            data.put("success", false);
            data.put("message", "Mother not found");
            return data;
        }

        PregnantMother mother = motherOpt.get();

        data.put("success", true);
        data.put("motherId", mother.getMotherId());

        // Mother name
        String motherName = mother.getName();

        if ((motherName == null || motherName.isBlank())
                && mother.getUser() != null) {
            motherName = mother.getUser().getName();
        }

        data.put("name", motherName);
        data.put("phone", mother.getPhone());
        data.put("address", mother.getAddress());

        // Get latest pregnancy
        Optional<Pregnancy> pregnancyOpt =
                pregnancyRepository.findFirstByMotherIdOrderByPregnancyIdDesc(
                        motherId
                );

        if (pregnancyOpt.isEmpty()) {

            data.put("pregnancyId", null);
            data.put("currentWeek", null);
            data.put("dueDate", null);
            data.put("status", null);
            data.put("trimester", null);

            data.put("latestWeight", null);
            data.put("latestBloodPressure", null);
            data.put("latestBloodSugar", null);
            data.put("latestWaterIntake", 0.0);

            data.put("babyLength", null);
            data.put("babyWeight", null);

            return data;
        }

        Pregnancy pregnancy = pregnancyOpt.get();

        int pregnancyId = pregnancy.getPregnancyId();

        data.put("pregnancyId", pregnancyId);
        data.put("currentWeek", pregnancy.getCurrentWeek());
        data.put("dueDate", pregnancy.getDueDate());
        data.put("status", pregnancy.getStatus());

        // Calculate trimester
        Integer week = pregnancy.getCurrentWeek();

        if (week != null && week > 0) {

            if (week <= 12) {
                data.put("trimester", "1st Trimester");
            } else if (week <= 27) {
                data.put("trimester", "2nd Trimester");
            } else {
                data.put("trimester", "3rd Trimester");
            }

        } else {
            data.put("trimester", null);
        }

        // Get health records
        List<HealthRecord> records =
                healthRecordRepository.findByPregnancyId(pregnancyId);

        // Sort latest record first
        records.sort((a, b) -> {

            String dateA = a.getRecordDate() == null
                    ? "" : a.getRecordDate();

            String dateB = b.getRecordDate() == null
                    ? "" : b.getRecordDate();

            int dateCompare = dateB.compareTo(dateA);

            if (dateCompare != 0) {
                return dateCompare;
            }

            Integer idA = a.getHealthId() == null ? 0 : a.getHealthId();
            Integer idB = b.getHealthId() == null ? 0 : b.getHealthId();

            return idB.compareTo(idA);
        });

        // Get latest available health values separately
        Double latestWeight = null;
        String latestBloodPressure = null;
        Double latestBloodSugar = null;
        Double latestWaterIntake = 0.0;

        for (HealthRecord record : records) {

            if (latestWeight == null && record.getWeight() != null) {
                latestWeight = record.getWeight();
            }

            if (latestBloodPressure == null
                    && record.getBloodPressure() != null
                    && !record.getBloodPressure().isBlank()) {

                latestBloodPressure = record.getBloodPressure();
            }

            if (latestBloodSugar == null && record.getBloodSugar() != null) {
                latestBloodSugar = record.getBloodSugar();
            }

            if (latestWaterIntake == 0.0
                    && record.getWaterIntake() != null) {

                latestWaterIntake = record.getWaterIntake();
            }
        }

        data.put("latestWeight", latestWeight);
        data.put("latestBloodPressure", latestBloodPressure);
        data.put("latestBloodSugar", latestBloodSugar);
        data.put("latestWaterIntake", latestWaterIntake);

        // Baby growth records
        List<BabyGrowth> growthRecords =
                babyGrowthRepository.findByPregnancyId(pregnancyId);

        BabyGrowth latestGrowth = null;

        if (growthRecords != null && !growthRecords.isEmpty()) {

            latestGrowth = growthRecords.stream()
                    .filter(g -> g.getWeek() != null)
                    .max((a, b) ->
                            Integer.compare(a.getWeek(), b.getWeek()))
                    .orElse(null);
        }

        if (latestGrowth != null) {
            data.put("babyLength", latestGrowth.getLength());
            data.put("babyWeight", latestGrowth.getWeight());
            data.put("babyGrowthWeek", latestGrowth.getWeek());
        } else {
            data.put("babyLength", null);
            data.put("babyWeight", null);
            data.put("babyGrowthWeek", null);
        }

        // Appointments
        data.put(
                "appointments",
                appointmentRepository.findByMotherId(motherId)
        );

        // Reminders
        data.put(
                "reminders",
                reminderRepository.findByMotherIdOrderByReminderDateAscReminderTimeAsc(
                        motherId
                )
        );

        // Vaccinations
        data.put(
                "vaccinations",
                vaccinationRepository.findByMotherIdOrderByVaccinationDateAsc(
                        motherId
                )
        );

        return data;
    }

    // ===================== UPDATE DAILY WATER INTAKE =====================

    public HealthRecord updateWaterIntake(
            int pregnancyId,
            Double amount
    ) {

        if (amount == null || amount < 0 || amount > 3.5) {
            throw new IllegalArgumentException("Invalid water intake amount");
        }

        Pregnancy pregnancy = pregnancyRepository.findById(pregnancyId)
                .orElseThrow(() ->
                        new RuntimeException("Pregnancy not found")
                );

        String today = LocalDate.now().toString();

        Optional<HealthRecord> existingRecord =
                healthRecordRepository
                        .findFirstByPregnancyIdAndRecordDateOrderByHealthIdDesc(
                                pregnancyId,
                                today
                        );

        HealthRecord record;

        if (existingRecord.isPresent()) {

            record = existingRecord.get();

        } else {

            record = new HealthRecord();

            record.setPregnancyId(pregnancy.getPregnancyId());
            record.setRecordDate(today);
        }

        // Preserve existing health values
        record.setWaterIntake(amount);

        return healthRecordRepository.save(record);
    }
}
