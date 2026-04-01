package com.example.projrct2.CrewMembers;

public class Medic extends CrewMember {

    public Medic(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken);
    }

    public void heal(CrewMember target) {
        // Medic can restore hp to themselves or a teammate
        double newHp = target.getHp() + 10;
        target.setHp(newHp);
    }

}
