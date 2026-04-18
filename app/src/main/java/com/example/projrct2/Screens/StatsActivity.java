package com.example.projrct2.Screens;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.Adapters.CrewAdapter;
import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.GameState;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.gson.Gson;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class StatsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        setupGlobalStats();
        setupFragment();
        setupNavigation();

        Button btnSaveGame = findViewById(R.id.btnSaveGame);
        btnSaveGame.setOnClickListener(v -> saveGame());
    }

    private void saveGame() {
        Storage storage = Storage.getInstance();
        GameState state = new GameState();
        state.totalMissions = MissonControl.getTotalColonyMissions();
        state.totalDeaths = storage.getTotalDeaths();
        state.idCounter = CrewMember.idCounter;

        for (CrewMember m : storage.getQuarters().getCrewMembers()) {
            state.quartersMembers.add(new GameState.MemberData(m));
        }
        for (CrewMember m : storage.getMedbay().getCrewMembers()) {
            state.medbayMembers.add(new GameState.MemberData(m));
        }
        for (CrewMember m : storage.getTrainingArea().getCrewMembers()) {
            state.trainingMembers.add(new GameState.MemberData(m));
        }
        for (CrewMember m : storage.getMissionControl().getCrewMembers()) {
            state.missionMembers.add(new GameState.MemberData(m));
        }

        Gson gson = new Gson();
        String json = gson.toJson(state);

        try (FileOutputStream fos = openFileOutput("savegame.json", Context.MODE_PRIVATE)) {
            fos.write(json.getBytes());
            Toast.makeText(this, "Game Saved Successfully!", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to Save Game", Toast.LENGTH_SHORT).show();
        }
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
