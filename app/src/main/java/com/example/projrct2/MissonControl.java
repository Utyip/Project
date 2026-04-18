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
    private Threat currentThreat;

    public MissonControl() {
        this.crewMembers = new ArrayList<>();
        this.currentThreat = createNewThreat();
    }

    /**
     * Adds a crew member to the mission
     * @param crewMember CrewMember to be added to the mission
     */
    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    /**
     * Removes a crew member from the mission
     * @param crewMember CrewMember to be removed from the mission
     */
    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    /**
     * Creates a new random threat
     * @return Threat
     */
    public Threat createNewThreat() {
        Random random = new Random();
        int n = random.nextInt(3);

        if (n == 0) {
            currentThreat = new DustVader("Dust Vader", 50,0,150,150,170,170,30);
        } else if (n == 1) {
            currentThreat = new ElectroMan("Electro Man",60,0,170,170,190,190,40);
        } else {
            currentThreat = new SeragornTheSmasher("Seragorn The Smasher",70,0,200,200,240,240,50);
        }
        return currentThreat;
    }

    /**
     * Returns the current threat that the crew members are fighting
     * @return Threat
     */
    public Threat getCurrentThreat() {
        if (currentThreat == null) {
            createNewThreat();
        }
        return currentThreat;
    }

    /**
     * A normal attack done by the crewmembers
     * @param crewMember CrewMember attacking
     * @param threat Threat being attacked
     */
    public void normalAttack(CrewMember crewMember, Threat threat) {
        if (crewMember.getEnergy() < 15) return;

        double damage = (crewMember.getPower() * crewMember.getSkillLevel()) / 10.0;
        threat.hp = Math.max(0, threat.getHp() - damage);

        crewMember.setEnergy(crewMember.getEnergy() - 15);
    }



    /**
     * A special attack done by the crewmembers which is unique for each crewmember
     * @param specialAttacker CrewMember attacking
     * @param target CrewMember being used, for example a medic or engineer
     * @param threat Threat being attacked
     */
    public void specialAttack(CrewMember specialAttacker, CrewMember target, Threat threat) {
        if (specialAttacker instanceof Engineer) {
            specialAttacker.setEnergy(specialAttacker.getEnergy() - 30);
            ((Engineer) specialAttacker).giveEnergy(target);
        } else if (specialAttacker instanceof Medic) {
            if (target.getHp() <= 0) {
                specialAttacker.setEnergy(specialAttacker.getEnergy() - 30);
                ((Medic) specialAttacker).reviveMember(target);
            } else {
                specialAttacker.setEnergy(specialAttacker.getEnergy() - 20);
                ((Medic) specialAttacker).heal(target);
            }
        } else if (specialAttacker instanceof Scientist) {
            specialAttacker.setEnergy(specialAttacker.getEnergy() - 30);
            ((Scientist) specialAttacker).scan(threat);
        } else if (specialAttacker instanceof Soldier) {
            specialAttacker.setEnergy(specialAttacker.getEnergy() - 30);
            ((Soldier) specialAttacker).powerStrike(threat);
        } else if (specialAttacker instanceof Wizard) {
            specialAttacker.setEnergy(specialAttacker.getEnergy() - 30);
            ((Wizard) specialAttacker).freeze(threat);
        }
        
        specialAttacker.setEnergy(specialAttacker.getEnergy() - 30);
    }

    public void medicHeal(CrewMember medic, CrewMember target) {
        if (medic.getEnergy() < 20) return;
        ((Medic) medic).heal(target);
        medic.setEnergy(medic.getEnergy() - 20);
    }

    /**
     * After the mission is completed, handles what to do with the crewmembers
     */
    public void finishMission() {
        totalColonyMissions++;
        // Check for victory (threat is dead)
        boolean isVictory = currentThreat != null && currentThreat.getHp() <= 0;
        Storage.getInstance().onMissionFinished(isVictory);
    }

    /**
     * Returns the list of crew members inside the mission
     * @return List of crew members in the mission
     */
    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    /**
     * Returns the number of missions that have been completed
     * @return total missions completed by the crewmembers
     */
    public static int getTotalColonyMissions() {
        return totalColonyMissions;
    }

    /**
     * Sets the number of missions that have been completed
     * @param total total missions completed by the crewmembers
     */
    public static void setTotalColonyMissions(int total) {
        totalColonyMissions = total;
    }
}
