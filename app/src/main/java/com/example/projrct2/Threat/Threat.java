package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;

public class Threat {
    String name;
    float skill;
    public int resilience;
    public float energy;
    float maxEnergy;
    float hp;
    public float maxHp;
    public float power;

    enum missionType {
        MONSTER,
        dungeon,
    }
    missionType missionType;

    public Threat(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        this.name = name;
        this.skill = skill;
        this.resilience = resilience;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.hp = hp;
        this.maxHp = maxHp;
        this.power = power;
        //this.missionType = missionType.MONSTER;;
    }

    public void attack(CrewMember crewMember) {

    }
    public void getDamage(float damage){
        this.hp =- damage;
    }

    public boolean isAlive(){
        if (hp == 0) {
            return false;
        }
        return  true;
    }

    public missionType getMissionType() {
        return missionType;
    }

    public float getEnergy() {
        return energy;
    }

    public float getHp() {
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
