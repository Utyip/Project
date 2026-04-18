package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;
import java.util.List;
import java.util.Random;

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
    public int skipTurns = 0;
    
    protected String lastAction = "";
    protected int lastActionCost = 0;

    public enum MissionType {
        MONSTER,
        DUNGEON,
    }
    MissionType missionType;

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

    public void attack(CrewMember actor, List<CrewMember> allMembers) {
        if (skipTurns > 0) {
            skipTurns--;
            lastAction = "Frozen";
            lastActionCost = 0;
            return;
        }

        Random rand = new Random();
        boolean trySpecial = rand.nextInt(2) == 0; // Even/Odd logic for special attack

        if (trySpecial && canUseSpecial() && allMembers != null) {
            useSpecial(allMembers);
        } else {
            useNormalAttack(actor);
        }
    }

    protected void useNormalAttack(CrewMember crewMember) {
        int cost = 5;
        if (this.energy >= cost) {
            this.energy -= cost;
        } else {
            this.energy = 0;
        }
        attack(crewMember);
    }
        
    // Attack method for the threats to attack the crew members
    public void attack(CrewMember crewMember) {
        int cost = 5;
        double damage = this.power - (crewMember.getResilience() / 2.0);
        if (damage < 1) damage = 1;

        double newHp = crewMember.getHp() - damage;
        crewMember.setHp(Math.max(0, newHp));
        
        lastAction = "Normal Attack";
        lastActionCost = cost;
    }

    protected boolean canUseSpecial() {
        return false; 
    }

    protected void useSpecial(List<CrewMember> allMembers) {
        useNormalAttack(allMembers.get(0)); 
    }

    public void takeDamage(float damage){
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
    }

    public boolean isAlive(){
        return hp > 0;
    }

    public String getLastAction() { return lastAction; }
    public int getLastActionCost() { return lastActionCost; }
    public String getSpecialAttackName() { return "None"; }
    
    public String getSpecialPowerDescription() {
        return "No special power.";
    }

    public MissionType getMissionType() { return missionType; }
    public float getEnergy() { return energy; }
    public double getHp() { return hp; }
    public float getMaxEnergy() { return maxEnergy; }
    public float getMaxHp() { return maxHp; }
    public float getPower() { return power; }
    public float getSkill() { return skill; }
    public int getResilience() { return resilience; }
    public String getName() { return name; }
    public void setEnergy(float energy) { this.energy = energy; }
}
