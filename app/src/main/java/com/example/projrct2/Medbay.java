package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.ArrayList;

public class Medbay {
    private ArrayList<CrewMember> crewMembers;

    public Medbay() {
        this.crewMembers = new ArrayList<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public void healToLife(CrewMember crewMember) {

        // Apply's penalty to the crewmember and heals them

        applyPenalty(crewMember);

        // Restores the energy and hp of the crewmembers to max
        double newMaxHp = crewMember.getMaxHP();
        double newMaxEnergy = crewMember.getMaxEnergy();

        crewMember.setMaxHP(newMaxHp);
        crewMember.setEnergy(newMaxEnergy);

    }

    private void applyPenalty(CrewMember crewMember) {
        // Reduces the Experience, MaxHp, MaxEnergy of the crewmember

        int newExp = crewMember.getExperienceLevel() - 10;
        double newMaxHp = crewMember.getMaxHP() - 8;
        double newMaxEnergy = crewMember.getEnergy() - 8;

        crewMember.setExperienceLevel(newExp);
        crewMember.setMaxHP(newMaxHp);
        crewMember.setEnergy(newMaxEnergy);

    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }
}
