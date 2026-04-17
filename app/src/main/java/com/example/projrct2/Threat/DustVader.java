package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.List;

public class DustVader extends Threat{

    public DustVader(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        super( name, skill, resilience, energy, maxEnergy, hp, maxHp, power);
    }

    public void dustStorm(List<CrewMember> crewMembersToDust) {

        // Special power of the threats which sparks all the crewmembers
        for (CrewMember crewMemberToDust : crewMembersToDust) {

            double newHp = crewMemberToDust.getHp() - 5;
            crewMemberToDust.setHp(newHp);

            double newEnergy = crewMemberToDust.getEnergy() - 4;
            crewMemberToDust.setEnergy(newEnergy);

        }

        this.energy =- 5;

    }

    // A power of the threat which heals the threat.
    public void heal() {
        this.hp += 7;
    }


}
