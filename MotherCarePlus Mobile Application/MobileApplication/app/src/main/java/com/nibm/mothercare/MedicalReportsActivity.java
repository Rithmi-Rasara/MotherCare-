package com.nibm.mothercare;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MedicalReportsActivity extends AppCompatActivity {

    private ImageView btnBack;
    private LinearLayout reportsContainer;
    private int motherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medical_reports);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        motherId = getIntent().getIntExtra("user_id", 1);
        btnBack = findViewById(R.id.btnBack);
        reportsContainer = findViewById(R.id.reportsContainer);

        btnBack.setOnClickListener(v -> finish());

        loadReports();
    }

    private void loadReports() {
        reportsContainer.removeAllViews();
        RetrofitClient.getApiService().getMedicalReports(motherId).enqueue(new Callback<List<MedicalReport>>() {
            @Override
            public void onResponse(Call<List<MedicalReport>> call, Response<List<MedicalReport>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    for (MedicalReport r : response.body()) {
                        addReportCard(r);
                    }
                } else {
                    addDefaultReports();
                }
            }

            @Override
            public void onFailure(Call<List<MedicalReport>> call, Throwable t) {
                addDefaultReports();
            }
        });
    }

    private void addDefaultReports() {
        addReportCard(new MedicalReport(1, "20-Week Anomaly Ultrasound Scan", "scan_anomaly_20w.pdf", "2026-08-14"));
        addReportCard(new MedicalReport(2, "Full Blood Count & Hemoglobin (Hb)", "fbc_lab_test.pdf", "2026-08-20"));
        addReportCard(new MedicalReport(3, "Oral Glucose Tolerance Test (OGTT)", "ogtt_sugar_report.pdf", "2026-09-02"));
        addReportCard(new MedicalReport(4, "First Trimester Nuchal Translucency Scan", "nt_scan_12w.pdf", "2026-06-10"));
    }

    private void addReportCard(MedicalReport r) {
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

        // Header: Title + Action
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView txtTitle = new TextView(this);
        txtTitle.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        txtTitle.setText(r.getReportTitle());
        txtTitle.setTextColor(0xFF3D3045);
        txtTitle.setTextSize(15);
        txtTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        header.addView(txtTitle);

        TextView txtView = new TextView(this);
        txtView.setText(" View PDF ");
        txtView.setTextColor(0xFF985AB5);
        txtView.setTextSize(11);
        txtView.setTypeface(null, android.graphics.Typeface.BOLD);
        txtView.setBackgroundResource(R.drawable.quick_action_background);
        header.addView(txtView);
        layout.addView(header);

        // Date and filename
        TextView txtDate = new TextView(this);
        txtDate.setText("Uploaded: " + r.getUploadDate() + " • File: " + r.getReportFile());
        txtDate.setTextColor(0xFF756A7D);
        txtDate.setTextSize(12);
        txtDate.setPadding(0, 10, 0, 0);
        layout.addView(txtDate);

        card.setOnClickListener(v ->
                Toast.makeText(this, "Opening " + r.getReportTitle() + "...", Toast.LENGTH_SHORT).show()
        );

        card.addView(layout);
        reportsContainer.addView(card);
    }
}
