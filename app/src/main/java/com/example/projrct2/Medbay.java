package com.example.projrct2;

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

    public void train(CrewMember crewMember) {

        applyPenalty(crewMember);
    }

    private void applyPenalty(CrewMember crewMember) {

    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }
}
