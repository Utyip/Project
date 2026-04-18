package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;
import java.util.List;
import java.util.Random;

/*
* This the Parent class for all threats
**/
public abstract class Threat {
    private String name;
    private float skill;
    private int resilience;
    private float energy;
    private float maxEnergy;
    private double hp;
    private float maxHp;
    private float power;
    private int skipTurns = 0;
    
    protected String lastAction = "";
    protected int lastActionCost = 0;

    public enum MissionType {
        MONSTER,
        DUNGEON,
    }
    private MissionType missionType;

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

    public void takeTurn(CrewMember target, List<CrewMember> allMembers) {
        if (skipTurns > 0) {
            skipTurns--;
            lastAction = "Frozen";
            lastActionCost = 0;
            return;
        }

        Random rand = new Random();
        boolean trySpecial = rand.nextInt(2) == 0;

        if (trySpecial && canUseSpecial() && allMembers != null && !allMembers.isEmpty()) {
            useSpecial(allMembers);
        } else {
            performNormalAttack(target);
        }
    }

    protected void performNormalAttack(CrewMember crewMember) {
        int cost = 5;
        if (this.energy >= cost) {
            this.energy -= cost;
        } else {
            this.energy = 0;
        }
        
        double damage = this.power - (crewMember.getResilience() / 2.0);
        if (damage < 1) damage = 1;

        double newHp = crewMember.getHp() - damage;
        crewMember.setHp(Math.max(0, newHp));
        
        lastAction = "Normal Attack";
        lastActionCost = cost;
    }

    protected abstract boolean canUseSpecial();

    protected abstract void useSpecial(List<CrewMember> allMembers);

    public void takeDamage(double damage){
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
    }

    public boolean isAlive(){
        return hp > 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public float getSkill() { return skill; }
    public int getResilience() { return resilience; }
    public float getEnergy() { return energy; }
    public void setEnergy(float energy) { this.energy = energy; }
    public float getMaxEnergy() { return maxEnergy; }
    public double getHp() { return hp; }
    public void setHp(double hp) { this.hp = hp; }
    public float getMaxHp() { return maxHp; }
    public float getPower() { return power; }
    public void setPower(float power) { this.power = power; }
    public int getSkipTurns() { return skipTurns; }
    public void setSkipTurns(int skipTurns) { this.skipTurns = skipTurns; }
    public String getLastAction() { return lastAction; }
    public int getLastActionCost() { return lastActionCost; }
    public abstract String getSpecialAttackName();
    public abstract String getSpecialPowerDescription();
    public MissionType getMissionType() { return missionType; }
}
