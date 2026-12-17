package dev.purpledlc.gui;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import dev.purpledlc.module.ModuleManager;
import dev.purpledlc.util.Compat;
import dev.purpledlc.util.Theme;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.EnumMap;
import java.util.Map;

public class ClickGuiScreen extends Screen {
    private static final int W = 112, HEADER = 18, ROW = 16;

    /** Позиции панелей запоминаем между открытиями. */
    private static final Map<Category, int[]> POS = new EnumMap<>(Category.class);

    private Category dragging;
    private int dragDx, dragDy;
    private Module binding;
    private long openedAt;

    public ClickGuiScreen() {
        super(Component.literal("PurpleDLC"));
        if (POS.isEmpty()) {
            int x = 24;
            for (Category c : Category.values()) { POS.put(c, new int[]{x, 30}); x += W + 10; }
        }
    }

    @Override protected void init() { openedAt = System.currentTimeMillis(); }

    @Override public boolean isPauseScreen() { return false; }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        // анимация появления: затемнение плавно нарастает
        float t = Math.min(1f, (System.currentTimeMillis() - openedAt) / 220f);
        Compat.fill(g, 0, 0, width, height, ((int) (150 * t) << 24) | 0x0A0514);
        Theme.hGradient(g, 0, height - 3, width, height, Theme.accent(0), Theme.accent(2f));

        String title = "PurpleDLC";
        Compat.text(g, title, width / 2 - Compat.width(title) / 2, 8, Theme.accent(0));
        String hint = binding != null ? "Нажми кнопку для " + binding.name + " (Esc - сбросить)"
                : "ЛКМ - вкл/выкл   ПКМ - назначить бинд   Тяни за заголовок";
        Compat.text(g, hint, width / 2 - Compat.width(hint) / 2, 19, Theme.TEXT_DIM);

        int slide = (int) ((1 - t) * -12);
        for (Category c : Category.values()) {
            int[] p = POS.get(c);
            int x = p[0], y = p[1] + slide;
            var mods = ModuleManager.byCategory(c);
            int h = HEADER + mods.size() * ROW + 3;
            Theme.panel(g, x, y, x + W, y + h);
            Compat.text(g, c.title, x + 7, y + 6, Theme.accent(c.ordinal() * 0.6f));

            int ry = y + HEADER;
            for (Module m : mods) {
                boolean hover = mx >= x && mx < x + W && my >= ry && my < ry + ROW;
                if (m.isEnabled()) {
                    Theme.hGradient(g, x + 2, ry, x + W - 2, ry + ROW, 0x887C3AED, 0x88D946EF);
                } else if (hover) {
                    Compat.fill(g, x + 2, ry, x + W - 2, ry + ROW, Theme.ROW_HOVER);
                }
                Compat.text(g, m.name, x + 7, ry + 4, m.isEnabled() ? 0xFFFFFFFF : Theme.TEXT);
                String k = binding == m ? "..." : (m.key >= 0 ? Compat.keyName(m.key) : "");
                if (!k.isEmpty()) Compat.text(g, k, x + W - 6 - Compat.width(k), ry + 4, Theme.TEXT_DIM);
                ry += ROW;
            }
        }

        // подсказка с описанием модуля под курсором
        for (Category c : Category.values()) {
            int[] p = POS.get(c);
            int ry = p[1] + HEADER;
            for (Module m : ModuleManager.byCategory(c)) {
                if (mx >= p[0] && mx < p[0] + W && my >= ry && my < ry + ROW) {
                    int tw = Compat.width(m.description) + 10;
                    Theme.panel(g, mx + 8, my + 6, mx + 8 + tw, my + 22);
                    Compat.text(g, m.description, mx + 13, my + 11, Theme.TEXT);
                }
                ry += ROW;
            }
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent e, boolean dbl) {
        double mx = e.x(), my = e.y();
        int btn = e.button();
        for (Category c : Category.values()) {
            int[] p = POS.get(c);
            if (mx < p[0] || mx >= p[0] + W) continue;
            if (my >= p[1] && my < p[1] + HEADER) {
                dragging = c; dragDx = (int) mx - p[0]; dragDy = (int) my - p[1];
                return true;
            }
            int ry = p[1] + HEADER;
            for (Module m : ModuleManager.byCategory(c)) {
                if (my >= ry && my < ry + ROW) {
                    if (btn == 0) m.toggle();
                    else if (btn == 1) binding = m;
                    return true;
                }
                ry += ROW;
            }
        }
        return super.mouseClicked(e, dbl);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent e, double dx, double dy) {
        if (dragging != null) {
            int[] p = POS.get(dragging);
            p[0] = (int) e.x() - dragDx;
            p[1] = (int) e.y() - dragDy;
            return true;
        }
        return super.mouseDragged(e, dx, dy);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent e) {
        dragging = null;
        return super.mouseReleased(e);
    }

    @Override
    public boolean keyPressed(KeyEvent e) {
        if (binding != null) {
            binding.key = e.key() == 256 ? -1 : e.key(); // 256 = Esc
            binding = null;
            return true;
        }
        return super.keyPressed(e);
    }
}
