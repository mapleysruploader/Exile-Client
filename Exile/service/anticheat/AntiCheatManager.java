package Exile.service.anticheat;

import Exile.service.anticheat.impl.player.TimerCheck;

import java.util.ArrayList;

public class AntiCheatManager {

    public ArrayList<Exile.service.anticheat.AntiCheat> checks = new ArrayList<>();

    public AntiCheatManager() {
        checks.add(new TimerCheck());
    }

    public AntiCheat getCheck(String name) {
        return checks.stream().filter(check -> check.getCheckName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}
