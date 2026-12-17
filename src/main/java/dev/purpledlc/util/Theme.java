package dev.purpledlc.util;

import net.minecraft.client.gui.GuiGraphics;

public final class Theme {
    private Theme() {}

    public static final int BG        = 0xE60F0A1A;
    public static final int BG_SOFT   = 0xCC1B1230;
    public static final int ROW_HOVER = 0x40A855F7;
    public static final int TEXT      = 0xFFEDE9FE;
    public static final int TEXT_DIM  = 0xFF8B7AA8;
    public static final int PURPLE_A  = 0xFF7C3AED;
    public static final int PURPLE_B  = 0xFFD946EF;

    public static int lerp(int a, int b, float t) {
        t = Math.max(0, Math.min(1, t));
        int aa = (a >>> 24) & 255, ar = (a >> 16) & 255, ag = (a >> 8) & 255, ab = a & 255;
        int ba = (b >>> 24) & 255, br = (b >> 16) & 255, bg = (b >> 8) & 255, bb = b & 255;
        return ((int) (aa + (ba - aa) * t) << 24) | ((int) (ar + (br - ar) * t) << 16)
             | ((int) (ag + (bg - ag) * t) << 8) | (int) (ab + (bb - ab) * t);
    }

    /** Плавно переливающийся фиолетовый; offset сдвигает фазу. */
    public static int accent(float offset) {
        double t = System.currentTimeMillis() / 900.0 + offset;
        return lerp(PURPLE_A, PURPLE_B, (float) (Math.sin(t) * 0.5 + 0.5));
    }

    public static void hGradient(GuiGraphics g, int x1, int y1, int x2, int y2, int c1, int c2) {
        int w = x2 - x1;
        for (int i = 0; i < w; i += 2) {
            Compat.fill(g, x1 + i, y1, Math.min(x1 + i + 2, x2), y2, lerp(c1, c2, i / (float) w));
        }
    }

    /** "Скруглённая" рамка-панель: фон + тонкая цветная линия сверху. */
    public static void panel(GuiGraphics g, int x1, int y1, int x2, int y2) {
        Compat.fill(g, x1, y1 + 1, x2, y2 - 1, BG);
        Compat.fill(g, x1 + 1, y1, x2 - 1, y1 + 1, BG);
        Compat.fill(g, x1 + 1, y2 - 1, x2 - 1, y2, BG);
        hGradient(g, x1 + 1, y1, x2 - 1, y1 + 1, accent(0), accent(1.5f));
    }
}
