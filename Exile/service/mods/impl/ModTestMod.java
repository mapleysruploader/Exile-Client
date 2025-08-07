package Exile.service.mods.impl;

import Exile.layout.gui.hud.ScreenPosition;
import Exile.service.mods.ModDraggable;
import net.minecraft.client.Minecraft;

public class ModTestMod extends ModDraggable {


    @Override
    public int getWidth() {
        return font.getStringWidth("FPS: " + Minecraft.getDebugFPS());
    }

    @Override
    public int getHeight() {
        return font.FONT_HEIGHT;
    }

    @Override
    public void render(ScreenPosition pos) {
        font.drawString("FPS: " + Minecraft.getDebugFPS(), pos.getAbsoluteX(), pos.getAbsoluteY(), -1);
    }

    @Override
    public void renderDummy(ScreenPosition pos) {
        font.drawString("FPS: " + Minecraft.getDebugFPS(), pos.getAbsoluteX(), pos.getAbsoluteY(), -1);
    }
}
