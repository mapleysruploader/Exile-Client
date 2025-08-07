package Exile.service.mods.impl;

import Exile.layout.gui.hud.ScreenPosition;
import Exile.service.event.EventTarget;
import Exile.service.event.impl.KeyEvent;
import Exile.service.mods.ModDraggable;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.Display;

public class ModFreelook extends ModDraggable {

    private boolean returnOnRelease = true;
    private boolean freelookToggled = false;

    private float cameraYaw = 0F;
    private float cameraPitch = 0F;
    private int previousMode = 0; // Previous F5 State

    @EventTarget
    public void keyboardEvent(KeyEvent e) {
        if(e.getKey() == mc.gameSettings.CLIENT_FREELOOK_MOD.getKeyCode()) {
            if(Keyboard.getEventKeyState()) {
                freelookToggled = !freelookToggled;

                cameraYaw = mc.thePlayer.rotationYaw;
                cameraPitch = mc.thePlayer.rotationPitch;

                if(freelookToggled) {
                    previousMode = mc.gameSettings.thirdPersonView;
                    mc.gameSettings.thirdPersonView = 1;
                } else {
                    mc.gameSettings.thirdPersonView = previousMode;
                }
            } else if(returnOnRelease) {
                freelookToggled = false;
                mc.gameSettings.thirdPersonView = previousMode;
            }
        }
        if(e.getKey() == mc.gameSettings.keyBindTogglePerspective.getKeyCode()) {
            freelookToggled = false;
        }
    }

    public float getCameraYaw() {
        return freelookToggled ? cameraYaw : mc.thePlayer.rotationYaw;
    }

    public float getCameraPitch() {
        return freelookToggled ? cameraPitch : mc.thePlayer.rotationPitch;
    }

    public boolean overrideMouse() {
//Copied from EntityRenderer
        if(mc.inGameHasFocus && Display.isActive()) {

            if(!freelookToggled) {
                return true;
            }

            mc.mouseHelper.mouseXYChange();
            float f1 = mc.gameSettings.mouseSensitivity * 0.6F + 0.2F;
            float f2 = f1 * f1 * f1 * 8.0F;
            float f3 = (float) mc.mouseHelper.deltaX * f2;
            float f4 = (float) mc.mouseHelper.deltaY * f2;

            cameraYaw += f3 * 0.15F;
            cameraPitch += f4 * 0.15F;

            if (cameraPitch > 90) cameraPitch = 90;
            if (cameraPitch < -90) cameraPitch = -90;
        }
        return false;
    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public void render(ScreenPosition pos) {

    }
}
