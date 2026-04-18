package com.example.projrct2.CrewMembers;

import java.util.Random;

public class Medic extends CrewMember {

    public Medic(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    /**
     * Medic revives the targeted crewmember
     *
     * @param target CrewMember to be revived*/
    public void reviveMember( CrewMember target) {

        target.setStatus("Alive");
        target.setHp(target.getMaxHP() * 0.5); // Revive with 50% HP
        target.setEnergy(target.getMaxEnergy() * 0.2); // Revive with 20% Energy
    }

    /**
     * Medic heals the targeted crewmember
     *
     * @param target CrewMember to be healed*/
    public void heal(CrewMember target) {
        // Medic can restore hp to themselves or a teammate
        double newHp = target.getHp() + 40;
        if (newHp > target.getMaxHP()) newHp = target.getMaxHP();
        target.setHp(newHp);
    }

    /**
    * Creates a medic
    *
    * @param name Name of the Medic
    * @return Medic*/
    public static Medic createMedic(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy = 80 + (5 * skillLevel);
        int maxHP = 70 + (5 * skillLevel);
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
                0,
                40,
                0,
                0,
                0,
                40,
                0
        );
    }
}
