package Exile.service.mods.impl.modtogglesprint;

import Exile.service.mods.Mod;
import Exile.service.mods.ModInstances;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.util.MovementInput;

public class ExileMovementInput extends MovementInput {

    private boolean sprint = false;
    private GameSettings gameSettings;
    private int sneakWasPressed = 0;
    private int sprintWasPressed = 0;
    private EntityPlayerSP player;
    private float originalFlySpeed = -1.0F;
    private float boostedFlySpeed = 0;
    private Minecraft mc;

    public ExileMovementInput(GameSettings gameSettings) {
        this.gameSettings = gameSettings;
        this.mc = Minecraft.getMinecraft();
    }

    @Override
    public void updatePlayerMoveState() {

        player = mc.thePlayer;
        moveStrafe = 0.0F;
        moveForward = 0.0F;

        if(gameSettings.keyBindForward.isKeyDown()) {
            moveForward++;
        }
        if(gameSettings.keyBindBack.isKeyDown()) {
            moveForward--;
        }
        if(gameSettings.keyBindLeft.isKeyDown()) {
            moveStrafe++;
        }
        if(gameSettings.keyBindRight.isKeyDown()) {
            moveStrafe--;
        }
        sneak = gameSettings.keyBindSneak.isKeyDown();
        if(sneak) {
            moveStrafe *=0.3F;
            moveForward*=0.3F;
        }

        jump = gameSettings.keyBindJump.isKeyDown();

        if(ModInstances.getModToggleSprint().isEnabled()) {
            //Sprint
            if (gameSettings.keyBindSprint.isKeyDown()) {
                if (sprintWasPressed == 0) {
                    if (sprint) {
                        sprintWasPressed = -1;
                    } else if (player.capabilities.isFlying) {
                        sprintWasPressed = ModInstances.getModToggleSprint().keyHeldTicks + 1;
                    } else {
                        sprintWasPressed = 1;
                    }
                    sprint = !sprint;
                } else if (sprintWasPressed > 0) {
                    sprintWasPressed++;
                }
            } else {
                if ((ModInstances.getModToggleSprint().keyHeldTicks > 0) && (sprintWasPressed > ModInstances.getModToggleSprint().keyHeldTicks)) {
                    sprint = false;
                }
                sprintWasPressed = 0;
            }

            if (sprint && moveForward == 1.0F && player.onGround && !player.isUsingItem() && !player.isPotionActive(Potion.blindness)) {
                player.setSprinting(true);
            }
        }
    }
    public String getDisplayText() {
        String displayText = "";

        boolean isHoldingSprint = gameSettings.keyBindSprint.isKeyDown();

        if(sprint) {
            if(isHoldingSprint) {
                displayText += "[Sprinting (Key held)";
            } else {
                displayText += "[Sprinting (Toggled)]";
            }
        }

        return displayText.trim();
    }
}
