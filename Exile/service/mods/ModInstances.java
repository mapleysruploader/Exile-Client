package Exile.service.mods;

import Exile.layout.gui.hud.HUDManager;
import Exile.service.mods.impl.*;
import Exile.service.mods.impl.modtogglesprint.ModToggleSprint;

public class ModInstances {

    private static ModTestMod modTestmod;
    private static ModArmorStatus modArmorStatus;
    private static ModKeyStrokes modKeyStrokes;
    private static ModToggleSprint modToggleSprint;
    private static ModFreelook modFreelook;

    private static ModCPS modCPS;

    public static void register(HUDManager api) {
        modTestmod = new ModTestMod();
        api.register(modTestmod);
        modArmorStatus = new ModArmorStatus();
        api.register(modArmorStatus);
        modKeyStrokes = new ModKeyStrokes();
        api.register(modKeyStrokes);
        modCPS = new ModCPS();
        api.register(modCPS);
        modToggleSprint = new ModToggleSprint();
        api.register(modToggleSprint);
        modToggleSprint.setEnabled(true);
        modFreelook = new ModFreelook();
        api.register(modFreelook);
    }

    public static ModTestMod getModTestmod() {
        return modTestmod;
    }
    public static ModArmorStatus getModArmorStatus() {
        return modArmorStatus;
    }
    public static ModKeyStrokes getModKeyStrokes() {
        return modKeyStrokes;
    }
    public static ModCPS modCPS() { return modCPS; }
    public static ModToggleSprint getModToggleSprint() {
        return modToggleSprint;
    }
    public static ModFreelook getModFreelook() {
        return modFreelook;
    }

    public static ModCPS getModCPSMod() {
        return modCPS;
    }
}
