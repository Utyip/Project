package com.example.projrct2;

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

    public MissonControl() {
        this.crewMembers = new ArrayList<>();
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
            return new DustVader("Dust Vader", 30,30,30,30,30,30,30);
        } else if (n == 1) {
            return new ElectroMan("Electro Man",30,30,30,30,30,30,30);
        } else {
            return new SeragornTheSmasher("Seragorn The Smasher",30,30,30,30,30,30,30);
        }
    }

    public void normalAttack(CrewMember crewMember, Threat threat) {
        threat.hp = threat.getHp() - 5*((crewMember.getPower() / 100));
        double newCrewMemberEnergy = crewMember.getEnergy() - 5;
        crewMember.setEnergy(newCrewMemberEnergy);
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
        // Here you would implement the mission algorithm from section 1.1
        totalColonyMissions++;

        Threat thisThreat = createNewThreat();
        int choice = 1;

        while (!(thisThreat.getHp() == 0 || choice == 0)) {
            System.out.println("Hello");
        }
    }



    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public static int getTotalColonyMissions() {
        return totalColonyMissions;
    }

    public void prepareNewGame() {
        // Clear old state
        crewMembers.clear();
        totalColonyMissions = 0;
        CrewMember.idCounter = 0;

        // Initialize characters
        addCrewMember(Medic.createMedic("Pintér"));
        addCrewMember(Soldier.createSoldier("MC Isti"));
        addCrewMember(Engineer.createEngineer("b"));
        addCrewMember(Scientist.createScientist("a"));
        addCrewMember(Wizard.createWizard("b"));
    }
}
