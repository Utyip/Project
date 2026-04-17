package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;


/*
* This the Parent class for all threats
**/
public class Threat {
    String name;
    float skill;
    public int resilience;
    public float energy;
    float maxEnergy;
    public double hp;
    public float maxHp;
    public float power;

    public enum MissionType {
        MONSTER,
        DUNGEON,
    }
    MissionType missionType;

    /**
     * Threat Constructor
     * @param name Name of the threat
     * @param skill Skill level of the threat
     * @param resilience Resilience of the threat
     * @param energy Current energy of the threat
     * @param maxEnergy Total maximum energy of the threat
     * @param hp Current HP of the threat
     * @param maxHp Total maximum HP of the threat
     * @param power Power of the threat
     */
    public Threat(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        this.name = name;
        this.skill = skill;
        this.resilience = resilience;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.hp = hp;
        this.maxHp = maxHp;
        this.power = power;
    }

    // Attack method for the threats to attack the crew members
    public void attack(CrewMember crewMember) {
        double damage = this.power - (crewMember.getResilience() / 2.0);
        if (damage < 1) damage = 1;

        double newHp = crewMember.getHp() - damage;
        crewMember.setHp(Math.max(0, newHp));
    }
    public void takeDamage(float damage){
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
    }

    public boolean isAlive(){
        if (hp == 0) {
            return false;
        }
        return  true;
    }

    public MissionType getMissionType() {
        return missionType;
    }

    public float getEnergy() {
        return energy;
    }

    public double getHp() {
        return hp;
    }

    public float getMaxEnergy() {
        return maxEnergy;
    }

    public float getMaxHp() {
        return maxHp;
    }

    public float getPower() {
        return power;
    }

    public float getSkill() {
        return skill;
    }

    public int getResilience() {
        return resilience;
    }

    public String getName() {
        return name;
    }
}
