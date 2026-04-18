package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;
import java.util.Random;

public class Medic extends CrewMember {

    public Medic(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    @Override
    public void performNormalAction(CrewMember target, Threat threat) {
        if (this.getEnergy() >= 20 && target != null) {
            heal(target);
            this.setEnergy(this.getEnergy() - 20);
        }
    }

    @Override
    public void performSpecialAction(CrewMember target, Threat threat) {
        if (target != null && target.getHp() <= 0) {
            if (this.getEnergy() >= 30) {
                reviveMember(target);
                this.setEnergy(this.getEnergy() - 30);
            }
        }
    }

    private void reviveMember(CrewMember target) {
        target.setStatus("Alive");
        target.setHp(target.getMaxHP() * 0.5); // Revive with 50% HP
        target.setEnergy(target.getMaxEnergy() * 0.2); // Revive with 20% Energy
    }

    public void heal(CrewMember target) {
        double newHp = target.getHp() + 40;
        if (newHp > target.getMaxHP()) newHp = target.getMaxHP();
        target.setHp(newHp);
    }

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
