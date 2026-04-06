package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.Adapters.CrewAdapter;
import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;

public class StatsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        setupGlobalStats();
        setupFragment();
        setupNavigation();
    }

    private void setupGlobalStats() {
        TextView tvTotalMissions = findViewById(R.id.tvTotalMissions);
        TextView tvTotalDeaths = findViewById(R.id.tvTotalDeaths);

        int missions = MissonControl.getTotalColonyMissions();
        int deaths = Storage.getInstance().getTotalDeaths();

        tvTotalMissions.setText("Total Colony Missions: " + missions);
        tvTotalDeaths.setText("Total Crew Deaths: " + deaths);
    }

    private void setupFragment() {
        ArrayList<CrewMember> allMembers = Storage.getInstance().getAllMembersList();
        CrewListFragment fragment = CrewListFragment.newInstance(allMembers, CrewAdapter.PAGE_STATS, -1);
        
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void setupNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_stats);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(StatsActivity.this, MissionControlActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_quarters) {
                    startActivity(new Intent(StatsActivity.this, QuartersActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_medbay) {
                    startActivity(new Intent(StatsActivity.this, MedbayActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_training) {
                    startActivity(new Intent(StatsActivity.this, TrainingActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_stats) {
                    return true;
                }
                return false;
            }
        });
    }
}