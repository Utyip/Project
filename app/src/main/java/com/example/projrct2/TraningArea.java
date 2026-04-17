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
        // This method increases the member's experience
        crewMember.incrementTrainingSessionsTaken();

        int newExp = crewMember.getExperienceLevel() + 10;
        crewMember.setExperienceLevel(newExp);

        crewMember.incrementTrainingSessions();
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }
}
