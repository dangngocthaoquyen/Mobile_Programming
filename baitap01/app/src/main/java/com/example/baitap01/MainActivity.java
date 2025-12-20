package com.example.baitap01;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "BAITAP";

    EditText edtArrayInput, edtStringInput;
    TextView tvArrayResult, tvStringResult;
    Button btnProcessArray, btnProcessString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        edtArrayInput = findViewById(R.id.edtArrayInput);
        edtStringInput = findViewById(R.id.edtStringInput);
        tvArrayResult = findViewById(R.id.tvArrayResult);
        tvStringResult = findViewById(R.id.tvStringResult);
        btnProcessArray = findViewById(R.id.btnProcessArray);
        btnProcessString = findViewById(R.id.btnProcessString);

        // ===== BÀI 4 =====
        btnProcessArray.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = edtArrayInput.getText().toString().trim();
                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập mảng số!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String[] parts = input.split(",");
                ArrayList<Integer> list = new ArrayList<>();
                for (String p : parts) {
                    try {
                        list.add(Integer.parseInt(p.trim()));
                    } catch (NumberFormatException e) {
                        Toast.makeText(MainActivity.this, "Có phần tử không hợp lệ!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                ArrayList<Integer> even = new ArrayList<>();
                ArrayList<Integer> odd = new ArrayList<>();
                for (int n : list) {
                    if (n % 2 == 0) even.add(n);
                    else odd.add(n);
                }

                Log.d(TAG, "Số chẵn: " + even);
                Log.d(TAG, "Số lẻ: " + odd);

                tvArrayResult.setText("Số chẵn: " + even + "\nSố lẻ: " + odd);
            }
        });

        // ===== BÀI 5 =====
        btnProcessString.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s = edtStringInput.getText().toString().trim();

                if (s.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập chuỗi!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Đảo ngược thứ tự các từ trong chuỗi
                String[] words = s.split("\\s+");
                StringBuilder reversed = new StringBuilder();

                for (int i = words.length - 1; i >= 0; i--) {
                    reversed.append(words[i].toUpperCase());
                    if (i > 0) reversed.append(" ");
                }

                String result = reversed.toString();

                // In ra TextView
                tvStringResult.setText("Chuỗi đảo ngược & in hoa: " + result);

                // In ra Toast
                Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();

                // Ghi vào Logcat để kiểm tra
                Log.d(TAG, "Chuỗi đảo ngược & in hoa: " + result);
            }
        });
    }
}
