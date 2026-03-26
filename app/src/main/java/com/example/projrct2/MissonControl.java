package com.example.projrct2;

import java.util.ArrayList;
public class MissonControl {
    static int totalColonyMission;
    public ArrayList<CrewMember> crewMembers;

    public MissonControl() {
        crewMembers = new ArrayList<>();
    }

    public void operation(){

    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public static int getTotalColonyMission() {
        return totalColonyMission;
    }
}
