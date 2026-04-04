package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.Quarters;
import com.example.projrct2.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class QuartersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quarters);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_quarters);

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(QuartersActivity.this, SecondActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_quarters) {
                    return true;
                } else if (id == R.id.nav_medbay) {
                    startActivity(new Intent(QuartersActivity.this, MedbayActivity.class));
                    finish();
                    return true;
                }else if (id == R.id.nav_training) {
                    startActivity(new Intent(QuartersActivity.this, TrainingActivity.class));
                    finish();
                    return true;
                }
                return false;
            }
        });
    }
}