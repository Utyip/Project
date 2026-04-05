package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.ArrayList;

public class MissonControl {
    private ArrayList<CrewMember> crewMembers;
    private static int totalColonyMissions = 0;

    public MissonControl() {
        this.crewMembers = new ArrayList<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public void launchMission(CrewMember mem1, CrewMember mem2, CrewMember mem3) {
        // Here you would implement the mission algorithm from section 1.1
        totalColonyMissions++;
        
        // Example logic:
        // Threat threat = new Threat("Asteroid Storm", 6, 2, 25);
        // ... while loop for turns ...
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public static int getTotalColonyMissions() {
        return totalColonyMissions;
    }

    public static void setTotalColonyMissions(int total) {
        totalColonyMissions = total;
    }
}
