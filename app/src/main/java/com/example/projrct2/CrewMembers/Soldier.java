package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;
import java.util.Random;

public class Soldier extends CrewMember {
    public Soldier(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    @Override
    public void performSpecialAction(CrewMember target, Threat threat) {
        if (this.getEnergy() >= 30) {
            powerStrike(threat);
            this.setEnergy(this.getEnergy() - 30);
        }
    }

    /**
    * Creates a soldier
    *
    * @param name Name of the Soldier
    * @return Soldier*/
    public static Soldier createSoldier(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy =120 + (5 * skillLevel);
        int maxHP = 120 + (5 * skillLevel);
        return new Soldier(
                idCounter++,
                name,
                "Soldier",
                "Alive",
                skillLevel,
                0,
                maxEnergy,
                maxEnergy,
                maxHP,
                maxHP,
                8,
                60,
                0,
                0,
                0,
                60,
                0
        );
    }

    // Special Power of the Soldier: attacks a threat with power
    private void powerStrike(Threat threat) {
        // Bigger attack
        double damage = (getPower() * getSkillLevel()) / 2.0; // Double the normal attack roughly
        threat.takeDamage(damage);
    }

}
