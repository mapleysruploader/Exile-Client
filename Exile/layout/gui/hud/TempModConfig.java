package Exile.layout.gui.hud;

import Exile.Client;
import Exile.layout.gui.AccountManager;
import Exile.layout.gui.hud.LunarButton;
import Exile.service.mods.ModInstances;
import Exile.service.mods.impl.ModKeyStrokes;
import Exile.util.RoundedUtils;
import net.minecraft.client.gui.*;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

public class TempModConfig extends GuiScreen {
    public String ParseOnOff(boolean a) {
        if(a) {
            return "On";
        } else {
            return "Off";
        }
    }
    @Override
    public void initGui() {
        GuiButton changeButton = new GuiButton(4, 4, 16, "Change");
        changeButton.setWidth(fontRendererObj.getStringWidth("Change") + 4);
        this.buttonList.add(new GuiButton(0, this.width/2-100, this.height / 2-50 + 0, "Keystrokes: " + ParseOnOff(ModInstances.getModKeyStrokes().isEnabled())));
        this.buttonList.add(new GuiButton(1, this.width/2-100, this.height / 2-50+ 25, "Toggle Sprint: " + ParseOnOff(ModInstances.getModToggleSprint().isEnabled())));
        this.buttonList.add(new GuiButton(2, this.width/2-100, this.height / 2-50 + 50, "Armor HUD: " + ParseOnOff(ModInstances.getModArmorStatus().isEnabled())));
        this.buttonList.add(new GuiButton(3, this.width/2-100, this.height / 2-50 + 75, "FPS: " + ParseOnOff(ModInstances.getModTestmod().isEnabled())));
        this.buttonList.add(new GuiButton(4, this.width/2-100, this.height / 2-50 + 100, "CPS: " + ParseOnOff(ModInstances.getModCPSMod().isEnabled())));
        //this.buttonList.add(new LunarButton());
        this.buttonList.add(changeButton);

        super.initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        FontRenderer fr = mc.fontRendererObj;
        ScaledResolution sr = new ScaledResolution(mc);
        int hW = sr.getScaledWidth() - (sr.getScaledWidth()) / 2;
        int hH = sr.getScaledHeight() - (sr.getScaledHeight()) / 2;
        this.fontRendererObj.drawString("Developed by Exile Team with <3", this.width - fontRendererObj.getStringWidth("Developed by Exile Team") -4, this.height-12, -1);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if(button.id == 0) {
            ModInstances.getModKeyStrokes().setEnabled(!ModInstances.getModKeyStrokes().isEnabled());
        }
        if(button.id == 1) {
            ModInstances.getModToggleSprint().setEnabled(!ModInstances.getModToggleSprint().isEnabled());
        }
        if(button.id == 2) {
            ModInstances.getModArmorStatus().setEnabled(!ModInstances.getModArmorStatus().isEnabled());
        }
        if(button.id == 3) {
            ModInstances.getModTestmod().setEnabled(!ModInstances.getModTestmod().isEnabled());
        }
        if(button.id == 4) {
            ModInstances.getModCPSMod().setEnabled(!ModInstances.getModCPSMod().isEnabled());
        }
        super.actionPerformed(button);
    }
}
