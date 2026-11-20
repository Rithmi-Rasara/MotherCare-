package com.nibm.mothercare;

import java.util.List;
import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;


public interface ApiService {

    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("api/midwife/dashboard")
    Call<MidwifeDashboardResponse> getMidwifeDashboard(
            @Query("user_id") int userId
    );

@POST("api/mothers/register")
    Call<PregnantMother> registerMother(@Body MotherRegistrationRequest request);

    @POST("api/midwife/visits")
    Call<ResponseBody> recordVisit(
            @Query("assignmentId") int assignmentId,
            @Query("observations") String observations,
            @Query("advice") String advice,
            @Query("pregnancyProgress") String pregnancyProgress
    );

    @PUT("api/midwife/pregnancy/{pregnancyId}")
    Call<ResponseBody> updatePregnancy(
            @Path("pregnancyId") int pregnancyId,
            @Query("currentWeek") Integer currentWeek,
            @Query("status") String status
    );

    @GET("api/midwife/patients")
    Call<List<Map<String, Object>>> getAssignedPatients(
            @Query("user_id") int userId
    );

    @GET("api/mothers/{id}/dashboard")
    Call<Map<String, Object>> getMotherDashboard(@Path("id") int motherId);

    // ================== ER DIAGRAM: APPOINTMENTS & DOCTORS ==================
    @GET("api/mothers/{id}/appointments")
    Call<List<Appointment>> getAppointments(@Path("id") int motherId);

    @POST("api/mothers/{id}/appointments")
    Call<ResponseBody> bookAppointment(
            @Path("id") int motherId,
            @Query("doctorId") int doctorId,
            @Query("appointmentDate") String appointmentDate,
            @Query("appointmentTime") String appointmentTime,
            @Query("reason") String reason
    );

    @PUT("api/mothers/{id}/appointments/{apptId}")
    Call<Appointment> updateAppointment(
            @Path("id") int motherId,
            @Path("apptId") int apptId,
            @Query("appointmentDate") String appointmentDate,
            @Query("appointmentTime") String appointmentTime,
            @Query("reason") String reason
    );

    @retrofit2.http.DELETE("api/mothers/{id}/appointments/{apptId}")
    Call<ResponseBody> deleteAppointment(
            @Path("id") int motherId,
            @Path("apptId") int apptId
    );

    @GET("api/mothers/doctors")
    Call<List<Doctor>> getDoctors();

    // ================== ER DIAGRAM: HEALTH RECORDS ==================
    @GET("api/mothers/{pregnancyId}/health-records")
    Call<List<HealthRecord>> getHealthRecords(@Path("pregnancyId") int pregnancyId);

    @POST("api/mothers/{pregnancyId}/health-records")
    Call<ResponseBody> addHealthRecord(
            @Path("pregnancyId") int pregnancyId,
            @Body Map<String, Object> body
    );

    // ================== ER DIAGRAM: VACCINATIONS ==================
    @GET("api/mothers/{id}/vaccinations")
    Call<List<Vaccination>> getVaccinations(@Path("id") int motherId);

    @POST("api/mothers/{id}/vaccinations")
    Call<ResponseBody> addVaccination(
            @Path("id") int motherId,
            @Body Map<String, Object> body
    );

    // ================== ER DIAGRAM: BABY GROWTH ==================
    @GET("api/mothers/{pregnancyId}/baby-growth")
    Call<List<BabyGrowth>> getBabyGrowth(@Path("pregnancyId") int pregnancyId);

    @POST("api/mothers/{pregnancyId}/baby-growth")
    Call<ResponseBody> addBabyGrowth(
            @Path("pregnancyId") int pregnancyId,
            @Body Map<String, Object> body
    );

    // ================== ER DIAGRAM: PRESCRIPTIONS & REMINDERS ==================
    @GET("api/mothers/{id}/reminders")
    Call<List<Map<String, Object>>> getReminders(@Path("id") int motherId);

    @POST("api/mothers/{id}/reminders")
    Call<ResponseBody> addReminder(
            @Path("id") int motherId,
            @Body Map<String, Object> body
    );

    @PUT("api/mothers/{id}/reminders/{reminderId}/status")
    Call<ResponseBody> updateReminderStatus(
            @Path("id") int motherId,
            @Path("reminderId") int reminderId,
            @Query("status") String status
    );

    // ================== ER DIAGRAM: MEDICAL REPORTS ==================
    @GET("api/mothers/{id}/medical-reports")
    Call<List<MedicalReport>> getMedicalReports(@Path("id") int motherId);

    // ================== ER DIAGRAM: NOTIFICATIONS ==================
    @GET("api/mothers/{id}/notifications")
    Call<List<NotificationItem>> getNotifications(@Path("id") int motherId);
}