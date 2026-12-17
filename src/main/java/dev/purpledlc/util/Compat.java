package dev.purpledlc.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * ВСЕ вызовы, которые часто меняются между версиями Minecraft, собраны здесь.
 * Если после обновления что-то не компилируется - чинить нужно скорее всего только этот файл.
 */
public final class Compat {
    private Compat() {}

    public static Minecraft mc() { return Minecraft.getInstance(); }

    // ---------- рендер ----------
    public static void fill(GuiGraphics g, int x1, int y1, int x2, int y2, int color) {
        g.fill(x1, y1, x2, y2, color);
    }

    public static void text(GuiGraphics g, String s, int x, int y, int color) {
        g.drawString(mc().font, s, x, y, color, true);
    }

    public static int width(String s) { return mc().font.width(s); }

    // ---------- ввод ----------
    public static boolean isKeyDown(int key) {
        if (key < 0) return false;
        return GLFW.glfwGetKey(mc().getWindow().handle(), key) == GLFW.GLFW_PRESS;
    }

    public static String keyName(int key) {
        if (key < 0) return "NONE";
        return InputConstants.Type.KEYSYM.getOrCreate(key).getDisplayName().getString().toUpperCase();
    }

    /** "r", "rshift", "f6" -> GLFW код, либо -1 если не найдено. */
    public static int parseKey(String name) {
        try {
            return InputConstants.getKey("key.keyboard." + name.toLowerCase().replace(' ', '.')).getValue();
        } catch (Exception e) {
            return -1;
        }
    }

    // ---------- чат ----------
    public static void chat(String msg) {
        if (mc().player != null) {
            mc().player.displayClientMessage(Component.literal("§d[PurpleDLC]§r " + msg), false);
        }
    }
}
