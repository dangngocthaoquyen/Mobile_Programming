package com.example.bai3_w2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bai3_w2.api.APIService;
import com.example.bai3_w2.api.RetrofitClient;
import com.example.bai3_w2.model.User;

import java.util.List;   // ⬅⬅⬅ IMPORT QUAN TRỌNG

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword;
    private ImageButton btnLogin;
    private TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, SignupActivity.class)));

        btnLogin.setOnClickListener(v -> loginNow());
    }

    private void loginNow() {

        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Enter username and password!", Toast.LENGTH_SHORT).show();
            return;
        }

        APIService api = RetrofitClient.getInstance().create(APIService.class);

        api.getUsers().enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {

                if (!response.isSuccessful()) {
                    Toast.makeText(LoginActivity.this, "Server error!", Toast.LENGTH_SHORT).show();
                    return;
                }

                List<User> list = response.body();

                boolean matched = false;

                for (User u : list) {
                    if (u.getUsername().equals(username) && u.getPassword().equals(password)) {

                        matched = true;

                        SharedPreferences prefs = getSharedPreferences("USER", MODE_PRIVATE);
                        prefs.edit()
                                .putBoolean("isLoggedIn", true)
                                .putString("name", u.getName())
                                .putString("email", u.getEmail())
                                .putString("avatar", u.getAvatar())
                                .apply();

                        Toast.makeText(LoginActivity.this, "Login success!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginActivity.this, MainActivity.class));
                        finish();
                        break;
                    }
                }

                if (!matched) {
                    Toast.makeText(LoginActivity.this,
                            "Wrong username or password!",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Network error!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
