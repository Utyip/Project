package com.example.projrct2;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.Threat.DustVader;
import com.example.projrct2.Threat.ElectroMan;
import com.example.projrct2.Threat.SeragornTheSmasher;
import com.example.projrct2.Threat.Threat;

import java.util.ArrayList;
import java.util.Random;

public class MissonControl {
    private ArrayList<CrewMember> crewMembers;
    private static int totalColonyMissions = 0;
    private Threat currentThreat;

    public MissonControl() {
        this.crewMembers = new ArrayList<>();
        this.currentThreat = createNewThreat();
    }

    public void addCrewMember(CrewMember crewMember) {
        crewMembers.add(crewMember);
    }

    public void removeCrewMember(CrewMember crewMember) {
        crewMembers.remove(crewMember);
    }

    public Threat createNewThreat() {
        Random random = new Random();
        int n = random.nextInt(3);

        if (n == 0) {
            currentThreat = new DustVader("Dust Vader", 50,0,150,150,170,170,30);
        } else if (n == 1) {
            currentThreat = new ElectroMan("Electro Man",60,0,170,170,190,190,40);
        } else {
            currentThreat = new SeragornTheSmasher("Seragorn The Smasher",70,0,200,200,240,240,50);
        }
        return currentThreat;
    }

    public Threat getCurrentThreat() {
        if (currentThreat == null) {
            createNewThreat();
        }
        return currentThreat;
    }

    public void normalAttack(CrewMember crewMember, Threat threat) {
        crewMember.performNormalAction(null, threat);
    }

    public void normalAttack(CrewMember crewMember, CrewMember target, Threat threat) {
        crewMember.performNormalAction(target, threat);
    }

    public void specialAttack(CrewMember specialAttacker, CrewMember target, Threat threat) {
        specialAttacker.performSpecialAction(target, threat);
    }

    public void finishMission() {
        totalColonyMissions++;
        boolean isVictory = currentThreat != null && currentThreat.getHp() <= 0;
        Storage.getInstance().onMissionFinished(isVictory);
    }

    public ArrayList<CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public static int getTotalColonyMissions() {
        return totalColonyMissions;
    }

    public static void setTotalColonyMissions(int total) {
        totalColonyMissions = total;
    }
}
