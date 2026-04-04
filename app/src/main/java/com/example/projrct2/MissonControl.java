package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.CrewMembers.Engineer;
import com.example.projrct2.CrewMembers.Medic;
import com.example.projrct2.CrewMembers.Scientist;
import com.example.projrct2.CrewMembers.Soldier;
import com.example.projrct2.CrewMembers.Wizard;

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

    public void prepareNewGame() {
        // Clear old state
        crewMembers.clear();
        totalColonyMissions = 0;
        CrewMember.idCounter = 0;

        // Initialize characters
        addCrewMember(Medic.createMedic("Pintér"));
        addCrewMember(Soldier.createSoldier("MC Isti"));
        addCrewMember(Engineer.createEngineer("b"));
        addCrewMember(Scientist.createScientist("a"));
        addCrewMember(Wizard.createWizard("b"));
    }
}
