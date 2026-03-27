package com.example.projrct2;

import java.util.ArrayList;

public class Quarters {

    public ArrayList<CrewMember> crewMembers;

    public Quarters() {
        crewMembers = new ArrayList<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public void restoreEnergy(CrewMember crewMember){

    }

    public void createCrewMember(){

    }



    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }
}
