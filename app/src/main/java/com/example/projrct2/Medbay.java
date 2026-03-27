package com.example.projrct2;

import java.util.ArrayList;
public class Medbay {
    private ArrayList<CrewMember> crewMembers;

    public Medbay() {
        crewMembers = new ArrayList<>();
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public void heal(CrewMember crewMember) {

    }

    private void penalty(CrewMember crewMember) {

    }

}
