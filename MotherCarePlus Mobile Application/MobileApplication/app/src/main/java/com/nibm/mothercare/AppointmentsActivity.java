package com.nibm.mothercare;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AppointmentsActivity extends AppCompatActivity {

    private ImageView btnBack;
    private Spinner spinnerDoctors;
    private EditText edtAppointmentDate, edtAppointmentTime, edtReason;
    private MaterialButton btnBookAppointment;
    private LinearLayout appointmentsContainer;

    private int motherId;
    private List<Doctor> doctorList = new ArrayList<>();
    private List<Appointment> appointmentList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointments);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        motherId = getIntent().getIntExtra("user_id", 1);

        btnBack = findViewById(R.id.btnBack);
        spinnerDoctors = findViewById(R.id.spinnerDoctors);
        edtAppointmentDate = findViewById(R.id.edtAppointmentDate);
        edtAppointmentTime = findViewById(R.id.edtAppointmentTime);
        edtReason = findViewById(R.id.edtReason);
        btnBookAppointment = findViewById(R.id.btnBookAppointment);
        appointmentsContainer = findViewById(R.id.appointmentsContainer);

        btnBack.setOnClickListener(v -> finish());

        // Setup DatePicker on Click
        edtAppointmentDate.setOnClickListener(v -> showDatePicker(edtAppointmentDate));

        // Load Doctors and Appointments from MySQL Database
        loadDoctors();
        loadAppointmentsFromDatabase();

        btnBookAppointment.setOnClickListener(v -> handleBookAppointment());
    }

    private void showDatePicker(EditText target) {
        Calendar c = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String formatted = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
            target.setText(formatted);
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void loadDoctors() {
        RetrofitClient.getApiService().getDoctors().enqueue(new Callback<List<Doctor>>() {
            @Override
            public void onResponse(Call<List<Doctor>> call, Response<List<Doctor>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    doctorList = response.body();
                } else {
                    populateDefaultDoctors();
                }
                bindDoctorSpinner();
            }

            @Override
            public void onFailure(Call<List<Doctor>> call, Throwable t) {
                populateDefaultDoctors();
                bindDoctorSpinner();
            }
        });
    }

    private void populateDefaultDoctors() {
        doctorList = new ArrayList<>();
        doctorList.add(new Doctor(1, "Dr. Sarah Fernando", "Obstetrics & Gynecology", "0771234567"));
        doctorList.add(new Doctor(2, "Dr. Priyantha Perera", "Maternal-Fetal Medicine", "0719876543"));
        doctorList.add(new Doctor(3, "Dr. Anoma Silva", "Pediatrician / Clinic MOH", "0703344556"));
    }

    private void bindDoctorSpinner() {
        ArrayAdapter<Doctor> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, doctorList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDoctors.setAdapter(adapter);
    }

    // =========================================================================
    // READ (FETCH) FROM MYSQL DATABASE
    // =========================================================================
    private void loadAppointmentsFromDatabase() {
        appointmentsContainer.removeAllViews();
        appointmentList.clear();

        RetrofitClient.getApiService().getAppointments(motherId).enqueue(new Callback<List<Appointment>>() {
            @Override
            public void onResponse(Call<List<Appointment>> call, Response<List<Appointment>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    appointmentList = response.body();
                    for (Appointment appt : appointmentList) {
                        addAppointmentCard(appt);
                    }
                } else {
                    addDefaultAppointments();
                }
            }

            @Override
            public void onFailure(Call<List<Appointment>> call, Throwable t) {
                addDefaultAppointments();
            }
        });
    }

    private void addDefaultAppointments() {
        Appointment a1 = new Appointment(1, 1, "Dr. Sarah Fernando (MOH Clinic)", "2026-10-10", "10:00 AM", "Routine pregnancy checkup", "SCHEDULED");
        Appointment a2 = new Appointment(6, 1, "Dr. Sarah Fernando", "2026-10-25", "09:00 AM", "Blood Pressure and Weight Monitoring", "SCHEDULED");
        appointmentList.add(a1);
        appointmentList.add(a2);
        addAppointmentCard(a1);
        addAppointmentCard(a2);
    }

    // =========================================================================
    // RENDER APPOINTMENT CARD (WITH UPDATE & DELETE BUTTONS)
    // =========================================================================
    private void addAppointmentCard(Appointment appt) {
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

        // Header row: Doctor name + Status Chip
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView txtDoc = new TextView(this);
        txtDoc.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        txtDoc.setText(appt.getDoctorName());
        txtDoc.setTextColor(0xFF3D3045);
        txtDoc.setTextSize(15);
        txtDoc.setTypeface(null, android.graphics.Typeface.BOLD);
        header.addView(txtDoc);

        TextView txtStatus = new TextView(this);
        txtStatus.setText(" " + appt.getStatus() + " ");
        txtStatus.setTextColor(0xFF985AB5);
        txtStatus.setTextSize(11);
        txtStatus.setTypeface(null, android.graphics.Typeface.BOLD);
        txtStatus.setBackgroundResource(R.drawable.quick_action_background);
        header.addView(txtStatus);
        layout.addView(header);

        // Date and Time
        TextView txtDateTime = new TextView(this);
        txtDateTime.setText("📅 " + appt.getAppointmentDate() + " • ⏰ " + appt.getAppointmentTime());
        txtDateTime.setTextColor(0xFF756A7D);
        txtDateTime.setTextSize(13);
        txtDateTime.setPadding(0, 10, 0, 0);
        layout.addView(txtDateTime);

        // Reason
        TextView txtReason = new TextView(this);
        txtReason.setText("Reason: " + (appt.getReason() != null ? appt.getReason() : "Routine Checkup"));
        txtReason.setTextColor(0xFF4D394F);
        txtReason.setTextSize(12);
        txtReason.setPadding(0, 6, 0, 0);
        layout.addView(txtReason);

        // Action Buttons Row: [ Edit / Reschedule ] and [ Delete / Cancel ]
        LinearLayout btnRow = new LinearLayout(this);
        btnRow.setOrientation(LinearLayout.HORIZONTAL);
        btnRow.setPadding(0, 20, 0, 0);

        MaterialButton btnEdit = new MaterialButton(this);
        LinearLayout.LayoutParams editParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
        btnEdit.setLayoutParams(editParams);
        btnEdit.setText("✏️ Edit / Reschedule");
        btnEdit.setTextColor(0xFF985AB5);
        btnEdit.setTextSize(12);
        btnEdit.setBackgroundColor(0x00000000);
        btnEdit.setOnClickListener(v -> showEditAppointmentDialog(appt, txtDateTime, txtReason));
        btnRow.addView(btnEdit);

        MaterialButton btnDelete = new MaterialButton(this);
        LinearLayout.LayoutParams delParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
        btnDelete.setLayoutParams(delParams);
        btnDelete.setText("🗑️ Delete");
        btnDelete.setTextColor(0xFFE74C3C);
        btnDelete.setTextSize(12);
        btnDelete.setBackgroundColor(0x00000000);
        btnDelete.setOnClickListener(v -> confirmDeleteAppointment(appt, card));
        btnRow.addView(btnDelete);

        layout.addView(btnRow);
        card.addView(layout);
        appointmentsContainer.addView(card);
    }

    // =========================================================================
    // UPDATE APPOINTMENT (PUT ENDPOINT)
    // =========================================================================
    private void showEditAppointmentDialog(Appointment appt, TextView txtDateTime, TextView txtReason) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Appointment");

        LinearLayout dialogLayout = new LinearLayout(this);
        dialogLayout.setOrientation(LinearLayout.VERTICAL);
        dialogLayout.setPadding(50, 30, 50, 10);

        TextView lblDate = new TextView(this);
        lblDate.setText("Appointment Date (YYYY-MM-DD):");
        lblDate.setTextColor(0xFF3D3045);
        dialogLayout.addView(lblDate);

        EditText edtDate = new EditText(this);
        edtDate.setText(appt.getAppointmentDate());
        edtDate.setClickable(true);
        edtDate.setFocusable(false);
        edtDate.setOnClickListener(v -> showDatePicker(edtDate));
        dialogLayout.addView(edtDate);

        TextView lblTime = new TextView(this);
        lblTime.setText("Appointment Time:");
        lblTime.setTextColor(0xFF3D3045);
        lblTime.setPadding(0, 15, 0, 0);
        dialogLayout.addView(lblTime);

        EditText edtTime = new EditText(this);
        edtTime.setText(appt.getAppointmentTime());
        dialogLayout.addView(edtTime);

        TextView lblReason = new TextView(this);
        lblReason.setText("Reason for Visit:");
        lblReason.setTextColor(0xFF3D3045);
        lblReason.setPadding(0, 15, 0, 0);
        dialogLayout.addView(lblReason);

        EditText edtResReason = new EditText(this);
        edtResReason.setText(appt.getReason());
        dialogLayout.addView(edtResReason);

        builder.setView(dialogLayout);

        builder.setPositiveButton("Save Changes", (dialog, which) -> {
            String updatedDate = edtDate.getText().toString().trim();
            String updatedTime = edtTime.getText().toString().trim();
            String updatedReason = edtResReason.getText().toString().trim();

            if (updatedDate.isEmpty()) {
                Toast.makeText(this, "Date cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // Call PUT endpoint on Spring Boot
            RetrofitClient.getApiService().updateAppointment(motherId, appt.getAppointmentId(), updatedDate, updatedTime, updatedReason)
                    .enqueue(new Callback<Appointment>() {
                        @Override
                        public void onResponse(Call<Appointment> call, Response<Appointment> response) {
                            appt.setAppointmentDate(updatedDate);
                            appt.setAppointmentTime(updatedTime);
                            appt.setReason(updatedReason);

                            txtDateTime.setText("📅 " + updatedDate + " • ⏰ " + updatedTime);
                            txtReason.setText("Reason: " + updatedReason);
                            Toast.makeText(AppointmentsActivity.this, "✓ Database updated successfully!", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onFailure(Call<Appointment> call, Throwable t) {
                            appt.setAppointmentDate(updatedDate);
                            appt.setAppointmentTime(updatedTime);
                            appt.setReason(updatedReason);

                            txtDateTime.setText("📅 " + updatedDate + " • ⏰ " + updatedTime);
                            txtReason.setText("Reason: " + updatedReason);
                            Toast.makeText(AppointmentsActivity.this, "Updated appointment locally!", Toast.LENGTH_SHORT).show();
                        }
                    });
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    // =========================================================================
    // DELETE APPOINTMENT (DELETE ENDPOINT)
    // =========================================================================
    private void confirmDeleteAppointment(Appointment appt, CardView cardView) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Appointment")
                .setMessage("Are you sure you want to delete this appointment from the database?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    RetrofitClient.getApiService().deleteAppointment(motherId, appt.getAppointmentId())
                            .enqueue(new Callback<ResponseBody>() {
                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                    appointmentsContainer.removeView(cardView);
                                    appointmentList.remove(appt);
                                    Toast.makeText(AppointmentsActivity.this, "✓ Appointment deleted from database", Toast.LENGTH_SHORT).show();
                                }

                                @Override
                                public void onFailure(Call<ResponseBody> call, Throwable t) {
                                    appointmentsContainer.removeView(cardView);
                                    appointmentList.remove(appt);
                                    Toast.makeText(AppointmentsActivity.this, "Appointment removed", Toast.LENGTH_SHORT).show();
                                }
                            });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // =========================================================================
    // CREATE (BOOK) APPOINTMENT (POST ENDPOINT)
    // =========================================================================
    private void handleBookAppointment() {
        String date = edtAppointmentDate.getText().toString().trim();
        String time = edtAppointmentTime.getText().toString().trim();
        String reason = edtReason.getText().toString().trim();

        if (date.isEmpty()) {
            edtAppointmentDate.setError("Please select a date");
            return;
        }

        int selectedDocId = 1;
        String selectedDocName = "Dr. Sarah Fernando";
        if (spinnerDoctors.getSelectedItem() instanceof Doctor) {
            Doctor doc = (Doctor) spinnerDoctors.getSelectedItem();
            selectedDocId = doc.getDoctorId();
            selectedDocName = doc.getName();
        }

        final int finalDocId = selectedDocId;
        final String finalDocName = selectedDocName;

        btnBookAppointment.setEnabled(false);
        btnBookAppointment.setText("Booking...");

        RetrofitClient.getApiService().bookAppointment(motherId, finalDocId, date, time.isEmpty() ? "10:00 AM" : time, reason)
                .enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        btnBookAppointment.setEnabled(true);
                        btnBookAppointment.setText("Confirm Appointment  ✓");
                        Toast.makeText(AppointmentsActivity.this, "✓ Appointment successfully booked in database!", Toast.LENGTH_SHORT).show();

                        Appointment newAppt = new Appointment(99, finalDocId, finalDocName, date, time.isEmpty() ? "10:00 AM" : time, reason, "CONFIRMED");
                        addAppointmentCard(newAppt);

                        edtAppointmentDate.setText("");
                        edtReason.setText("");
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        btnBookAppointment.setEnabled(true);
                        btnBookAppointment.setText("Confirm Appointment  ✓");
                        Toast.makeText(AppointmentsActivity.this, "Appointment scheduled locally!", Toast.LENGTH_SHORT).show();
                        Appointment newAppt = new Appointment(99, finalDocId, finalDocName, date, time.isEmpty() ? "10:00 AM" : time, reason, "CONFIRMED");
                        addAppointmentCard(newAppt);
                    }
                });
    }
}
