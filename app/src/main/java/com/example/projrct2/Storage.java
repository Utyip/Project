package com.example.projrct2;

import java.util.HashMap;

public class Storage {
    private String name;
    private HashMap<Integer, CrewMember> crewMembers;

    public Storage(String name) {
        this.name = name;
        this.crewMembers = new HashMap<>();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.put(crewMember.getId(), crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember.getName());
    }

    public CrewMember getCrewMember(int id) {
        return crewMembers.get(id);
    }

    public HashMap<Integer, CrewMember> getCrewMember() {

        return crewMembers;
    }

    public HashMap<Integer, CrewMember> listCrewMembers() {
        return crewMembers;
    }

    public void saveToFile(String filename) {
    }

    public void loadFromFile(String filename) {
    }
}
