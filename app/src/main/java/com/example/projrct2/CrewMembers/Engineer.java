package com.example.projrct2.CrewMembers;

public class Engineer extends CrewMember {

    public Engineer(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken);
    }

    public void giveEnergy(CrewMember teammate) {
        // Engineer gives energy to other crew members.
        double newEnergy = teammate.getEnergy() + 10;
        teammate.setEnergy(newEnergy);
    }
}
