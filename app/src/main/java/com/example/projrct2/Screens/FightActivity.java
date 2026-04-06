package com.example.projrct2.Screens;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Threat.Threat;

import java.util.ArrayList;

public class FightActivity extends AppCompatActivity {

    private MissonControl missionControl;

    private CrewListFragment crewListFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fight);

        missionControl = new MissonControl();

        Button normalAttackButton = findViewById(R.id.normal_attack_button);
        Button specialAttackButton = findViewById(R.id.special_attack_button);
        Button abortMissionButton = findViewById(R.id.abort_mission_button);

        ProgressBar threatHPBar = findViewById(R.id.threat_hp_bar);
        ProgressBar threatEnergyBar = findViewById(R.id.threat_energy_bar);

        abortMissionButton.setOnClickListener(v -> abortMission());


    }


    private void setupFragment() {
        ArrayList<CrewMember> members = missionControl.getCrewMembers();
        crewListFragment = CrewListFragment.newInstance(members);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    public void abortMission() {
        missionControl.runAway();
    }

    public void normalAttack(CrewMember crewMember, Threat threat) {
        missionControl.normalAttack(crewMember, threat);
    }





}
