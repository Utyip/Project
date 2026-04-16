package com.example.projrct2.Screens;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projrct2.Adapters.CrewAdapter;
import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Fragments.CrewListFragment;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.example.projrct2.Threat.DustVader;
import com.example.projrct2.Threat.ElectroMan;
import com.example.projrct2.Threat.SeragornTheSmasher;
import com.example.projrct2.Threat.Threat;

import java.util.ArrayList;

public class FightActivity extends AppCompatActivity {

    private MissonControl missionControl;

    private CrewListFragment crewListFragment;
    private ImageView threatImage;
    private TextView threatNameText;
    private ProgressBar threatHPBar;
    private ProgressBar threatEnergyBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fight);

        missionControl = Storage.getInstance().getMissionControl();

        Button normalAttackButton = findViewById(R.id.normal_attack_button);
        Button specialAttackButton = findViewById(R.id.special_attack_button);
        Button abortMissionButton = findViewById(R.id.abort_mission_button);

        threatHPBar = findViewById(R.id.threat_hp_bar);
        threatEnergyBar = findViewById(R.id.threat_energy_bar);
        threatNameText = findViewById(R.id.threat_name_text);
        threatImage = findViewById(R.id.threatImage);


        abortMissionButton.setOnClickListener(v -> abortMission());

        updateThreatUI();
        setupFragment();
    }

    private void updateThreatUI() {
        Threat threat = missionControl.getCurrentThreat();
        if (threat == null) return;

        threatNameText.setText(threat.getName());
        
        // Set max values based on threat stats
        threatHPBar.setMax((int) threat.getMaxHp());
        threatHPBar.setProgress((int) threat.getHp());
        
        threatEnergyBar.setMax((int) threat.getMaxEnergy());
        threatEnergyBar.setProgress((int) threat.getEnergy());

        if (threat instanceof DustVader) {
            threatImage.setImageResource(R.drawable.sand);
        } else if (threat instanceof ElectroMan) {
            threatImage.setImageResource(R.drawable.electric);
        } else if (threat instanceof SeragornTheSmasher) {
            threatImage.setImageResource(R.drawable.smash);
        }
    }

    private void setupFragment() {
        ArrayList<CrewMember> members = missionControl.getCrewMembers();
        crewListFragment = CrewListFragment.newInstance(members, CrewAdapter.PAGE_FIGHT,1);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    public void abortMission() {
        missionControl.finishMission();
        finish();
    }
    public void specialAttack(View view) {
        executeTurn(true);
    }

    public void normalAttack(View view) {
        executeTurn(false);
    }
    //AI was used to create error messages
    private void executeTurn(boolean isSpecial) {
        //Get Selected Crew Member
        java.util.List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            android.widget.Toast.makeText(this, "Select a crew member first!", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }
        CrewMember actor = selected.get(0);
        Threat threat = missionControl.getCurrentThreat();

        //Player Action
        if (isSpecial) {
            if (actor.getEnergy() < 10) {
                android.widget.Toast.makeText(this, "Not enough energy for Special!", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }
            missionControl.specialAttack(actor, actor, threat);
            actor.setEnergy(actor.getEnergy() - 10);
        } else {
            if (actor.getEnergy() < 5) {
                android.widget.Toast.makeText(this, "Too tired to attack!", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }
            missionControl.normalAttack(actor, threat);
        }

        //Update UI & Check Win
        updateThreatUI();
        setupFragment();

        if (threat.getHp() <= 0) {
            android.widget.Toast.makeText(this, "VICTORY!", android.widget.Toast.LENGTH_LONG).show();
            missionControl.finishMission();
            actor.setVictories(actor.getVictories() + 1);
            finish();
            return;
        }

        //Threat Counter-Attack (Turn delay for effect)
        findViewById(R.id.normal_attack_button).setEnabled(false);
        threatImage.postDelayed(() -> {
            threat.attack(actor);
            updateThreatUI();
            setupFragment();
            findViewById(R.id.normal_attack_button).setEnabled(true);

            if (actor.getHp() <= 0) {
                android.widget.Toast.makeText(this, actor.getName() + " has fallen!", android.widget.Toast.LENGTH_SHORT).show();
            }
        }, 600);
    }
}