package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;
import java.util.Random;

public class Scientist extends CrewMember {

    private int specialUsesRemaining = 1; // Default once per fight

    public Scientist(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower,int pause) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
    }

    @Override
    public void performSpecialAction(CrewMember target, Threat threat) {
        if (this.getEnergy() >= 30) {
            scan(threat);
            this.setEnergy(this.getEnergy() - 30);
        }
    }

    /**
    * Creates a scientist
    *
    * @param name Name of the Scientist
    * @return Scientist*/
    public static Scientist createScientist(String name) {
        Random random = new Random();
        int skillLevel = random.nextInt(10) + 1;
        int maxEnergy =80 + (5 * skillLevel);
        int maxHP = 70 + (5 * skillLevel);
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
                0,
                50,
                0,
                0,
                0,
                50,
                0
        );
    }

    public int getSpecialUsesRemaining() {
        return specialUsesRemaining;
    }

    public void setSpecialUsesRemaining(int specialUsesRemaining) {
        this.specialUsesRemaining = specialUsesRemaining;
    }

    public void scan(Threat threat) {
        if (specialUsesRemaining > 0) {
            threat.setHp(threat.getHp() - (threat.getHp() * 0.30));
            threat.setEnergy(threat.getEnergy() - (float)(threat.getEnergy() * 0.30));
            specialUsesRemaining--;
        }
    }
}
