package com.nibm.mothercare;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import okhttp3.ResponseBody;

public class MedicationActivity extends AppCompatActivity {

    private ImageView btnBack;
    private ImageView btnAddMedication;
    private LinearLayout medicationContainer;
    private int motherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medication);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        motherId = getIntent().getIntExtra("user_id", 1);
        btnBack = findViewById(R.id.btnBack);
        btnAddMedication = findViewById(R.id.btnAddMedication);
        medicationContainer = findViewById(R.id.medicationContainer);

        btnBack.setOnClickListener(v -> finish());
        if (btnAddMedication != null) {
            btnAddMedication.setOnClickListener(v -> showAddMedicationDialog());
        }

        loadMedications();
    }

    private void loadMedications() {
        medicationContainer.removeAllViews();
        RetrofitClient.getApiService().getReminders(motherId).enqueue(new Callback<List<Map<String, Object>>>() {
            @Override
            public void onResponse(Call<List<Map<String, Object>>> call, Response<List<Map<String, Object>>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    for (Map<String, Object> r : response.body()) {
                        int remId = r.get("reminderId") != null ? ((Number) r.get("reminderId")).intValue() : 1;
                        String time = r.get("reminderTime") != null ? (String) r.get("reminderTime") : "08:00 AM";
                        String type = r.get("type") != null ? (String) r.get("type") : "Medication";
                        String status = r.get("status") != null ? (String) r.get("status") : "PENDING";
                        boolean isActive = !"COMPLETED".equalsIgnoreCase(status);

                        PrescriptionItem item = new PrescriptionItem(remId, type, "1 Dose", "Daily Routine", "Prescribed Duration", time);
                        item.setActive(isActive);
                        addMedicationCard(item);
                    }
                } else {
                    addDefaultMedications();
                }
            }

            @Override
            public void onFailure(Call<List<Map<String, Object>>> call, Throwable t) {
                addDefaultMedications();
            }
        });
    }

    private void addDefaultMedications() {
        medicationContainer.removeAllViews();
        // Sample default items – you can customise as needed
        PrescriptionItem i1 = new PrescriptionItem(1, "Folic Acid & Iron Tablets", "1 Tablet (400 mcg)", "Once Daily", "Until delivery", "08:00 AM");
        i1.setActive(true);
        addMedicationCard(i1);
        PrescriptionItem i2 = new PrescriptionItem(2, "Calcium Carbonate", "500 mg", "Twice Daily (Post Meal)", "30 Days", "01:00 PM & 08:00 PM");
        i2.setActive(true);
        addMedicationCard(i2);
        PrescriptionItem i3 = new PrescriptionItem(3, "Vitamin C Chewable", "100 mg", "Once Daily", "Ongoing", "10:00 AM");
        i3.setActive(true);
        addMedicationCard(i3);
        PrescriptionItem i4 = new PrescriptionItem(4, "Pregnancy Multivitamin", "1 Capsule", "Once Daily with breakfast", "Trimester 2 & 3", "09:00 AM");
        i4.setActive(true);
        addMedicationCard(i4);
    }

    private void showAddMedicationDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_add_medication, null);
        EditText etName = dialogView.findViewById(R.id.etMedicationName);
        EditText etDosage = dialogView.findViewById(R.id.etDosage);
        EditText etTime = dialogView.findViewById(R.id.etTime);
        EditText etStatus = dialogView.findViewById(R.id.etStatus);

        new AlertDialog.Builder(this)
                .setTitle("Add Medication")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String dosage = etDosage.getText().toString().trim();
                    String time = etTime.getText().toString().trim();
                    String status = etStatus.getText().toString().trim();
                    if (name.isEmpty()) {
                        Toast.makeText(this, "Medication name required", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    addMedication(name, dosage, time, status);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void addMedication(String name, String dosage, String time, String status) {
        Map<String, Object> body = new HashMap<>();
        body.put("type", name + (dosage.isEmpty() ? "" : " (" + dosage + ")"));
        body.put("reminderTime", time.isEmpty() ? "08:00 AM" : time);
        body.put("status", status.isEmpty() ? "PENDING" : status);
        body.put("reminderDate", new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date()));

        RetrofitClient.getApiService().addReminder(motherId, body).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MedicationActivity.this, "Reminder saved", Toast.LENGTH_SHORT).show();
                    loadMedications();
                } else {
                    Toast.makeText(MedicationActivity.this, "Failed to save", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(MedicationActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void addMedicationCard(PrescriptionItem item) {
        CardView card = new CardView(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, 24);
        card.setLayoutParams(params);
        card.setCardElevation(4);
        card.setRadius(24);
        card.setCardBackgroundColor(0xFFFFFFFF);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 28, 32, 28);

        // Header with name and switch
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView txtName = new TextView(this);
        txtName.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        txtName.setText(item.getMedicineName());
        txtName.setTextColor(0xFF3D3045);
        txtName.setTextSize(15);
        txtName.setTypeface(null, android.graphics.Typeface.BOLD);
        header.addView(txtName);

        SwitchCompat switchCompat = new SwitchCompat(this);
        switchCompat.setChecked(item.isActive());
        switchCompat.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setActive(isChecked);
            Toast.makeText(MedicationActivity.this, isChecked ? "Reminder set for " + item.getReminderTime() : "Reminder disabled", Toast.LENGTH_SHORT).show();
        });
        header.addView(switchCompat);
        layout.addView(header);

        // Dosage & Frequency
        TextView txtDosage = new TextView(this);
        txtDosage.setText("💊 Dosage: " + item.getDosage() + " • " + item.getFrequency());
        txtDosage.setTextColor(0xFF756A7D);
        txtDosage.setTextSize(13);
        txtDosage.setPadding(0, 10, 0, 0);
        layout.addView(txtDosage);

        // Reminder time
        TextView txtTiming = new TextView(this);
        txtTiming.setText("⏰ Reminder: " + item.getReminderTime() + " (Duration: " + item.getDuration() + ")");
        txtTiming.setTextColor(0xFF985AB5);
        txtTiming.setTextSize(12);
        txtTiming.setTypeface(null, android.graphics.Typeface.BOLD);
        txtTiming.setPadding(0, 6, 0, 0);
        layout.addView(txtTiming);

        card.addView(layout);
        medicationContainer.addView(card);
    }
}
