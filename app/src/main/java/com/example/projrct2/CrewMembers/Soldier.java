package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;

public class Soldier extends CrewMember {

    public Soldier(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken) {
        super(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken);
    }

    public void powerStrike(Threat threat) {
        threat.hp -= 10;
    }
}
