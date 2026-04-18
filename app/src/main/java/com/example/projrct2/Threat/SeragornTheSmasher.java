package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;
import java.util.List;

public class SeragornTheSmasher extends Threat {

    public SeragornTheSmasher(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        super(name, skill, resilience, energy, maxEnergy, hp, maxHp, power);
    }

    @Override
    protected boolean canUseSpecial() {
        return this.getEnergy() >= 12;
    }

    @Override
    protected void useSpecial(List<CrewMember> allMembers) {
        int cost = 12;
        this.setEnergy(this.getEnergy() - cost);
        this.lastAction = "Smash Hit";
        this.lastActionCost = cost;
        
        for (CrewMember cm : allMembers) {
            cm.setHp(cm.getHp() - 10);
        }
    }

    @Override
    public String getSpecialAttackName() {
        return "Smash Hit";
    }

    @Override
    public String getSpecialPowerDescription() {
        return "Hits all members for 10 HP.";
    }

    public void heal() {
        this.setHp(this.getHp() + 7);
    }
}
