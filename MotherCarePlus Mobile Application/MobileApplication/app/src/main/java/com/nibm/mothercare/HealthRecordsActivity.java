package com.nibm.mothercare;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HealthRecordsActivity extends AppCompatActivity {

    private ImageView btnBack;
    private Spinner spinnerPatientRecord;
    private EditText edtWeeks, edtBP, edtWeight, edtHB, edtSugar;
    private CheckBox chkTT1, chkTT2, chkUSScan;
    private Button btnUpdateHealthRecord;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_records);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        btnBack = findViewById(R.id.btnBack);
        spinnerPatientRecord = findViewById(R.id.spinnerPatientRecord);
        edtWeeks = findViewById(R.id.edtWeeks);
        edtBP = findViewById(R.id.edtBP);
        edtWeight = findViewById(R.id.edtWeight);
        edtHB = findViewById(R.id.edtHB);
        edtSugar = findViewById(R.id.edtSugar);

        chkTT1 = findViewById(R.id.chkTT1);
        chkTT2 = findViewById(R.id.chkTT2);
        chkUSScan = findViewById(R.id.chkUSScan);

        btnUpdateHealthRecord = findViewById(R.id.btnUpdateHealthRecord);

        btnBack.setOnClickListener(v -> finish());

        // Setup Patient Spinner
        String[] patients = new String[]{
                "Kamala Perera (28 Weeks)",
                "Priya Fernando (🚨 High Risk - 38 Weeks)",
                "Nilmini Silva (34 Weeks)"
        };
        ArrayAdapter<String> patientAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                patients
        );
        patientAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPatientRecord.setAdapter(patientAdapter);

        // Preselect patient if passed in intent
        String passedPatient = getIntent().getStringExtra("selected_patient");
        if (passedPatient != null) {
            for (int i = 0; i < patients.length; i++) {
                if (patients[i].contains(passedPatient)) {
                    spinnerPatientRecord.setSelection(i);
                    break;
                }
            }
        }

        loadLatestHealthRecord(1);

        btnUpdateHealthRecord.setOnClickListener(v -> saveHealthRecordToDatabase());
    }

    private void loadLatestHealthRecord(int pregnancyId) {
        RetrofitClient.getApiService().getHealthRecords(pregnancyId).enqueue(new Callback<java.util.List<HealthRecord>>() {
            @Override
            public void onResponse(Call<java.util.List<HealthRecord>> call, Response<java.util.List<HealthRecord>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    HealthRecord latest = response.body().get(response.body().size() - 1);
                    if (latest.getBloodPressure() != null && !latest.getBloodPressure().isEmpty()) {
                        edtBP.setText(latest.getBloodPressure());
                    }
                    if (latest.getWeight() != null) {
                        edtWeight.setText(String.valueOf(latest.getWeight()));
                    }
                    if (latest.getBloodSugar() != null) {
                        edtSugar.setText(String.valueOf(latest.getBloodSugar()));
                    }
                }
            }

            @Override
            public void onFailure(Call<java.util.List<HealthRecord>> call, Throwable t) {
                // If fetch fails, keep empty fields
            }
        });
    }

    private void saveHealthRecordToDatabase() {
        String selectedPatient = spinnerPatientRecord.getSelectedItem() != null ? spinnerPatientRecord.getSelectedItem().toString() : "";
        String weeksStr = edtWeeks.getText() != null ? edtWeeks.getText().toString().trim() : "";
        String bpStr = edtBP.getText() != null ? edtBP.getText().toString().trim() : "";
        String weightStr = edtWeight.getText() != null ? edtWeight.getText().toString().trim() : "";
        String hbStr = edtHB.getText() != null ? edtHB.getText().toString().trim() : "";
        String sugarStr = edtSugar.getText() != null ? edtSugar.getText().toString().trim() : "";

        Integer currentWeek = weeksStr.isEmpty() ? 28 : Integer.parseInt(weeksStr);
        String status = selectedPatient.contains("High Risk") ? "HIGH_RISK" : "NORMAL";

        btnUpdateHealthRecord.setEnabled(false);

        int pregnancyId = 1;

        // 1. Save Vitals to health_record table in MySQL
        java.util.Map<String, Object> recordBody = new java.util.HashMap<>();
        if (!weightStr.isEmpty()) {
            try { recordBody.put("weight", Double.parseDouble(weightStr)); } catch (Exception ignored) {}
        }
        if (!bpStr.isEmpty()) {
            recordBody.put("bloodPressure", bpStr);
        }
        if (!sugarStr.isEmpty()) {
            try { recordBody.put("bloodSugar", Double.parseDouble(sugarStr)); } catch (Exception ignored) {}
        }
        StringBuilder notes = new StringBuilder();
        if (!hbStr.isEmpty()) notes.append("Hb: ").append(hbStr).append(" g/dL; ");
        if (chkTT1.isChecked()) notes.append("TT1 Given; ");
        if (chkTT2.isChecked()) notes.append("TT2 Given; ");
        if (chkUSScan.isChecked()) notes.append("Ultrasound Scan Done; ");
        recordBody.put("notes", notes.toString().trim());

        RetrofitClient.getApiService().addHealthRecord(pregnancyId, recordBody).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {}
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {}
        });

        // 2. Update Pregnancy Progress in MySQL
        Call<ResponseBody> call = RetrofitClient.getApiService().updatePregnancy(
                pregnancyId,
                currentWeek,
                status
        );

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                btnUpdateHealthRecord.setEnabled(true);
                Toast.makeText(
                        HealthRecordsActivity.this,
                        "📋 Saved to MySQL Database for " + selectedPatient.split(" \\(")[0],
                        Toast.LENGTH_LONG
                ).show();
                finish();
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                btnUpdateHealthRecord.setEnabled(true);
                ConnectionErrorDialog.show(
                        HealthRecordsActivity.this,
                        t.getMessage(),
                        () -> saveHealthRecordToDatabase()
                );
            }
        });
    }
}
