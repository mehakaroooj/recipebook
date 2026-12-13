package com.example.recipeebook;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class ResetPasswordActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        TextInputEditText etNew = findViewById(R.id.etNewPass);
        TextInputEditText etConfirm = findViewById(R.id.etConfirm);

        findViewById(R.id.btnReset).setOnClickListener(v -> {
            String p = etNew.getText().toString();
            if (p.length() < 6) {
                etNew.setError("Minimum 6 characters");
                return;
            }
            if (!p.equals(etConfirm.getText().toString())) {
                etConfirm.setError("Passwords do not match");
                return;
            }
            Session.password = p;
            Toast.makeText(this, "Password updated. Please log in.", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        });
    }
}