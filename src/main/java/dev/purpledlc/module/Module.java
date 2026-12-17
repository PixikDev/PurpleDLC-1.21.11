package dev.purpledlc.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class Module {
    public final String name;
    public final String description;
    public final Category category;
    public int key = -1;
    private boolean enabled;

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean value) {
        if (enabled == value) return;
        enabled = value;
        if (Minecraft.getInstance().player != null || !value) {
            if (value) onEnable(); else onDisable();
        }
    }

    public void toggle() { setEnabled(!enabled); }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick(Minecraft mc) {}
    /** Для HUD-модулей. */
    public void render(GuiGraphics g, Minecraft mc) {}
}
