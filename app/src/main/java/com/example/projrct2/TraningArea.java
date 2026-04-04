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
