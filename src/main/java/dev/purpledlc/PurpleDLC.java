package dev.purpledlc;

import dev.purpledlc.command.CommandManager;
import dev.purpledlc.config.ConfigManager;
import dev.purpledlc.gui.ClickGuiScreen;
import dev.purpledlc.hud.HudRenderer;
import dev.purpledlc.module.ModuleManager;
import dev.purpledlc.util.Compat;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PurpleDLC implements ClientModInitializer {
    public static final String NAME = "PurpleDLC";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);
    public static final int GUI_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;
    private boolean guiWasDown;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        try { ConfigManager.load("default"); } catch (Exception e) { LOG.warn("default config not loaded", e); }
        HudRenderer.init();

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            ModuleManager.tick(mc);
            boolean down = mc.player != null && mc.screen == null && Compat.isKeyDown(GUI_KEY);
            if (down && !guiWasDown) mc.setScreen(new ClickGuiScreen());
            guiWasDown = down;
        });

        // команды вида ".help" перехватываются до отправки в чат
        ClientSendMessageEvents.ALLOW_CHAT.register(message -> {
            if (message.startsWith(CommandManager.PREFIX)) {
                CommandManager.run(message.substring(CommandManager.PREFIX.length()));
                return false;
            }
            return true;
        });

        ClientLifecycleEvents.CLIENT_STOPPING.register(mc -> {
            try { ConfigManager.save("default"); } catch (Exception ignored) {}
        });
        LOG.info("{} loaded", NAME);
    }
}
