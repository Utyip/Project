package com.example.projrct2;

import android.view.View;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.CrewMembers.Engineer;
import com.example.projrct2.CrewMembers.Medic;
import com.example.projrct2.CrewMembers.Scientist;
import com.example.projrct2.CrewMembers.Soldier;
import com.example.projrct2.CrewMembers.Wizard;
import com.example.projrct2.Threat.DustVader;
import com.example.projrct2.Threat.ElectroMan;
import com.example.projrct2.Threat.SeragornTheSmasher;
import com.example.projrct2.Threat.Threat;

import java.util.ArrayList;
import java.util.Random;

public class MissonControl {
    private ArrayList<CrewMember> crewMembers;
    private static int totalColonyMissions = 0;
        private Threat currentThreat;

    public MissonControl() {
        this.crewMembers = new ArrayList<>();
        this.currentThreat = createNewThreat();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public Threat createNewThreat() {
        Random random = new Random();
        int n = random.nextInt(3); // always 0, 1, or 2

        if (n == 0) {
            currentThreat = new DustVader("Dust Vader", 30,30,30,30,30,30,30);
        } else if (n == 1) {
            currentThreat = new ElectroMan("Electro Man",30,30,30,30,30,30,30);
        } else {
            currentThreat = new SeragornTheSmasher("Seragorn The Smasher",30,30,30,30,30,30,30);
        }
        return currentThreat;
    }

    public Threat getCurrentThreat() {
        if (currentThreat == null) {
            createNewThreat();
        }
        return currentThreat;
    }

    public void normalAttack(CrewMember crewMember, Threat threat) {
        if (crewMember.getEnergy() < 5) return;

        double damage = (crewMember.getPower() * crewMember.getSkillLevel()) / 10.0;
        threat.hp = Math.max(0, threat.getHp() - damage);

        crewMember.setEnergy(crewMember.getEnergy() - 5);
    }

    public void runAway() {
        crewMembers = null;
    }

    public void specialAttack(CrewMember specialAttacker, CrewMember usedMember, Threat threat) {
        if (specialAttacker instanceof Engineer) {
            ((Engineer) specialAttacker).giveEnergy(usedMember);
        } else if (specialAttacker instanceof Medic) {
            ((Medic) specialAttacker).heal(usedMember);
        } else if (specialAttacker instanceof Scientist) {
            ((Scientist) specialAttacker).analyze(threat);
        } else if (specialAttacker instanceof Soldier) {
            ((Soldier) specialAttacker).powerStrike(threat);
        } else if (specialAttacker instanceof Wizard) {
            ((Wizard) specialAttacker).weakenThreat(threat);
        }
    }

    public void launchMission(CrewMember mem1, CrewMember mem2, CrewMember mem3) {
        totalColonyMissions++;

        Threat thisThreat = currentThreat;
        int choice = 1;

        while (!(thisThreat.getHp() == 0 || choice == 0)) {
            System.out.println("Hello");
            // Simple logic for simulation:
            thisThreat.hp = 0; // End mission for now
        }
        
        createNewThreat(); // Prepare next threat
    }

    public 

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public static int getTotalColonyMissions() {
        return totalColonyMissions;
    }

    public static void setTotalColonyMissions(int total) {
        totalColonyMissions = total;
    }
}
