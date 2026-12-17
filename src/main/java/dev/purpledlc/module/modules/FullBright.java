package dev.purpledlc.module.modules;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class FullBright extends Module {
    public FullBright() { super("FullBright", "Максимальная яркость (клиентский ночной глаз)", Category.RENDER); }

    @Override public void onTick(Minecraft mc) {
        MobEffectInstance cur = mc.player.getEffect(MobEffects.NIGHT_VISION);
        if (cur == null || !cur.isInfiniteDuration()) {
            mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,
                    MobEffectInstance.INFINITE_DURATION, 0, false, false, false));
        }
    }

    @Override public void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.removeEffect(MobEffects.NIGHT_VISION);
    }
}
