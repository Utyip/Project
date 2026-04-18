package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;
import java.util.List;

public class SeragornTheSmasher extends Threat {

    public SeragornTheSmasher(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        super(name, skill, resilience, energy, maxEnergy, hp, maxHp, power);
    }

    @Override
    protected boolean canUseSpecial() {
        return this.energy >= 12;
    }

    @Override
    protected void useSpecial(List<CrewMember> allMembers) {
        int cost = 12;
        this.energy -= cost;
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

    // A power of the threat which heals the threat.
    public void heal() {
        this.hp += 7;
    }
}
