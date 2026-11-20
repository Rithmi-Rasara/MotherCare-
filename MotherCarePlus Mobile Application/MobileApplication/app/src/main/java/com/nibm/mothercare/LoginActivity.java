package com.nibm.mothercare;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText edtEmail;
    private TextInputEditText edtPassword;
    private MaterialButton btnLogin;
    private TextView txtSignUp;
    private TextView txtForgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Light mode: theme handles the status bar colour (#F3E8FF lavender)

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // ── View bindings ──────────────────────────────────────────────
        edtEmail          = findViewById(R.id.edtEmail);
        edtPassword       = findViewById(R.id.edtPassword);
        btnLogin          = findViewById(R.id.btnLogin);
        txtSignUp         = findViewById(R.id.txtSignUp);
        txtForgotPassword = findViewById(R.id.txtForgotPassword);

        View         logoBadge    = findViewById(R.id.logoBadge);
        TextView     txtWelcome   = findViewById(R.id.txtWelcome);
        TextView     txtSubtitle  = findViewById(R.id.txtSubtitleNew);
        LinearLayout loginCard    = findViewById(R.id.loginCard);
        View         orbTopRight  = findViewById(R.id.orbTopRight);
        View         orbBottomLeft= findViewById(R.id.orbBottomLeft);
        View         orbMidRight  = findViewById(R.id.orbMidRight);

        // ── Entrance animations ────────────────────────────────────────
        Animation logoPop    = AnimationUtils.loadAnimation(this, R.anim.login_logo_pop);
        Animation textEnter  = AnimationUtils.loadAnimation(this, R.anim.login_text_enter);
        Animation cardEnter  = AnimationUtils.loadAnimation(this, R.anim.login_card_enter);
        Animation orbPulse   = AnimationUtils.loadAnimation(this, R.anim.login_orb_pulse);
        Animation orbPulse2  = AnimationUtils.loadAnimation(this, R.anim.login_orb_pulse);
        Animation orbPulse3  = AnimationUtils.loadAnimation(this, R.anim.login_orb_pulse);

        // Offset orb animations so they don't sync exactly
        orbPulse2.setStartOffset(600);
        orbPulse3.setStartOffset(1200);

        logoBadge.startAnimation(logoPop);
        txtWelcome.startAnimation(textEnter);
        txtSubtitle.startAnimation(textEnter);
        loginCard.startAnimation(cardEnter);
        orbTopRight.startAnimation(orbPulse);
        orbBottomLeft.startAnimation(orbPulse2);
        orbMidRight.startAnimation(orbPulse3);

        // ── Button / link listeners ────────────────────────────────────
        btnLogin.setOnClickListener(v -> {
            // Small press animation
            v.animate().scaleX(0.96f).scaleY(0.96f).setDuration(80)
                    .withEndAction(() -> v.animate().scaleX(1f).scaleY(1f).setDuration(80).start())
                    .start();
            loginUser();
        });

        txtSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MotherRegistrationActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        txtForgotPassword.setOnClickListener(v -> Toast.makeText(
                LoginActivity.this,
                "Forgot password feature coming soon",
                Toast.LENGTH_SHORT
        ).show());
    }

    // ── Login logic ────────────────────────────────────────────────────

    private void loginUser() {
        String email = edtEmail.getText() == null
                ? ""
                : edtEmail.getText().toString().trim();
        String password = edtPassword.getText() == null
                ? ""
                : edtPassword.getText().toString();

        if (TextUtils.isEmpty(email)) {
            edtEmail.setError("Please enter your email");
            edtEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            edtPassword.setError("Please enter your password");
            edtPassword.requestFocus();
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("Signing in…");

        LoginRequest request = new LoginRequest(email, password);
        Call<LoginResponse> call = RetrofitClient.getApiService().login(request);

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                btnLogin.setEnabled(true);
                btnLogin.setText("Sign In");

                if (response.isSuccessful() && response.body() != null) {

                    LoginResponse result = response.body();

                    if (result.isSuccess() && result.getUser() != null) {

                        User user = result.getUser();

                        Toast.makeText(
                                LoginActivity.this,
                                "Welcome " + user.getName(),
                                Toast.LENGTH_SHORT
                        ).show();

                        openDashboard(user);

                    } else {

                        String message = result.getMessage();

                        if (message == null || message.isEmpty()) {
                            message = "Login failed";
                        }

                        Toast.makeText(
                                LoginActivity.this,
                                message,
                                Toast.LENGTH_LONG
                        ).show();
                    }

                } else {

                    String message = "Server error: HTTP " + response.code();

                    try {
                        if (response.errorBody() != null) {

                            String errorJson = response.errorBody().string();

                            LoginResponse errorResponse =
                                    new com.google.gson.Gson().fromJson(
                                            errorJson,
                                            LoginResponse.class
                                    );

                            if (errorResponse != null
                                    && errorResponse.getMessage() != null
                                    && !errorResponse.getMessage().isEmpty()) {

                                message = errorResponse.getMessage();
                            }
                        }
                    } catch (Exception e) {
                        message = "Server error: HTTP " + response.code();
                    }

                    Toast.makeText(
                            LoginActivity.this,
                            message,
                            Toast.LENGTH_LONG
                    ).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                btnLogin.setEnabled(true);
                btnLogin.setText("Sign In");
                ConnectionErrorDialog.show(
                        LoginActivity.this,
                        t.getMessage(),
                        () -> loginUser()   // Retry: re-run login
                );
            }
        });
    }

    // ── Navigation ─────────────────────────────────────────────────────

    private void openDashboard(User user) {

        Intent intent;

        switch (user.getRole()) {

            case "MOTHER":
                intent = new Intent(
                        LoginActivity.this,
                        MotherDashboardActivity.class
                );
                break;

            case "MIDWIFE":
                intent = new Intent(
                        LoginActivity.this,
                        MidwifeDashboardActivity.class
                );
                break;

            case "DOCTOR":
                Toast.makeText(
                        LoginActivity.this,
                        "Doctor dashboard coming soon",
                        Toast.LENGTH_SHORT
                ).show();
                return;

            case "ADMIN":
                Toast.makeText(
                        LoginActivity.this,
                        "Admin dashboard coming soon",
                        Toast.LENGTH_SHORT
                ).show();
                return;

            default:
                Toast.makeText(
                        LoginActivity.this,
                        "Unknown user role",
                        Toast.LENGTH_SHORT
                ).show();
                return;
        }

        intent.putExtra("user_id", user.getUserId());
        intent.putExtra("name",    user.getName());
        intent.putExtra("email",   user.getEmail());
        intent.putExtra("role",    user.getRole());

        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}
