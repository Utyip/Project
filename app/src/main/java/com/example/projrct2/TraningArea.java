package com.example.projrct2;

import java.util.ArrayList;

public class TraningArea {
    private ArrayList<CrewMember> crewMembers;

    public  TraningArea() {
        crewMembers = new ArrayList<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }
    public void train(CrewMember crewMember) {

    }

}
