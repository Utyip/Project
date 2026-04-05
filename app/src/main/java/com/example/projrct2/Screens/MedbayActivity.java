package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.Medbay;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;
import java.util.List;

public class MedbayActivity extends AppCompatActivity {

    private Medbay medbay;
    private CrewListFragment crewListFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medbay);

        medbay = Storage.getInstance().getMedbay();

        setupFragment();

        Button btnHeal = findViewById(R.id.btnHeal);
        btnHeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                healSelectedMembers();
            }
        });

        setupNavigation();
    }

    private void setupFragment() {
        ArrayList<CrewMember> medbayMembers = medbay.getCrewMembers();
        crewListFragment = CrewListFragment.newInstance(new ArrayList<>(medbayMembers));
        
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commitAllowingStateLoss();
    }

    private void healSelectedMembers() {
        if (crewListFragment == null) return;

        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select members to heal first!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CrewMember member : selected) {
            medbay.healToLife(member);
        }

        setupFragment();
        Toast.makeText(this, "Selected members have been treated!", Toast.LENGTH_SHORT).show();
    }

    private void setupNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_medbay);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(MedbayActivity.this, MissionControlActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_quarters) {
                    startActivity(new Intent(MedbayActivity.this, QuartersActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_medbay) {
                    return true;
                } else if (id == R.id.nav_training) {
                    startActivity(new Intent(MedbayActivity.this, TrainingActivity.class));
                    finish();
                    return true;
                }
                return false;
            }
        });
    }
}