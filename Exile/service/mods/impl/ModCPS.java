package Exile.service.mods.impl;
import Exile.layout.gui.hud.ScreenPosition;
import Exile.service.mods.ModDraggable;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

public class ModCPS extends ModDraggable {

    //CPS 1
    private List<Long> clicks = new ArrayList<Long>();
    private boolean wasPressed;
    private long lastPressed;

    //CPS 2

    private List<Long> clicks2 = new ArrayList<Long>();
    private boolean wasPressed2;
    private long lastPressed2;

    String text = "" + getCPS();

    @Override
    public int getWidth() {
        return 12;
    }

    @Override
    public int getHeight() {
        return font.FONT_HEIGHT;
    }

    @Override
    public void render(ScreenPosition pos) {
        final boolean lpressed = Mouse.isButtonDown(0);
        final boolean rpressed = Mouse.isButtonDown(1);

        if(lpressed != this.wasPressed) {
            this.lastPressed = System.currentTimeMillis() + 10;
            this.wasPressed = lpressed;
            if(lpressed) {
                this.clicks.add(this.lastPressed);
            }
        }

        if(rpressed != this.wasPressed2) {
            this.lastPressed2 = System.currentTimeMillis() + 10;
            this.wasPressed2 = rpressed;
            if(rpressed) {
                this.clicks2.add(this.lastPressed2);
            }
        }
        font.drawString(getCPS() + " CPS", pos.getAbsoluteX() + 1 , pos.getAbsoluteY() + 1, -1);
        font.drawString(getCPS2() + " CPS", pos.getAbsoluteX() + 35, pos.getAbsoluteY() + 1, -1);
    }

    public void renderDummy(ScreenPosition pos) {
        font.drawString(getCPS() + " CPS", pos.getAbsoluteX() + 1 , pos.getAbsoluteY() + 1, -1);
        font.drawString(getCPS2() + " CPS", pos.getAbsoluteX() + 35, pos.getAbsoluteY() + 1, -1);
    }

    private int getCPS() {
        final long time = System.currentTimeMillis();
        this.clicks.removeIf(aLong -> aLong + 1000 < time);
        return this.clicks.size();
    }

    private int getCPS2() {
        final long time2 = System.currentTimeMillis();
        this.clicks2.removeIf(aLong2 -> aLong2 + 1000 < time2);
        return this.clicks2.size();
    }

}