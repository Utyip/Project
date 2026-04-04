package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class TrainingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_training);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_training);

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(TrainingActivity.this, SecondActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_quarters) {
                    startActivity(new Intent(TrainingActivity.this, QuartersActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_medbay) {
                    startActivity(new Intent(TrainingActivity.this, MedbayActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_training) {
                    return true;
                }
                return false;
            }
        });
    }
}