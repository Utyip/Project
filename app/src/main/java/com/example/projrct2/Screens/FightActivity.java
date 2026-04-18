package com.example.projrct2.Screens;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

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
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.example.projrct2.Threat.DustVader;
import com.example.projrct2.Threat.ElectroMan;
import com.example.projrct2.Threat.SeragornTheSmasher;
import com.example.projrct2.Threat.Threat;

import java.util.ArrayList;
import java.util.List;

public class FightActivity extends AppCompatActivity {

    private MissonControl missionControl;
    private CrewListFragment crewListFragment;
    private ImageView threatImage;
    private TextView threatNameText;
    private ProgressBar threatHPBar;
    private ProgressBar threatEnergyBar;
    private TextView tvThreatCurrentHP, tvThreatMaxHP, tvThreatCurrentEnergy, tvThreatMaxEnergy;
    private TextView tvThreatPower, tvThreatSpecialName, tvMonsterActionLog;
    private View threatOverlay;
    private Button normalAttackButton;
    private Button specialAttackButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fight);

        missionControl = Storage.getInstance().getMissionControl();

        normalAttackButton = findViewById(R.id.normal_attack_button);
        specialAttackButton = findViewById(R.id.special_attack_button);
        Button abortMissionButton = findViewById(R.id.abort_mission_button);

        threatHPBar = findViewById(R.id.threat_hp_bar);
        threatEnergyBar = findViewById(R.id.threat_energy_bar);
        threatNameText = findViewById(R.id.threat_name_text);
        threatImage = findViewById(R.id.threatImage);

        tvThreatCurrentHP = findViewById(R.id.tvThreatCurrentHP);
        tvThreatMaxHP = findViewById(R.id.tvThreatMaxHP);
        tvThreatCurrentEnergy = findViewById(R.id.tvThreatCurrentEnergy);
        tvThreatMaxEnergy = findViewById(R.id.tvThreatMaxEnergy);
        
        tvThreatPower = findViewById(R.id.tvThreatPower);
        tvThreatSpecialName = findViewById(R.id.tvThreatSpecialName);
        tvMonsterActionLog = findViewById(R.id.tvMonsterActionLog);

        threatOverlay = findViewById(R.id.threatOverlay);

        abortMissionButton.setOnClickListener(v -> abortMission());
        specialAttackButton.setOnClickListener(this::specialAttack);
        normalAttackButton.setOnClickListener(this::normalAttack);

        updateThreatUI();
        setupFragment();
        updateButtons(null);
    }

    private void updateThreatUI() {
        Threat threat = missionControl.getCurrentThreat();
        if (threat == null) return;

        threatNameText.setText(threat.getName() + (threat.skipTurns > 0 ? " (Frozen)" : ""));
        threatHPBar.setMax((int) threat.getMaxHp());
        threatHPBar.setProgress((int) threat.getHp());
        threatEnergyBar.setMax((int) threat.getMaxEnergy());
        threatEnergyBar.setProgress((int) threat.getEnergy());

        tvThreatCurrentHP.setText("HP: " + (int) threat.getHp());
        tvThreatMaxHP.setText(String.valueOf((int) threat.getMaxHp()));
        tvThreatCurrentEnergy.setText("Energy: " + (int) threat.getEnergy());
        tvThreatMaxEnergy.setText(String.valueOf((int) threat.getMaxEnergy()));
        
        tvThreatPower.setText("Power: " + (int) threat.getPower());
        tvThreatSpecialName.setText("Special: " + threat.getSpecialAttackName());

        if (threat instanceof DustVader) {
            threatImage.setImageResource(R.drawable.sand);
        } else if (threat instanceof ElectroMan) {
            threatImage.setImageResource(R.drawable.electric);
        } else if (threat instanceof SeragornTheSmasher) {
            threatImage.setImageResource(R.drawable.smash);
        }

        // Persistent Frozen Effect (Blue Overlay)
        if (threat.skipTurns > 0) {
            threatOverlay.setVisibility(View.VISIBLE);
            threatOverlay.setBackgroundColor(Color.parseColor("#800000FF")); 
        } else {
            if (threatOverlay.getVisibility() == View.VISIBLE && 
                threatOverlay.getBackground() != null && 
                ((android.graphics.drawable.ColorDrawable)threatOverlay.getBackground()).getColor() == Color.parseColor("#800000FF")) {
                threatOverlay.setVisibility(View.GONE);
            }
        }
    }

    private void setupFragment() {
        ArrayList<CrewMember> members = missionControl.getCrewMembers();
        crewListFragment = CrewListFragment.newInstance(members, CrewAdapter.PAGE_FIGHT, 1);
        crewListFragment.setOnMemberSelectedListener((member, isSelected) -> {
            if (isSelected) {
                updateButtons(member);
            } else {
                updateButtons(null);
            }
        });
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, crewListFragment)
                .commit();
    }

    private void updateButtons(CrewMember member) {
        if (member == null) {
            normalAttackButton.setText("Attack (15 E)");
            specialAttackButton.setText("Special (30 E)");
            return;
        }

        String normalText = "Attack (15 E)";
        String specialText = "Special (30 E)";

        if (member instanceof Medic) {
            normalText = "Heal (20 E)";
            specialText = "Revive (30 E)";
        } else if (member instanceof Engineer) {
            specialText = "Give Energy (30 E)";
        } else if (member instanceof Scientist) {
            specialText = "Scan (" + ((Scientist) member).getSpecialUsesRemaining() + ") (30 E)";
        } else if (member instanceof Soldier) {
            specialText = "Super Attack (30 E)";
        } else if (member instanceof Wizard) {
            specialText = "Freeze (30 E)";
        }

        normalAttackButton.setText(normalText);
        specialAttackButton.setText(specialText);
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

    private void executeTurn(boolean isSpecial) {
        List<CrewMember> selected = crewListFragment.getSelectedCrew();
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select a crew member first!", Toast.LENGTH_SHORT).show();
            return;
        }
        CrewMember actor = selected.get(0);
        Threat threat = missionControl.getCurrentThreat();

        if (isSpecial) {
            if (actor.getEnergy() < 3) {
                Toast.makeText(this, "Not enough energy!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (actor instanceof Engineer || actor instanceof Medic) {
                showTargetSelectionModal(actor, true);
                return; 
            } else if (actor instanceof Scientist) {
                if (((Scientist) actor).getSpecialUsesRemaining() <= 0) {
                    Toast.makeText(this, "No scans left this fight!", Toast.LENGTH_SHORT).show();
                    return;
                }
                missionControl.specialAttack(actor, null, threat);
            } else {
                missionControl.specialAttack(actor, null, threat);
            }
        } else {
            if (actor.getEnergy() < 1) {
                Toast.makeText(this, "Too tired!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (actor instanceof Medic) {
                showTargetSelectionModal(actor, false);
                return;
            }
            missionControl.normalAttack(actor, threat);
        }

        // Damage effect on Threat (Red Flash)
        flashThreatOverlay(Color.parseColor("#80FF0000"));

        onTurnFinished(actor);
    }

    private void showTargetSelectionModal(CrewMember actor, boolean isSpecial) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_target_selection, null);
        builder.setView(dialogView);

        TextView tvTitle = dialogView.findViewById(R.id.tvDialogTitle);
        tvTitle.setText(isSpecial ? "Select Target for Special" : "Select Target for Heal");

        androidx.recyclerview.widget.RecyclerView rvTargets = dialogView.findViewById(R.id.rvTargetList);
        rvTargets.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        
        // Members in the fight
        ArrayList<CrewMember> allMembersInFight = new ArrayList<>(missionControl.getCrewMembers());
        ArrayList<CrewMember> targets = new ArrayList<>();

        // Logic for filtering targets
        if (isSpecial && actor instanceof Medic) {
            // Revive only shows dead people
            for (CrewMember m : allMembersInFight) {
                if (m.getHp() <= 0) targets.add(m);
            }
            if (targets.isEmpty()) {
                Toast.makeText(this, "No fallen members to revive!", Toast.LENGTH_SHORT).show();
                return;
            }
        } else {
            targets.addAll(allMembersInFight);
        }

        CrewAdapter targetAdapter = new CrewAdapter(targets);
        targetAdapter.setPageType(CrewAdapter.PAGE_FIGHT);
        targetAdapter.setMaxSelection(1);
        targetAdapter.setTargetSelection(true);
        rvTargets.setAdapter(targetAdapter);

        AlertDialog dialog = builder.create();
        dialogView.findViewById(R.id.btnConfirmSelection).setOnClickListener(v -> {
            List<CrewMember> selectedTargets = targetAdapter.getSelectedMembers();
            if (selectedTargets.isEmpty()) {
                Toast.makeText(this, "Select a target!", Toast.LENGTH_SHORT).show();
                return;
            }
            CrewMember target = selectedTargets.get(0);
            
            if (isSpecial) {
                missionControl.specialAttack(actor, target, missionControl.getCurrentThreat());
            } else if (actor instanceof Medic) {
                missionControl.medicHeal(actor, target);
            }
            
            dialog.dismiss();
            onTurnFinished(actor);
        });

        dialog.show();
    }

    private void flashThreatOverlay(int color) {
        threatOverlay.setBackgroundColor(color);
        threatOverlay.setVisibility(View.VISIBLE);
        threatOverlay.postDelayed(() -> {
            Threat threat = missionControl.getCurrentThreat();
            if (threat != null && threat.skipTurns > 0) {
                threatOverlay.setBackgroundColor(Color.parseColor("#800000FF"));
            } else {
                threatOverlay.setVisibility(View.GONE);
            }
        }, 600);
    }

    private void onTurnFinished(CrewMember actor) {
        updateThreatUI();
        crewListFragment.clearSelection();
        crewListFragment.refresh();
        updateButtons(null);

        Threat threat = missionControl.getCurrentThreat();
        if (threat.getHp() <= 0) {
            Toast.makeText(this, "VICTORY!", Toast.LENGTH_LONG).show();
            missionControl.finishMission();
            actor.setVictories(actor.getVictories() + 1);
            finish();
            return;
        }

        // Threat Counter-Attack
        normalAttackButton.setEnabled(false);
        specialAttackButton.setEnabled(false);
        tvMonsterActionLog.setText("Threat is thinking...");
        
        threatImage.postDelayed(() -> {
            if (threat.skipTurns > 0) {
                 threat.attack(actor, missionControl.getCrewMembers()); 
                 updateThreatUI();
                 tvMonsterActionLog.setText("Threat is Frozen!");
            } else {
                threat.attack(actor, missionControl.getCrewMembers());
                updateThreatUI();
                
                String log = threat.getLastAction() + " (Cost: " + threat.getLastActionCost() + ")";
                tvMonsterActionLog.setText("Threat used: " + log);
                
                if (threat.getLastAction().equals("Normal Attack")) {
                    crewListFragment.flashDamage(actor.getId());
                } else {
                    // Special hits everyone
                    crewListFragment.flashDamageMultiple(missionControl.getCrewMembers());
                }
            }
            
            crewListFragment.clearSelection(); 
            crewListFragment.refresh();
            
            normalAttackButton.setEnabled(true);
            specialAttackButton.setEnabled(true);

            if (actor.getHp() <= 0) {
                Toast.makeText(this, actor.getName() + " has fallen!", Toast.LENGTH_SHORT).show();
            }
        }, 800);
    }
}