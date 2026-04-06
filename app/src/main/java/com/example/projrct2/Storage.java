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
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            int currentMissions = MissonControl.getTotalColonyMissions();
            member.setPause(currentMissions + 2);
            medbay.addCrewMember(member);
        }
    }

    public void moveToMission(int id) {
        CrewMember member = allMembers.get(id);
        if (member != null) {
            removeFromAllAreas(member);
            missionControl.addCrewMember(member);
        }
    }


    public void onMissionFinished() {
        int currentMissions = MissonControl.getTotalColonyMissions();

        //check died memebers
        List<CrewMember> missionCrew = new ArrayList<>(missionControl.getCrewMembers());
        for (CrewMember member : missionCrew) {
            if (member.getHp() <= 0) {
                moveToMedbay(member.getId());
            } else {
                moveToQuarters(member.getId());
            }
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
    }

    // Getters for the Area Objects
    public Quarters getQuarters() { return quarters; }
    public TraningArea getTrainingArea() { return trainingArea; }
    public MissonControl getMissionControl() { return missionControl; }
    public Medbay getMedbay() { return medbay; }
    
    public ArrayList<CrewMember> getAllMembersList() {
        return new ArrayList<>(allMembers.values());
    }
}