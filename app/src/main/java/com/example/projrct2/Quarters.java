package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.ArrayList;

public class Quarters {
    private ArrayList<CrewMember> crewMembers;

    public Quarters() {
        this.crewMembers = new ArrayList<>();
    }

    /**
     * Adds a crew member to the Quaters
     * @param crewMember Crew member to add to the quaters*/
    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    /**
     * Removes a crew member from the quaters
     * @param crewMember Crew member to remove from the quaters*/
    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

}
