package dev.purpledlc.module.modules;

import dev.purpledlc.module.Category;
import dev.purpledlc.module.Module;
import dev.purpledlc.util.Compat;
import dev.purpledlc.util.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class Watermark extends Module {
    public Watermark() { super("Watermark", "Название клиента, ник и FPS", Category.HUD); }

    @Override public void render(GuiGraphics g, Minecraft mc) {
        String brand = "Purple";
        String dlc = "DLC";
        String info = " | " + mc.getUser().getName() + " | " + mc.getFps() + " fps";
        int w = Compat.width(brand + dlc + info) + 12;
        int x = 6, y = 6;
        Theme.panel(g, x, y, x + w, y + 17);
        int tx = x + 6;
        Compat.text(g, brand, tx, y + 5, Theme.accent(0));
        tx += Compat.width(brand);
        Compat.text(g, dlc, tx, y + 5, Theme.accent(1.2f));
        tx += Compat.width(dlc);
        Compat.text(g, info, tx, y + 5, Theme.TEXT);
    }
}
