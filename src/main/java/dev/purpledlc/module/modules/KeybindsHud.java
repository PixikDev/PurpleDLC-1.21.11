package dev.purpledlc.module.modules;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import dev.purpledlc.module.ModuleManager;
import dev.purpledlc.util.Compat;
import dev.purpledlc.util.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.List;

public class KeybindsHud extends Module {
    public KeybindsHud() { super("Keybinds", "Список модулей с биндами", Category.HUD); }

    @Override public void render(GuiGraphics g, Minecraft mc) {
        List<Module> bound = new ArrayList<>();
        for (Module m : ModuleManager.MODULES) if (m.key >= 0 && m.category != Category.HUD) bound.add(m);
        if (bound.isEmpty()) return;

        int w = 100;
        for (Module m : bound) w = Math.max(w, Compat.width(m.name + "  [" + Compat.keyName(m.key) + "]") + 14);
        int x = 6, y = 30, h = 16 + bound.size() * 11;
        Theme.panel(g, x, y, x + w, y + h);
        Compat.text(g, "Keybinds", x + 6, y + 5, Theme.accent(0.5f));
        int ly = y + 17;
        for (Module m : bound) {
            int col = m.isEnabled() ? Theme.TEXT : Theme.TEXT_DIM;
            Compat.text(g, m.name, x + 6, ly, col);
            String k = "[" + Compat.keyName(m.key) + "]";
            Compat.text(g, k, x + w - 6 - Compat.width(k), ly, m.isEnabled() ? Theme.PURPLE_B : Theme.TEXT_DIM);
            ly += 11;
        }
    }
}
