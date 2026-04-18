package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;

import java.util.Random;

public class Wizard extends CrewMember {

    public Wizard (int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    public static Wizard createWizard(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy = 40 + (5 * skillLevel);
        int maxHP = 60 + (5 * skillLevel);
        return new Wizard(
                idCounter++,
                name,
                "Wizard",
                "Alive",
                skillLevel,
                0,
                maxEnergy,
                maxEnergy,
                maxHP,
                maxHP,
                8,
                55,
                0,
                0,
                0,
                55,
                0
        );
    }

    public void freeze(Threat threat) {
        threat.skipTurns = 2;
    }

    // Special Power of the Wizard: weakens the threat
    //public void weakenThreat(Threat threat) {
    //    threat.power =- 6;
    //}

}
