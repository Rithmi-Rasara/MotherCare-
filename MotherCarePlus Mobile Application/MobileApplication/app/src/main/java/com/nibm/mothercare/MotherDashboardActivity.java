package com.nibm.mothercare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MotherDashboardActivity extends AppCompatActivity {

    private RelativeLayout topHeader;
    private TextView txtMotherName;
    private TextView txtTrimester;
    private TextView txtWeeks;
    private TextView txtBabySize;
    private TextView txtDueDate;
    private ProgressBar pregnancyProgress;

    // Trackers
    private LinearLayout btnWaterIntake;
    private TextView txtWaterIntake;
    private double currentWaterLiters = 1.8;

    private LinearLayout btnKickCounter;
    private TextView txtKickCount;
    private int kickCount = 12;

    private LinearLayout bloodPressureCard;
    private TextView txtBloodPressure;

    private LinearLayout weightCard;
    private TextView txtWeight;

    private LinearLayout btnBloodSugar;
    private TextView txtBloodSugar;

    // Appointment Card
    private LinearLayout appointmentCard;
    private TextView txtDoctorName;
    private TextView txtAppointmentDate;

    // Quick Access Services
    private LinearLayout btnMedication;
    private LinearLayout btnVaccination;
    private LinearLayout btnReports;
    private LinearLayout btnDoctorChat;
    private LinearLayout btnContractionTimer;
    private LinearLayout btnNearbyHospitals;
    private LinearLayout btnEmergency;

    // Top Header & Bottom Nav
    private ImageButton btnNotification;
    private LinearLayout navHome;
    private LinearLayout navAppointments;
    private LinearLayout navHealth;
    private LinearLayout navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_mother_dashboard);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        topHeader = findViewById(R.id.topHeader);

        // -----------------------------
        // Find Views
        // -----------------------------
        txtMotherName = findViewById(R.id.txtMotherName);
        txtTrimester = findViewById(R.id.txtTrimester);
        txtWeeks = findViewById(R.id.txtWeeks);
        txtBabySize = findViewById(R.id.txtBabySize);
        txtDueDate = findViewById(R.id.txtDueDate);
        pregnancyProgress = findViewById(R.id.pregnancyProgress);

        btnWaterIntake = findViewById(R.id.btnWaterIntake);
        txtWaterIntake = findViewById(R.id.txtWaterIntake);

        btnKickCounter = findViewById(R.id.btnKickCounter);
        txtKickCount = findViewById(R.id.txtKickCount);

        bloodPressureCard = findViewById(R.id.bloodPressureCard);
        txtBloodPressure = findViewById(R.id.txtBloodPressure);

        weightCard = findViewById(R.id.weightCard);
        txtWeight = findViewById(R.id.txtWeight);

        btnBloodSugar = findViewById(R.id.btnBloodSugar);
        txtBloodSugar = findViewById(R.id.txtBloodSugar);

        appointmentCard = findViewById(R.id.appointmentCard);
        txtDoctorName = findViewById(R.id.txtDoctorName);
        txtAppointmentDate = findViewById(R.id.txtAppointmentDate);

        btnMedication = findViewById(R.id.btnMedication);
        btnVaccination = findViewById(R.id.btnVaccination);
        btnReports = findViewById(R.id.btnReports);
        btnDoctorChat = findViewById(R.id.btnDoctorChat);
        btnContractionTimer = findViewById(R.id.btnContractionTimer);
        btnNearbyHospitals = findViewById(R.id.btnNearbyHospitals);
        btnEmergency = findViewById(R.id.btnEmergency);

        btnNotification = findViewById(R.id.btnNotification);
        navHome = findViewById(R.id.navHome);
        navAppointments = findViewById(R.id.navAppointments);
        navHealth = findViewById(R.id.navHealth);
        navProfile = findViewById(R.id.navProfile);

        // -----------------------------
        // Get Intent Data
        // -----------------------------
        int userId = getIntent().getIntExtra("user_id", 1);
        String motherName = getIntent().getStringExtra("name");
        if (motherName == null || motherName.trim().isEmpty()) {
            motherName = "Mother";
        }
        txtMotherName.setText(motherName);

        // Set dynamic pregnancy values defaults
        txtTrimester.setText("2nd Trimester • Normal Progress");
        txtWeeks.setText("28 Weeks");
        txtBabySize.setText("Baby Size: ~1.1 kg • Length ~37.6 cm (Eggplant 🍆)");
        txtDueDate.setText("Due: 20 Dec 2026");
        pregnancyProgress.setProgress(28);

        // Fetch real data from Spring Boot API
        fetchMotherDashboard(userId);

        // -----------------------------
        // Interactive Trackers
        // -----------------------------
        btnWaterIntake.setOnClickListener(v -> {
            currentWaterLiters += 0.25;
            if (currentWaterLiters > 3.5) {
                currentWaterLiters = 0.25;
            }
            txtWaterIntake.setText(String.format("%.1fL / 2.5L", currentWaterLiters));
            Toast.makeText(MotherDashboardActivity.this, "Logged +250ml Water 💧 (" + String.format("%.2fL", currentWaterLiters) + ")", Toast.LENGTH_SHORT).show();
        });

        btnKickCounter.setOnClickListener(v -> {
            kickCount++;
            txtKickCount.setText(kickCount + " Kicks");
            Toast.makeText(MotherDashboardActivity.this, "Baby Kick Logged! 👶 Total: " + kickCount, Toast.LENGTH_SHORT).show();
        });

        bloodPressureCard.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, HealthRecordsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        weightCard.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, HealthRecordsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        btnBloodSugar.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, HealthRecordsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        // ER Diagram: APPOINTMENTS
        appointmentCard.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, AppointmentsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        // -----------------------------
        // Services Actions (ER Diagram Connected)
        // -----------------------------
        btnMedication.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, MedicationActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        btnVaccination.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, VaccinationsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        btnReports.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, MedicalReportsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        // Baby Growth on Pregnancy Card
        txtWeeks.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, BabyGrowthActivity.class);
            intent.putExtra("pregnancy_id", 1);
            startActivity(intent);
        });
        txtBabySize.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, BabyGrowthActivity.class);
            intent.putExtra("pregnancy_id", 1);
            startActivity(intent);
        });

        btnDoctorChat.setOnClickListener(v ->
                Toast.makeText(MotherDashboardActivity.this, "💬 Connect with assigned MOH Doctor / Midwife (011-2696969)", Toast.LENGTH_SHORT).show()
        );

        btnContractionTimer.setOnClickListener(v ->
                Toast.makeText(MotherDashboardActivity.this, "⏱️ Contraction Timer: Interval counter active for labor monitoring", Toast.LENGTH_SHORT).show()
        );

        btnNearbyHospitals.setOnClickListener(v ->
                Toast.makeText(MotherDashboardActivity.this, "🏥 Nearby: Colombo MOH Maternity Clinic & National Hospital", Toast.LENGTH_LONG).show()
        );

        btnEmergency.setOnClickListener(v -> {
            try {
                android.content.Intent dialIntent = new android.content.Intent(android.content.Intent.ACTION_DIAL);
                dialIntent.setData(android.net.Uri.parse("tel:1990"));
                startActivity(dialIntent);
            } catch (Exception e) {
                Toast.makeText(MotherDashboardActivity.this, "🚨 EMERGENCY SOS: Dial 1990 Suwa Seriya", Toast.LENGTH_LONG).show();
            }
        });

        btnNotification.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, NotificationsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        // -----------------------------
        // Bottom Navigation
        // -----------------------------
        navHome.setOnClickListener(v -> {
            // Already on Home
        });

        navAppointments.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, AppointmentsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        navHealth.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, HealthRecordsActivity.class);
            intent.putExtra("user_id", userId);
            startActivity(intent);
        });

        navProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MotherDashboardActivity.this, MidwifeProfileActivity.class);
            intent.putExtra("name", txtMotherName.getText().toString());
            startActivity(intent);
        });
    }

    private void fetchMotherDashboard(int userId) {
        RetrofitClient.getApiService().getMotherDashboard(userId).enqueue(new retrofit2.Callback<java.util.Map<String, Object>>() {
            @Override
            public void onResponse(retrofit2.Call<java.util.Map<String, Object>> call, retrofit2.Response<java.util.Map<String, Object>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    java.util.Map<String, Object> body = response.body();
                    if (body.get("name") != null) {
                        txtMotherName.setText((String) body.get("name"));
                    }
                    if (body.get("currentWeek") != null) {
                        int weeks = ((Number) body.get("currentWeek")).intValue();
                        txtWeeks.setText(weeks + " Weeks");
                        pregnancyProgress.setProgress(weeks);
                    }
                    if (body.get("trimester") != null) {
                        txtTrimester.setText(body.get("trimester") + " • Normal Progress");
                    }
                    if (body.get("dueDate") != null) {
                        txtDueDate.setText("Due: " + body.get("dueDate"));
                    }
                    if (body.get("latestWeight") != null) {
                        txtWeight.setText(body.get("latestWeight") + " kg");
                    }
                    if (body.get("latestBloodPressure") != null) {
                        txtBloodPressure.setText((String) body.get("latestBloodPressure"));
                    }
                    if (body.get("latestBloodSugar") != null) {
                        txtBloodSugar.setText(body.get("latestBloodSugar") + " mg/dL");
                    }
                    if (body.get("latestWaterIntake") != null) {
                        currentWaterLiters = ((Number) body.get("latestWaterIntake")).doubleValue();
                        txtWaterIntake.setText(String.format("%.1fL / 2.5L", currentWaterLiters));
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<java.util.Map<String, Object>> call, Throwable t) {
                // Keep default values if network fails
            }
        });
    }
}