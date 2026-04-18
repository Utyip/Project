package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.CrewMembers.Engineer;
import com.example.projrct2.CrewMembers.Medic;
import com.example.projrct2.CrewMembers.Scientist;
import com.example.projrct2.CrewMembers.Soldier;
import com.example.projrct2.CrewMembers.Wizard;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    public int totalMissions;
    public int totalDeaths;
    public int idCounter;
    public List<MemberData> quartersMembers = new ArrayList<>();
    public List<MemberData> medbayMembers = new ArrayList<>();
    public List<MemberData> trainingMembers = new ArrayList<>();
    public List<MemberData> missionMembers = new ArrayList<>();

    public static class MemberData {
        public String type; // Medic, Soldier, Engineer, Scientist, Wizard
        public int id;
        public String name;
        public String specialization;
        public String status;
        public int skillLevel;
        public int experienceLevel;
        public double maxEnergy;
        public double energy;
        public double maxHP;
        public double hp;
        public int resilience;
        public double power;
        public double maxPower;
        public int missionCompleted;
        public int victories;
        public int trainingSessionsTaken;
        public int pause;

        public MemberData() {}

        public MemberData(CrewMember member) {
            this.id = member.getId();
            this.name = member.getName();
            this.specialization = member.getSpecialization();
            this.status = member.getStatus();
            this.skillLevel = member.getSkillLevel();
            this.experienceLevel = member.getExperienceLevel();
            this.maxEnergy = member.getMaxEnergy();
            this.energy = member.getEnergy();
            this.maxHP = member.getMaxHP();
            this.hp = member.getHp();
            this.resilience = member.getResilience();
            this.power = member.getPower();
            this.maxPower = member.getMaxPower();
            this.missionCompleted = member.getMissionCompleted();
            this.victories = member.getVictories();
            this.trainingSessionsTaken = member.getTrainingSessionsTaken();
            this.pause = member.getPause();

            if (member instanceof Medic) type = "Medic";
            else if (member instanceof Soldier) type = "Soldier";
            else if (member instanceof Engineer) type = "Engineer";
            else if (member instanceof Scientist) type = "Scientist";
            else if (member instanceof Wizard) type = "Wizard";
        }

        public CrewMember toCrewMember() {
                CrewMember member = null;
            if ("Medic".equals(type)) {
                member = new Medic(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
            } else if ("Soldier".equals(type)) {
                member = new Soldier(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
            } else if ("Engineer".equals(type)) {
                member = new Engineer(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
            } else if ("Scientist".equals(type)) {
                member = new Scientist(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
            } else if ("Wizard".equals(type)) {
                member = new Wizard(id, name, specialization, status, skillLevel, experienceLevel, maxEnergy, energy, maxHP, hp, resilience, power, missionCompleted, victories, trainingSessionsTaken, maxPower, pause);
            }
            return member;
        }
    }
}
