package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Storage {
    private static Storage instance;
    private HashMap<Integer, CrewMember> allMembers;

    private Quarters quarters;
    private TraningArea trainingArea;
    private MissonControl missionControl;
    private Medbay medbay;
    
    private int totalDeaths = 0;

    private Storage() {
        this.allMembers = new HashMap<>();
        this.quarters = new Quarters();
        this.trainingArea = new TraningArea();
        this.missionControl = new MissonControl();
        this.medbay = new Medbay();
    }

    public static Storage getInstance() {
        if (instance == null) {
            instance = new Storage();
        }
        return instance;
    }

    //Master Control
    public void recruitMember(CrewMember member) {
        allMembers.put(member.getId(), member);
        quarters.addCrewMember(member);
    }

    // Moving Logic
    private void removeFromAllAreas(CrewMember member) {
        quarters.removeCrewMember(member);
        trainingArea.removeCrewMember(member);
        missionControl.removeCrewMember(member);
        medbay.removeCrewMember(member);
    }

    public void moveToQuarters(int id) {
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            quarters.addCrewMember(member);
        }
    }

    public void moveToTraining(int id) {
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            int currentMissions = MissonControl.getTotalColonyMissions();
            member.setPause(currentMissions + 2);
            trainingArea.addCrewMember(member);
        }
    }

    public void moveToMedbay(int id) {
        //if the user sends them manually then 1 round
        moveToMedbay(id, 1);
    }

    public void moveToMedbay(int id, int duration) {
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            int currentMissions = MissonControl.getTotalColonyMissions();
            member.setPause(currentMissions + duration);
            medbay.addCrewMember(member);
        }
    }

    //we are using the quarters list for selection of the mission crew
    // nad we're using the missionControl to store the members for the mission
    public void moveToMission(int id) {
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            missionControl.addCrewMember(member);
        }
    }


    public void onMissionFinished() {
        int currentMissions = MissonControl.getTotalColonyMissions();

        // Check mission crew
        List<CrewMember> missionCrew = new ArrayList<>(missionControl.getCrewMembers());
        for (CrewMember member : missionCrew) {
            if (member.getHp() <= 0) {
                // Died in mission: send to medbay for 3 rounds
                totalDeaths++;
                moveToMedbay(member.getId(), 3);
            } else {
                moveToQuarters(member.getId());
            }
        }

        // Check all members and restore 20 energy
        for (CrewMember member : allMembers.values()) {
            double newEnergy = Math.min(member.getMaxEnergy(), member.getEnergy() + 1);
            member.setEnergy(newEnergy);
        }

        //Check Medbay
        List<CrewMember> medbayCrew = new ArrayList<>(medbay.getCrewMembers());
        for (CrewMember member : medbayCrew) {
            if (MissonControl.getTotalColonyMissions() >= member.getPause()) {
                medbay.healToLife(member);
                moveToQuarters(member.getId());
            }
        }

        //Check Training Area
        List<CrewMember> trainingCrew = new ArrayList<>(trainingArea.getCrewMembers());
        for (CrewMember member : trainingCrew) {
            if (MissonControl.getTotalColonyMissions() >= member.getPause()) {
                trainingArea.train(member);
                moveToQuarters(member.getId());
            }
        }
        missionControl.createNewThreat();
    }

    public void removeMemberPermanently(int id) {
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            allMembers.remove(id);
        }
    }

    public void clearAll() {
        allMembers.clear();
        quarters.getCrewMembers().clear();
        trainingArea.getCrewMembers().clear();
        missionControl.getCrewMembers().clear();
        medbay.getCrewMembers().clear();
        totalDeaths = 0;
    }

    // Getters for the Area Objects
    public Quarters getQuarters() { return quarters; }
    public TraningArea getTrainingArea() { return trainingArea; }
    public MissonControl getMissionControl() { return missionControl; }
    public Medbay getMedbay() { return medbay; }
    
    public int getTotalDeaths() { return totalDeaths; }

    public ArrayList<CrewMember> getAllMembersList() {
        return new ArrayList<>(allMembers.values());
    }
}