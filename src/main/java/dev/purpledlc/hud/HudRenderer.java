package dev.purpledlc.hud;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import dev.purpledlc.module.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class HudRenderer {
    public static void init() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath("purpledlc", "hud"),
                (graphics, deltaTracker) -> {
                    Minecraft mc = Minecraft.getInstance();
                    if (mc.player == null || mc.options.hideGui) return;
                    for (Module m : ModuleManager.byCategory(Category.HUD)) {
                        if (m.isEnabled()) m.render(graphics, mc);
                    }
                });
    }
}
