package dev.purpledlc.module.modules;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import net.minecraft.client.Minecraft;

public class AutoSprint extends Module {
    public AutoSprint() { super("AutoSprint", "Автоматический спринт при движении вперёд", Category.MOVEMENT); }

    @Override public void onTick(Minecraft mc) {
        if (mc.screen == null && mc.options.keyUp.isDown()) mc.options.keySprint.setDown(true);
    }

    @Override public void onDisable() { Minecraft.getInstance().options.keySprint.setDown(false); }
}
