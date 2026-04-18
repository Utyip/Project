package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.ArrayList;

public class TraningArea {
    private ArrayList<CrewMember> crewMembers;

    public TraningArea() {
        this.crewMembers = new ArrayList<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public void train(CrewMember crewMember) {
        // Increases the member's experience by 2
        int newExp = crewMember.getExperienceLevel() + 2;
        crewMember.setExperienceLevel(newExp);

        // Increases Max HP and Max Energy by 20%
        double newMaxHp = crewMember.getMaxHP() * 1.2;
        double newMaxEnergy = crewMember.getMaxEnergy() * 1.2;
        
        crewMember.setMaxHP(newMaxHp);
        crewMember.setMaxEnergy(newMaxEnergy);

        crewMember.incrementTrainingSessionsTaken();
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }
}
