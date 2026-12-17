package dev.purpledlc.module.modules;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import dev.purpledlc.module.ModuleManager;
import dev.purpledlc.util.Compat;
import dev.purpledlc.util.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import java.util.ArrayList;
import java.util.List;

public class PotionsHud extends Module {
    public PotionsHud() { super("Potions", "Активные эффекты и время", Category.HUD); }

    @Override public void render(GuiGraphics g, Minecraft mc) {
        List<String> names = new ArrayList<>();
        List<String> times = new ArrayList<>();
        List<Boolean> good = new ArrayList<>();
        for (MobEffectInstance e : mc.player.getActiveEffects()) {
            if (e.isInfiniteDuration() && e.getEffect().equals(MobEffects.NIGHT_VISION)
                    && ModuleManager.get("FullBright").isEnabled()) continue; // свой же FullBright не показываем
            String n = e.getEffect().value().getDisplayName().getString();
            if (e.getAmplifier() > 0) n += " " + (e.getAmplifier() + 1);
            int s = e.getDuration() / 20;
            names.add(n);
            times.add(e.isInfiniteDuration() ? "∞" : String.format("%d:%02d", s / 60, s % 60));
            good.add(e.getEffect().value().isBeneficial());
        }
        if (names.isEmpty()) return;

        int w = 90;
        for (int i = 0; i < names.size(); i++) w = Math.max(w, Compat.width(names.get(i) + "  " + times.get(i)) + 14);
        int sw = mc.getWindow().getGuiScaledWidth();
        int x = sw - w - 6, y = 6, h = 16 + names.size() * 11;
        Theme.panel(g, x, y, x + w, y + h);
        Compat.text(g, "Potions", x + 6, y + 5, Theme.accent(0.8f));
        int ly = y + 17;
        for (int i = 0; i < names.size(); i++) {
            Compat.text(g, names.get(i), x + 6, ly, good.get(i) ? Theme.TEXT : 0xFFFF7A90);
            Compat.text(g, times.get(i), x + w - 6 - Compat.width(times.get(i)), ly, Theme.TEXT_DIM);
            ly += 11;
        }
    }
}
