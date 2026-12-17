package dev.purpledlc.module.modules;

import dev.purpledlc.mixin.LivingEntityAccessor;
import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import net.minecraft.client.Minecraft;

public class NoJumpDelay extends Module {
    public NoJumpDelay() { super("NoJumpDelay", "Убирает задержку между прыжками", Category.MOVEMENT); }

    @Override public void onTick(Minecraft mc) {
        ((LivingEntityAccessor) mc.player).purple$setNoJumpDelay(0);
    }
}
