package com.example.recipeebook;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class ForgotPasswordActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        TextInputEditText etEmail = findViewById(R.id.etEmail);

        findViewById(R.id.btnSend).setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email");
                return;
            }
            if (!email.equalsIgnoreCase(Session.email)) {
                etEmail.setError("No account found with this email");
                return;
            }
            Toast.makeText(this, "Recovery link sent to " + email, Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, ResetPasswordActivity.class));
        });
    }
}