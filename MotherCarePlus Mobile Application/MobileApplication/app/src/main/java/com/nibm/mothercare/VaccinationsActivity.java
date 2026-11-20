package com.nibm.mothercare;

import android.os.Bundle;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import okhttp3.ResponseBody;

public class VaccinationsActivity extends AppCompatActivity {

    private ImageView btnBack;
    private LinearLayout vaccineContainer;
    private ImageView btnAddVaccination;
    private int motherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccinations);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        motherId = getIntent().getIntExtra("user_id", 1);
        btnBack = findViewById(R.id.btnBack);
        vaccineContainer = findViewById(R.id.vaccineContainer);
        btnAddVaccination = findViewById(R.id.btnAddVaccination);

        btnBack.setOnClickListener(v -> finish());
        btnAddVaccination.setOnClickListener(v -> showAddVaccinationDialog());

        loadVaccinations();
    }

    private void loadVaccinations() {
        vaccineContainer.removeAllViews();
        RetrofitClient.getApiService().getVaccinations(motherId).enqueue(new Callback<List<Vaccination>>() {
            @Override
            public void onResponse(Call<List<Vaccination>> call, Response<List<Vaccination>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    for (Vaccination v : response.body()) {
                        addVaccineCard(v);
                    }
                } else {
                    addDefaultVaccinations();
                }
            }

            @Override
            public void onFailure(Call<List<Vaccination>> call, Throwable t) {
                addDefaultVaccinations();
            }
        });
    }

    private void addDefaultVaccinations() {
        addVaccineCard(new Vaccination(1, "Tetanus Toxoid (TT) - Dose 1", "2026-06-15", "Completed", "COMPLETED"));
        addVaccineCard(new Vaccination(2, "Tetanus Toxoid (TT) - Dose 2", "2026-07-20", "2026-10-25", "SCHEDULED"));
        addVaccineCard(new Vaccination(3, "Tdap (Tetanus, Diphtheria, Pertussis)", "2026-11-10", "Pending week 27-36", "UPCOMING"));
        addVaccineCard(new Vaccination(4, "Influenza (Flu) Vaccine", "2026-08-05", "Completed", "COMPLETED"));
    }

    private void addVaccineCard(Vaccination v) {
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

        // Header
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView txtName = new TextView(this);
        txtName.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        txtName.setText(v.getVaccineName());
        txtName.setTextColor(0xFF3D3045);
        txtName.setTextSize(15);
        txtName.setTypeface(null, android.graphics.Typeface.BOLD);
        header.addView(txtName);

        TextView txtStatus = new TextView(this);
        boolean isDone = "COMPLETED".equalsIgnoreCase(v.getStatus());
        txtStatus.setText(" " + v.getStatus() + " ");
        txtStatus.setTextColor(isDone ? 0xFF27AE60 : 0xFF985AB5);
        txtStatus.setTextSize(11);
        txtStatus.setTypeface(null, android.graphics.Typeface.BOLD);
        txtStatus.setBackgroundResource(R.drawable.quick_action_background);
        header.addView(txtStatus);
        layout.addView(header);

        // Dates
        TextView txtDate = new TextView(this);
        txtDate.setText("Administered Date: " + (v.getVaccinationDate() != null ? v.getVaccinationDate() : "Not yet given"));
        txtDate.setTextColor(0xFF756A7D);
        txtDate.setTextSize(13);
        txtDate.setPadding(0, 10, 0, 0);
        layout.addView(txtDate);

        if (v.getNextDate() != null && !v.getNextDate().isEmpty()) {
            TextView txtNext = new TextView(this);
            txtNext.setText("Next Dose Due: " + v.getNextDate());
            txtNext.setTextColor(0xFF985AB5);
            txtNext.setTextSize(12);
            txtNext.setTypeface(null, android.graphics.Typeface.BOLD);
            txtNext.setPadding(0, 6, 0, 0);
            layout.addView(txtNext);
        }

        card.addView(layout);
        vaccineContainer.addView(card);
    }

    private void showAddVaccinationDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        // Simple layout with four EditTexts
        View dialogView = inflater.inflate(R.layout.dialog_add_vaccination, null);
        EditText etName = dialogView.findViewById(R.id.etVaccineName);
        EditText etDate = dialogView.findViewById(R.id.etVaccinationDate);
        EditText etNext = dialogView.findViewById(R.id.etNextDate);
        EditText etStatus = dialogView.findViewById(R.id.etStatus);

        new AlertDialog.Builder(this)
                .setTitle("Add Vaccination")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String date = etDate.getText().toString().trim();
                    String next = etNext.getText().toString().trim();
                    String status = etStatus.getText().toString().trim();
                    if (name.isEmpty()) {
                        Toast.makeText(this, "Vaccine name required", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    addVaccination(name, date, next, status);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void addVaccination(String name, String date, String next, String status) {
        Map<String, Object> body = new HashMap<>();
        body.put("vaccineName", name);
        body.put("vaccinationDate", date);
        body.put("nextDate", next);
        body.put("status", status);
        RetrofitClient.getApiService().addVaccination(motherId, body).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(VaccinationsActivity.this, "Vaccination added", Toast.LENGTH_SHORT).show();
                    loadVaccinations();
                } else {
                    Toast.makeText(VaccinationsActivity.this, "Failed to add", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(VaccinationsActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
