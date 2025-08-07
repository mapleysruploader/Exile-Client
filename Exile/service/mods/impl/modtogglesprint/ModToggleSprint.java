package Exile.service.mods.impl.modtogglesprint;

import Exile.layout.gui.hud.ScreenPosition;
import Exile.service.mods.ModDraggable;
import net.minecraft.client.Minecraft;

public class ModToggleSprint extends ModDraggable {

    //settings
    public boolean flyBoost = false;
    public float flyBoostAmount = 4;
    public int keyHeldTicks = 7;
    @Override
    public int getWidth() {
        if(mc.thePlayer == null) {
            return 1;
        } else {
            return font.getStringWidth(mc.thePlayer.movementInput.getDisplayText());
        }
    }

    @Override
    public int getHeight() {
        return font.FONT_HEIGHT;
    }

    @Override
    public void render(ScreenPosition pos) {
        font.drawString(mc.thePlayer.movementInput.getDisplayText(), pos.getAbsoluteX(), pos.getAbsoluteY(), -1);
    }

    @Override
    public void renderDummy(ScreenPosition pos) {
        font.drawString(mc.thePlayer.movementInput.getDisplayText(), pos.getAbsoluteX(), pos.getAbsoluteY(), -1);
    }

    @Override
    public void save(ScreenPosition pos) {
        this.pos = pos;
    }

    @Override
    public ScreenPosition load() {
        return pos;
    }
}
