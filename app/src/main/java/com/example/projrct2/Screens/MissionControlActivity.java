package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.MissonControl;
import com.example.projrct2.Quarters;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;

public class MissionControlActivity extends AppCompatActivity {

    private MissonControl missionControl;
    private Quarters quarters;
    private CrewListFragment crewListFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control);

        quarters = Storage.getInstance().getQuarters();
        setupFragment();
        setupNavigation();

    }

    private void setupFragment() {
        ArrayList<CrewMember> allMembers = quarters.getCrewMembers();
        crewListFragment = CrewListFragment.newInstance(allMembers, true, 4);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    private void setupNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(MissionControlActivity.this, MissionControlActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_home) {
                    return true;
                } else if (id == R.id.nav_quarters) {
                    startActivity(new Intent(MissionControlActivity.this, QuartersActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_medbay) {
                    startActivity(new Intent(MissionControlActivity.this, MedbayActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_training) {
                    startActivity(new Intent(MissionControlActivity.this, TrainingActivity.class));
                    finish();
                    return true;
                }
                return false;
            }
        });
    }

}