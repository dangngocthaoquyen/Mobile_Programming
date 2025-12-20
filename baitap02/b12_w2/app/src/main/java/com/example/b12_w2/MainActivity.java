package com.example.b12_w2;

import android.os.Bundle;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;


import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        ConstraintLayout bg = findViewById(R.id.constraintLayout1);

        ArrayList<Integer> backgrounds = new ArrayList<>();
        backgrounds.add(R.drawable.bg1);
        backgrounds.add(R.drawable.bg2);
        backgrounds.add(R.drawable.bg3);
        backgrounds.add(R.drawable.bg4);

        SwitchCompat sw = findViewById(R.id.switch1);
        sw.setOnCheckedChangeListener((button, isChecked) -> {
            if (isChecked) {
                Random random = new Random();
                int vitri = random.nextInt(backgrounds.size());
                bg.setBackgroundResource(backgrounds.get(vitri));

            } else {
                Random random = new Random();
                int vitri = random.nextInt(backgrounds.size());
                bg.setBackgroundResource(backgrounds.get(vitri));
            }
        });

    }
}