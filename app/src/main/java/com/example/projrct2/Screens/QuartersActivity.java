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
import com.example.projrct2.Quarters;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;
import java.util.List;

public class QuartersActivity extends AppCompatActivity {

    private Quarters quarters;
    private CrewListFragment crewListFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quarters);

        quarters = Storage.getInstance().getQuarters();

        setupFragment();

        Button btnRest = findViewById(R.id.btnRest);
        btnRest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restSelectedMembers();
            }
        });

        Button btnSendToMedbay = findViewById(R.id.btnSendToMedbay);
        btnSendToMedbay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendToMedbay();
            }
        });

        Button btnSendToTraining = findViewById(R.id.btnSendToTraining);
        btnSendToTraining.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendToTraining();
            }
        });

        setupNavigation();
    }

    private void setupFragment() {
        ArrayList<CrewMember> members = quarters.getCrewMembers();
        crewListFragment = CrewListFragment.newInstance(members, CrewAdapter.PAGE_QUARTERS, -1);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    private void restSelectedMembers() {
        if (crewListFragment == null) return;
        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select members first!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CrewMember member : selected) {
            member.restoreStats();
        }
        setupFragment();
        Toast.makeText(this, "Selected members rested!", Toast.LENGTH_SHORT).show();
    }

    private void sendToMedbay() {
        if (crewListFragment == null) return;
        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select members first!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CrewMember member : selected) {
            Storage.getInstance().moveToMedbay(member.getId());
        }

        setupFragment();
        Toast.makeText(this, "Moved to Medbay", Toast.LENGTH_SHORT).show();
    }

    private void sendToTraining() {
        if (crewListFragment == null) return;
        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select members first!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CrewMember member : selected) {
            Storage.getInstance().moveToTraining(member.getId());
        }

        setupFragment();
        Toast.makeText(this, "Moved to Training area", Toast.LENGTH_SHORT).show();
    }

    private void setupNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_quarters);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(QuartersActivity.this, MissionControlActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_quarters) {
                    return true;
                } else if (id == R.id.nav_medbay) {
                    startActivity(new Intent(QuartersActivity.this, MedbayActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_training) {
                    startActivity(new Intent(QuartersActivity.this, TrainingActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_stats) {
                    startActivity(new Intent(QuartersActivity.this, StatsActivity.class));
                    finish();
                    return true;
                }
                return false;
            }
        });
    }
}