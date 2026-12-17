package dev.purpledlc.module;

import dev.purpledlc.module.modules.*;
import dev.purpledlc.util.Compat;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    public static final List<Module> MODULES = new ArrayList<>();
    private static final boolean[] WAS_DOWN = new boolean[512];

    public static void init() {
        MODULES.add(new AutoSprint());
        MODULES.add(new NoJumpDelay());
        MODULES.add(new AutoTool());
        MODULES.add(new FullBright());
        MODULES.add(new Watermark());
        MODULES.add(new KeybindsHud());
        MODULES.add(new PotionsHud());
        // по умолчанию включено только оформление
        get("Watermark").setEnabled(true);
        get("Keybinds").setEnabled(true);
        get("Potions").setEnabled(true);
    }

    public static Module get(String name) {
        for (Module m : MODULES) if (m.name.equalsIgnoreCase(name)) return m;
        return null;
    }

    public static List<Module> byCategory(Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : MODULES) if (m.category == c) out.add(m);
        return out;
    }

    public static void tick(Minecraft mc) {
        if (mc.player == null) return;
        // бинды: только когда нет открытого экрана (в чате/GUI не срабатывают)
        if (mc.screen == null) {
            for (Module m : MODULES) {
                if (m.key < 0 || m.key >= WAS_DOWN.length) continue;
                boolean down = Compat.isKeyDown(m.key);
                if (down && !WAS_DOWN[m.key]) m.toggle();
                WAS_DOWN[m.key] = down;
            }
        }
        for (Module m : MODULES) if (m.isEnabled()) m.onTick(mc);
    }
}
