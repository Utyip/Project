package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.ArrayList;

public class Quarters {
    private ArrayList<CrewMember> crewMembers;

    public Quarters() {
        this.crewMembers = new ArrayList<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        // When entering quarters, they automatically restore energy
        crewMember.restoreStats();
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    //public ArrayList<CrewMember> createNewGame() {  }

}
