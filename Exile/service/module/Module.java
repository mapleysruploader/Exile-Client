package Exile.service.module;

import net.minecraft.client.Minecraft;

public class Module {

    public String name, description;
    public boolean enabled, hidden;
    public int key;
    public ModuleCategory cat;
    public static final Minecraft mc = Minecraft.getMinecraft();

    public Module(String name, String description, int key, ModuleCategory cat) {
        this.name = name;
        this.description = description;
        this.key = key;
        this.cat = cat;
    }

    public void onEnable() {

    }

    public void onDisable() {

    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }

    public void toggle() {
        enabled = !enabled;
        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

}