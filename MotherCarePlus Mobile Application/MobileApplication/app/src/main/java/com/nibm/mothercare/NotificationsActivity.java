package com.nibm.mothercare;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotificationsActivity extends AppCompatActivity {

    private ImageView btnBack;
    private LinearLayout notificationsContainer;
    private int motherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        motherId = getIntent().getIntExtra("user_id", 1);
        btnBack = findViewById(R.id.btnBack);
        notificationsContainer = findViewById(R.id.notificationsContainer);

        btnBack.setOnClickListener(v -> finish());

        loadNotifications();
    }

    private void loadNotifications() {
        notificationsContainer.removeAllViews();
        RetrofitClient.getApiService().getNotifications(motherId).enqueue(new Callback<List<NotificationItem>>() {
            @Override
            public void onResponse(Call<List<NotificationItem>> call, Response<List<NotificationItem>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    for (NotificationItem n : response.body()) {
                        addNotificationCard(n);
                    }
                } else {
                    addDefaultNotifications();
                }
            }

            @Override
            public void onFailure(Call<List<NotificationItem>> call, Throwable t) {
                addDefaultNotifications();
            }
        });
    }

    private void addDefaultNotifications() {
        addNotificationCard(new NotificationItem(1, "Upcoming Clinic Appointment", "Your appointment with Dr. Sarah Fernando is scheduled for 12 October at 10:30 AM.", "APPOINTMENT", "2026-10-08", false));
        addNotificationCard(new NotificationItem(2, "Vaccination Reminder 💉", "Tetanus Toxoid (TT) Dose 2 is due next week. Please bring your pregnancy card.", "VACCINE", "2026-10-06", false));
        addNotificationCard(new NotificationItem(3, "Midwife Home Visit Scheduled 🏡", "Public Health Midwife Sunethra will visit for routine checkup on Thursday.", "VISIT", "2026-10-03", true));
        addNotificationCard(new NotificationItem(4, "Stay Hydrated Today! 💧", "Drinking 2.5 liters of clean water daily helps maintain amniotic fluid levels.", "TIP", "2026-10-01", true));
    }

    private void addNotificationCard(NotificationItem n) {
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

        // Header: Title + Type
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView txtTitle = new TextView(this);
        txtTitle.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        txtTitle.setText(n.getTitle());
        txtTitle.setTextColor(0xFF3D3045);
        txtTitle.setTextSize(15);
        txtTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        header.addView(txtTitle);

        TextView txtType = new TextView(this);
        txtType.setText(" " + n.getType() + " ");
        txtType.setTextColor(0xFF985AB5);
        txtType.setTextSize(11);
        txtType.setTypeface(null, android.graphics.Typeface.BOLD);
        txtType.setBackgroundResource(R.drawable.quick_action_background);
        header.addView(txtType);
        layout.addView(header);

        // Message
        TextView txtMsg = new TextView(this);
        txtMsg.setText(n.getMessage());
        txtMsg.setTextColor(0xFF6E5F73);
        txtMsg.setTextSize(13);
        txtMsg.setLineSpacing(3, 1.0f);
        txtMsg.setPadding(0, 10, 0, 0);
        layout.addView(txtMsg);

        // Date
        if (n.getCreatedAt() != null) {
            TextView txtDate = new TextView(this);
            txtDate.setText("Received: " + n.getCreatedAt());
            txtDate.setTextColor(0xFFA193A7);
            txtDate.setTextSize(11);
            txtDate.setPadding(0, 8, 0, 0);
            layout.addView(txtDate);
        }

        card.addView(layout);
        notificationsContainer.addView(card);
    }
}
