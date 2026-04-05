package com.example.projrct2.Screens;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Threat.Threat;

public class FightActivity extends AppCompatActivity {

    private MissonControl missionControl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fight);

        missionControl = new MissonControl();

        Button normalAttackButton = findViewById(R.id.normal_attack_button);
        Button specialAttackButton = findViewById(R.id.special_attack_button);
        Button abortMissionButton = findViewById(R.id.abort_mission_button);

        abortMissionButton.setOnClickListener(v -> abortMission());

    }



    public void abortMission() {
        missionControl.runAway();
    }

}
