package com.example.recipeebook;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {
    TextInputEditText etEmail, etPassword;
    CheckBox cbRemember;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRemember);

        SharedPreferences prefs = getSharedPreferences("app_prefs", MODE_PRIVATE);
        if (prefs.getBoolean("remember", false)) {
            etEmail.setText(prefs.getString("saved_email", ""));
            cbRemember.setChecked(true);
        }

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String email = String.valueOf(etEmail.getText()).trim();
            String pass = String.valueOf(etPassword.getText());

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email");
                return;
            }
            if (pass.length() < 6) {
                etPassword.setError("Password must be at least 6 characters");
                return;
            }
            if (email.equalsIgnoreCase(Session.email) && pass.equals(Session.password)) {
                SharedPreferences.Editor ed = prefs.edit();
                ed.putBoolean("remember", cbRemember.isChecked());
                ed.putString("saved_email", cbRemember.isChecked() ? email : "");
                ed.apply();
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.tvRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        findViewById(R.id.tvForgot).setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }
}