package com.example.projrct2.Threat;

import com.example.projrct2.CrewMembers.CrewMember;

import java.util.List;

public class ElectroMan extends Threat {

    public ElectroMan(String name, float skill, int resilience, float energy, float maxEnergy, float hp, float maxHp, float power) {
        super( name, skill, resilience, energy, maxEnergy, hp, maxHp, power);
    }

    public void sparkHit(List<CrewMember> crewMembersToSpark) {

        // Special power of the threats which sparks all the crewmembers
        for (CrewMember crewMemberToSpark : crewMembersToSpark) {

            double newHp = crewMemberToSpark.getHp() - 4;
            crewMemberToSpark.setHp(newHp);

            double newPower = crewMemberToSpark.getPower() - 5;
            crewMemberToSpark.setPower(newPower);

        }

        this.energy =- 7;

    }

    // A power of the threat which heals the threat.
    public void heal() {
        this.hp += 7;
    }

}
