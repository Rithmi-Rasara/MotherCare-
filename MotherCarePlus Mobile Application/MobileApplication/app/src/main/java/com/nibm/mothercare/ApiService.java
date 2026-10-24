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

    @POST("api/mothers/{id}/appointments")
    Call<ResponseBody> bookAppointment(
            @Path("id") int motherId,
            @Query("doctorId") int doctorId,
            @Query("appointmentDate") String appointmentDate,
            @Query("appointmentTime") String appointmentTime,
            @Query("reason") String reason
    );
}