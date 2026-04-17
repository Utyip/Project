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
        // Only apply penalty if the member was actually "dead" (HP <= 0)
        if (crewMember.getHp() <= 0) {
            applyPenalty(crewMember);
        }

        // Restores the energy and hp of the crewmembers to max
        crewMember.restoreStats();
    }

    private void applyPenalty(CrewMember crewMember) {
        // Reduces the Experience, MaxHp, MaxEnergy of the crewmember

        int newExp = Math.max(0, crewMember.getExperienceLevel() - 10);
        double newMaxHp = Math.max(10, crewMember.getMaxHP() - 8);
        double newMaxEnergy = Math.max(10, crewMember.getMaxEnergy() - 8);

        crewMember.setExperienceLevel(newExp);
        crewMember.setMaxHP(newMaxHp);
        crewMember.setMaxEnergy(newMaxEnergy);
    }

    /**
     * Returns the list of crew members inside the medbay
     * @return ArrayList<CrewMember>
     */
    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }
}
