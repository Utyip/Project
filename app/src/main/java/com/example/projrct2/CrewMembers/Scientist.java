package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;

import java.util.Random;

public class Scientist extends CrewMember {

    public Scientist(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower,int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    /**
    * Creates a scientist
    *
    * @param name Name of the Scientist
    * @return Scientist*/
    public static Scientist createScientist(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy = 20 * skillLevel;
        int maxHP = 8 * skillLevel;
        return new Scientist(
                idCounter++,
                name,
                "Scientist",
                "Alive",
                skillLevel,
                0,
                maxEnergy,
                maxEnergy,
                maxHP,
                maxHP,
                8,
                8.0,
                0,
                0,
                0,
                8.0,
                0
        );
    }

    // Special Power of the Scientist: analyzes a threat, which makes the threat weaker
    public void analyze(Threat threat) {
        // Scientist can weaken a threat
        threat.hp -= 6;
        threat.energy -= 5;
        threat.power -= 3;
        threat.resilience -= 4;
    }
}
