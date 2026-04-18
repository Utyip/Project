package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.ArrayList;

public class TraningArea {
    private ArrayList<CrewMember> crewMembers;

    public TraningArea() {
        this.crewMembers = new ArrayList<>();
    }

    /**
     * Adds a crew member to the Training Arean
     * @param crewMember Crew member to add to the training area*/
    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    /**
     * Removes a crew member from the Training arena
     * @param crewMember Crew member to remove from the training area*/
    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    /**
     * Trains a crew member
     * @param crewMember Crew member to train*/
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
