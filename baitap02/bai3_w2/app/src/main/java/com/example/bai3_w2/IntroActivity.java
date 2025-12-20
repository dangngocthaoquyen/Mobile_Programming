package com.example.bai3_w2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class IntroActivity extends AppCompatActivity {

    private Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        btnStart = findViewById(R.id.btnStart);

        // Animation fade-in khi mở Intro
        AlphaAnimation fade = new AlphaAnimation(0f, 1f);
        fade.setDuration(800);
        findViewById(android.R.id.content).startAnimation(fade);

        btnStart.setOnClickListener(v -> {
            if (isLoggedIn()) {
                // Nếu đã login → vào MainActivity
                startActivity(new Intent(IntroActivity.this, MainActivity.class));
            } else {
                // Nếu chưa login → vào LoginActivity
                startActivity(new Intent(IntroActivity.this, LoginActivity.class));
            }
            finish();
        });
    }

    // Kiểm tra đã đăng nhập chưa
    private boolean isLoggedIn() {
        SharedPreferences prefs = getSharedPreferences("USER", MODE_PRIVATE);
        return prefs.getBoolean("isLoggedIn", false);
    }
}
