package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.List;

public class SeragornTheSmasher extends Threat{

    public SeragornTheSmasher(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        super( name, skill, resilience, energy, maxEnergy, hp, maxHp, power);
    }

    public void smashHit(List<CrewMember> crewMembersToSmash) {

        // Special power of the threats which gives a big blow to all the crewmembers
        for (CrewMember crewMemberToSmash : crewMembersToSmash) {
            double newHp = crewMemberToSmash.getHp() - 10;
            crewMemberToSmash.setHp(newHp);
        }

        this.energy =- 9;

    }

    // A power of the threat which heals the threat.
    public void heal() {
        this.hp += 7;
    }

}
