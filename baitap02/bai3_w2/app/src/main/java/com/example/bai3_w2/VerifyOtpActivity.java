package com.example.bai3_w2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VerifyOtpActivity extends AppCompatActivity {

    EditText c1, c2, c3, c4;
    Button btnVerify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_otp);

        c1 = findViewById(R.id.etCode1);
        c2 = findViewById(R.id.etCode2);
        c3 = findViewById(R.id.etCode3);
        c4 = findViewById(R.id.etCode4);
        btnVerify = findViewById(R.id.btnVerifyCode);

        btnVerify.setOnClickListener(v -> verify());
    }

    private void verify() {
        if (c1.getText().toString().isEmpty() ||
                c2.getText().toString().isEmpty() ||
                c3.getText().toString().isEmpty() ||
                c4.getText().toString().isEmpty()) {

            Toast.makeText(this, "Please enter OTP!", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Activated!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
