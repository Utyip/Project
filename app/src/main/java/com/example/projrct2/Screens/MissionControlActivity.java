package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.example.projrct2.Threat.DustVader;
import com.example.projrct2.Threat.ElectroMan;
import com.example.projrct2.Threat.SeragornTheSmasher;
import com.example.projrct2.Threat.Threat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;
import java.util.List;

public class MissionControlActivity extends AppCompatActivity {

    private MissonControl missionControl;
    private Quarters quarters;
    private Storage storage;
    private CrewListFragment crewListFragment;
    private ImageView threatImage;
    private TextView threatStats;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control);

        missionControl = Storage.getInstance().getMissionControl();
        quarters = Storage.getInstance().getQuarters();

        threatImage = findViewById(R.id.threatImage);
        threatStats = findViewById(R.id.threatStats);

        updateThreatUI();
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

    @Override
    protected void onResume() {
        super.onResume();
        updateThreatUI();
        if (crewListFragment != null) {
            crewListFragment.refresh();
        }
    }

    private void updateThreatUI() {
        Threat threat = missionControl.getCurrentThreat();
        if (threat == null) return;

        threatStats.setText(String.format("Name: %s\nHP: %.1f\nPower: %.1f\nEnergy: %.1f\n\nSpecial: %s\nDesc: %s",
                threat.getName(), threat.getHp(), threat.getPower(), threat.getEnergy(),
                threat.getSpecialAttackName(), threat.getSpecialPowerDescription()));

        if (threat instanceof DustVader) {
            threatImage.setImageResource(R.drawable.sand);
        } else if (threat instanceof ElectroMan) {
            threatImage.setImageResource(R.drawable.electric);
        } else if (threat instanceof SeragornTheSmasher) {
            threatImage.setImageResource(R.drawable.smash);
        }
    }

    private void sendToMission() {
        if (crewListFragment == null) return;
        List<CrewMember> selected = crewListFragment.getSelectedCrew();

        if (selected.size() < 2 || selected.size() > 5) {
            Toast.makeText(this, "You must select between 2 and 5 members to start a mission!", Toast.LENGTH_SHORT).show();
            return;
        }

        //
        for (CrewMember member : selected) {
            Storage.getInstance().moveToMission(member.getId());
        }

        // Navigate to FightActivity
        Intent intent = new Intent(this, FightActivity.class);
        startActivity(intent);
        
        Toast.makeText(this, "Mission Started! Entering Combat...", Toast.LENGTH_SHORT).show();
    }

    private void setupFragment() {
        ArrayList<CrewMember> allMembers = quarters.getCrewMembers();
        // Mission control selection limit: 5
        crewListFragment = CrewListFragment.newInstance(allMembers, CrewAdapter.PAGE_MISSION, 5);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    private void launchMission() {
        // Redundant since sendToMission now handles the transition
        sendToMission();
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
