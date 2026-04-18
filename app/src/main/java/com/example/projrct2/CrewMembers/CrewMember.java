package com.example.projrct2.CrewMembers;

import com.example.projrct2.Threat.Threat;
import java.io.Serializable;

public abstract class CrewMember implements Serializable {

    private int id; // Id of the crew member
    public static int idCounter; // Used to count the total numbers of crew members
    private String name; // Name of the crew member
    private String specialization; // Specialization of the crew member
    private String status; // Status of the crew member
    private int skillLevel; // Current skill level of the crew member
    private int experienceLevel; // Current experience level of the crew member
    private double maxEnergy; // Maximum energy of the crew member
    private double energy; // Current Energy of the crew member
    private double maxHP; // Maximum HP of the crew member
    private double hp; // Current HP of the crew member
    private int resilience; // Current resilience of the crew member
    private double maxPower; // Maximum power of the crew member
    private double power; // Current power of the crew member
    private int missionCompleted; // Number of missions completed by the crew member
    private int victories; // Number of victories by the crew member
    private int trainingSessionsTaken; // Number of training sessions taken by the crew member
    private int pause;


    public CrewMember(int id, String name, String specialization, String status, int skillLevel, int experienceLevel, double maxEnergy, double energy, double maxHP, double hp, int resilience, double power, int missionCompleted, int victories, int trainingSessionsTaken, double maxPower, int pause) {
        this.id = id;
        idCounter++;
        this.name = name;
        this.specialization = specialization;
        this.status = status;
        this.skillLevel = skillLevel;
        this.experienceLevel = experienceLevel;
        this.maxEnergy = maxEnergy;
        this.energy = energy;
        this.maxHP = maxHP;
        this.hp = hp;
        this.resilience = resilience;
        this.power = power;
        this.maxPower = maxPower;
        this.missionCompleted = missionCompleted;
        this.victories = victories;
        this.trainingSessionsTaken = trainingSessionsTaken;
        this.pause=pause;
    }

    // Getters and Setter for the crewmembers attributes

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public static int getIdCounter() { return idCounter; }
    public static void setIdCounter(int idCounter) { CrewMember.idCounter = idCounter; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getSkillLevel() { return skillLevel; }
    public void setSkillLevel(int skillLevel) { this.skillLevel = skillLevel; }

    public int getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(int experienceLevel) { this.experienceLevel = experienceLevel; }

    public double getMaxEnergy() { return maxEnergy; }
    public void setMaxEnergy(double maxEnergy) { this.maxEnergy = maxEnergy; }

    public double getEnergy() { return energy; }
    public void setEnergy(double energy) { this.energy = energy; }

    public double getMaxHP() { return maxHP; }
    public void setMaxHP(double maxHP) { this.maxHP = maxHP; }

    public double getHp() { return hp; }
    public void setHp(double hp) { this.hp = hp; }

    public int getResilience() { return resilience; }
    public void setResilience(int resilience) { this.resilience = resilience; }

    public double getPower() { return power; }
    public void setPower(double power) { this.power = power; }

    public int getMissionCompleted() { return missionCompleted; }
    public void setMissionCompleted(int missionCompleted) { this.missionCompleted = missionCompleted; }

    public int incrementMissionCompleted() { return missionCompleted++; }

    public void incrementTrainingSessions() { trainingSessionsTaken++; }

    public int getVictories() { return victories; }
    public void setVictories(int victories) { this.victories = victories; }

    public int getTrainingSessionsTaken() { return trainingSessionsTaken; }
    public void setTrainingSessionsTaken(int trainingSessionsTaken) { this.trainingSessionsTaken = trainingSessionsTaken; }
    public void incrementTrainingSessionsTaken() {this.trainingSessionsTaken++;}

    public void setPause(int pause) {
        this.pause = pause;
    }
    public int getPause() {
        return pause;
    }

    public void restoreStats() {
        this.hp = maxHP;
        this.energy = maxEnergy;
    }

    public double getMaxPower() {
        return maxPower;
    }

    protected void attack(Threat threat) {
        if (this.energy < 15) return;
        double damage = (this.power * this.skillLevel) / 10.0;
        threat.takeDamage(damage);
        this.energy -= 15;
    }

    public void performNormalAction(CrewMember target, Threat threat) {
        attack(threat);
    }

    public abstract void performSpecialAction(CrewMember target, Threat threat);
}
