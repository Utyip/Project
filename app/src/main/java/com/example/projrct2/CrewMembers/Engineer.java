package com.example.projrct2.CrewMembers;

import java.util.Random;

public class Engineer extends CrewMember {

    public Engineer(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    public void repair(CrewMember teammate) {}

    /**
    * Creates an engineer
    *
    * @param name Name of the Engineer
    * @return Engineer
    * */
    public static Engineer createEngineer(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy = 90 + (5 * skillLevel);
        int maxHP = 95 + (5 * skillLevel);
        return new Engineer(
                idCounter++,
                name,
                "Engineer",
                "Alive",
                skillLevel,
                0,
                maxEnergy,
                maxEnergy,
                maxHP,
                maxHP,
                0,
                50,
                0,
                0,
                0,
                50,
                0
        );
    }

    // Special Power of the Engineer: gives energy to other crew members.
    public void giveEnergy(CrewMember teammate) {
        // Engineer gives energy to other crew members.
        double newEnergy = teammate.getEnergy() + 40;
        teammate.setEnergy(newEnergy);
    }
}
