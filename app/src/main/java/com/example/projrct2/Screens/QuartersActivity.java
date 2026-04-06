package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.Adapters.CrewAdapter;
import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.CrewMembers.Engineer;
import com.example.projrct2.CrewMembers.Medic;
import com.example.projrct2.CrewMembers.Scientist;
import com.example.projrct2.CrewMembers.Soldier;
import com.example.projrct2.CrewMembers.Wizard;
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

        Button btnRecruitMember = findViewById(R.id.btnRecruitMember);
        btnRecruitMember.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRecruitDialog();
            }
        });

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

    private void showRecruitDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Recruit New Member");

        // Set up the layout for the dialog
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        // Input for name
        final EditText input = new EditText(this);
        input.setHint("Enter Character Name");
        layout.addView(input);

        // Selection for specialization
        final RadioGroup group = new RadioGroup(this);
        group.setOrientation(RadioGroup.VERTICAL);
        group.setPadding(0, 20, 0, 0);

        RadioButton rbSoldier = new RadioButton(this);
        rbSoldier.setText("Soldier");
        rbSoldier.setId(View.generateViewId());
        group.addView(rbSoldier);

        RadioButton rbEngineer = new RadioButton(this);
        rbEngineer.setText("Engineer");
        rbEngineer.setId(View.generateViewId());
        group.addView(rbEngineer);

        RadioButton rbScientist = new RadioButton(this);
        rbScientist.setText("Scientist");
        rbScientist.setId(View.generateViewId());
        group.addView(rbScientist);

        RadioButton rbWizard = new RadioButton(this);
        rbWizard.setText("Wizard");
        rbWizard.setId(View.generateViewId());
        group.addView(rbWizard);

        RadioButton rbMedic = new RadioButton(this);
        rbMedic.setText("Medic");
        rbMedic.setId(View.generateViewId());
        group.addView(rbMedic);

        rbSoldier.setChecked(true);
        layout.addView(group);

        builder.setView(layout);

        // Set up the buttons
        builder.setPositiveButton("Recruit", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
                return;
            }

            CrewMember newMember;
            int selectedId = group.getCheckedRadioButtonId();
            if (selectedId == rbSoldier.getId()) {
                newMember = Soldier.createSoldier(name);
            } else if (selectedId == rbEngineer.getId()) {
                newMember = Engineer.createEngineer(name);
            } else if (selectedId == rbWizard.getId()) {
                newMember = Wizard.createWizard(name);
            } else if (selectedId == rbMedic.getId()) {
                newMember = Medic.createMedic(name);
            } else {
                newMember = Scientist.createScientist(name);
            }

            Storage.getInstance().recruitMember(newMember);
            setupFragment();
            Toast.makeText(this, name + " recruited!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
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
