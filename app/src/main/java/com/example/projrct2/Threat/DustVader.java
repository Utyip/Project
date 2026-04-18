package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;
import java.util.List;

public class DustVader extends Threat {

    public DustVader(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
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
        this.lastAction = "Dust Storm";
        this.lastActionCost = cost;
        
        for (CrewMember cm : allMembers) {
            cm.setHp(cm.getHp() - 5);
            cm.setEnergy(cm.getEnergy() - 4);
        }
    }

    @Override
    public String getSpecialAttackName() {
        return "Dust Storm";
    }

    @Override
    public String getSpecialPowerDescription() {
        return "Hits all members for 5 HP and drains 4 Energy.";
    }

    // A power of the threat which heals the threat.
    public void heal() {
        this.hp += 7;
    }
}
