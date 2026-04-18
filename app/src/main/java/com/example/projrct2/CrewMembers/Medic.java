package com.example.projrct2.CrewMembers;

import java.util.Random;

public class Medic extends CrewMember {

    public Medic(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    public void reviveMember( CrewMember target) {
        target.setStatus("Alive");
        target.setHp(target.getMaxHP() * 0.5); // Revive with 50% HP
        target.setEnergy(target.getMaxEnergy() * 0.2); // Revive with 20% Energy
    }

    public void heal(CrewMember target) {
        // Medic can restore hp to themselves or a teammate
        double newHp = target.getHp() + 15;
        if (newHp > target.getMaxHP()) newHp = target.getMaxHP();
        target.setHp(newHp);
    }

    public static Medic createMedic(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy = 10 * skillLevel;
        int maxHP = 10 * skillLevel;
        return new Medic(
                idCounter++,
                name,
                "Medic",
                "Alive",
                skillLevel,
                0,
                maxEnergy,
                maxEnergy,
                maxHP,
                maxHP,
                8,
                5.0,
                0,
                0,
                0,
                5.0,
                0
        );
    }
}
