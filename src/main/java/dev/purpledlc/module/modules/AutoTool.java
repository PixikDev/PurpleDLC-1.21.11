package dev.purpledlc.module.modules;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class AutoTool extends Module {
    private int previousSlot = -1;

    public AutoTool() { super("AutoTool", "Берёт лучший инструмент из хотбара при ломании блока", Category.PLAYER); }

    @Override public void onTick(Minecraft mc) {
        Inventory inv = mc.player.getInventory();
        HitResult hit = mc.hitResult;

        if (mc.screen == null && mc.options.keyAttack.isDown()
                && hit instanceof BlockHitResult bhr && hit.getType() == HitResult.Type.BLOCK) {
            BlockState state = mc.level.getBlockState(bhr.getBlockPos());
            float best = 1.0f;
            int bestSlot = -1;
            for (int i = 0; i < 9; i++) {
                ItemStack stack = inv.getItem(i);
                float speed = stack.getDestroySpeed(state);
                if (speed > best) { best = speed; bestSlot = i; }
            }
            if (bestSlot >= 0 && bestSlot != inv.getSelectedSlot()) {
                if (previousSlot < 0) previousSlot = inv.getSelectedSlot();
                inv.setSelectedSlot(bestSlot);
            }
        } else {
            restore(mc);
        }
    }

    private void restore(Minecraft mc) {
        if (previousSlot >= 0 && mc.player != null) mc.player.getInventory().setSelectedSlot(previousSlot);
        previousSlot = -1;
    }

    @Override public void onDisable() { restore(Minecraft.getInstance()); }
}
