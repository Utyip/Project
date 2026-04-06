package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.Adapters.CrewAdapter;
import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.MissonControl;
import com.example.projrct2.Quarters;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;
import java.util.List;

public class MissionControlActivity extends AppCompatActivity {

    private MissonControl missionControl;
    private Quarters quarters;
    private Storage storage;
    private CrewListFragment crewListFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control);

        missionControl = Storage.getInstance().getMissionControl();
        quarters = Storage.getInstance().getQuarters();
        
        setupFragment();
        
        Button btnLaunch = findViewById(R.id.send_to_mission_button);
        if (btnLaunch != null) {
            btnLaunch.setOnClickListener(v -> launchMission());
        }
        
        setupNavigation();

        Button sendToMissionButton = findViewById(R.id.send_to_mission_button);
        sendToMissionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendToMission();
            }
        });

    }

    private void sendToMission() {
        if (crewListFragment == null) return;
        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select members first!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CrewMember member : selected) {
            Storage.getInstance().moveToMission(member.getId());
        }

        setupFragment();
        Toast.makeText(this, "Moved to Mission", Toast.LENGTH_SHORT).show();
    }

    private void setupFragment() {
        ArrayList<CrewMember> allMembers = quarters.getCrewMembers();
        // Mission control selection limit: 3
        crewListFragment = CrewListFragment.newInstance(allMembers, CrewAdapter.PAGE_MISSION, 3);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    private void launchMission() {
        if (crewListFragment == null) return;
        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.size() != 3) {
            Toast.makeText(this, "You must select exactly 3 members!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Move them to mission area
        for (CrewMember m : selected) {
            Storage.getInstance().moveToMission(m.getId());
        }

        missionControl.launchMission(selected.get(0), selected.get(1), selected.get(2));
        
        // After mission, call the update logic
        Storage.getInstance().onMissionFinished();

        setupFragment();
        Toast.makeText(this, "Mission Finished! Checking status...", Toast.LENGTH_LONG).show();
    }

    private void setupNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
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
                } else if (id == R.id.nav_stats) {
                    startActivity(new Intent(MissionControlActivity.this, StatsActivity.class));
                    finish();
                    return true;
                }
                return false;
            }
        });
    }
}