package dev.purpledlc.command;

import dev.purpledlc.config.ConfigManager;
import dev.purpledlc.module.Module;
import dev.purpledlc.module.ModuleManager;
import dev.purpledlc.util.Compat;

public final class CommandManager {
    public static final String PREFIX = ".";

    public static void run(String line) {
        String[] a = line.trim().split("\\s+");
        if (a.length == 0 || a[0].isEmpty()) { help(); return; }
        try {
            switch (a[0].toLowerCase()) {
                case "help" -> help();
                case "toggle", "t" -> toggle(a);
                case "bind" -> bind(a);
                case "cfg", "config" -> cfg(a);
                default -> Compat.chat("§cНеизвестная команда. §7Напиши §f.help");
            }
        } catch (Exception e) {
            Compat.chat("§cОшибка: " + e.getMessage());
        }
    }

    private static void help() {
        Compat.chat("§fКоманды §7(префикс §f.§7):");
        Compat.chat("§d.help §7- этот список");
        Compat.chat("§d.toggle <модуль> §7- вкл/выкл модуль");
        Compat.chat("§d.bind add <модуль> <кнопка> §7- повесить бинд (например §f.bind add fullbright b§7)");
        Compat.chat("§d.bind remove <модуль> §7- убрать бинд");
        Compat.chat("§d.bind list §7- список биндов");
        Compat.chat("§d.cfg save <название> §7- сохранить конфиг");
        Compat.chat("§d.cfg load <название> §7- загрузить конфиг");
        Compat.chat("§d.cfg list §7/ §d.cfg delete <название>");
        Compat.chat("§7Открыть ClickGUI: §fRIGHT SHIFT");
    }

    private static Module module(String name) {
        Module m = ModuleManager.get(name);
        if (m == null) throw new IllegalArgumentException("модуль '" + name + "' не найден");
        return m;
    }

    private static void toggle(String[] a) {
        if (a.length < 2) { Compat.chat("§7Использование: §f.toggle <модуль>"); return; }
        Module m = module(a[1]);
        m.toggle();
        Compat.chat(m.name + (m.isEnabled() ? " §aвключён" : " §cвыключен"));
    }

    private static void bind(String[] a) {
        if (a.length >= 2 && a[1].equalsIgnoreCase("list")) {
            boolean any = false;
            for (Module m : ModuleManager.MODULES) {
                if (m.key >= 0) { Compat.chat("§f" + m.name + " §7-> §d" + Compat.keyName(m.key)); any = true; }
            }
            if (!any) Compat.chat("§7Биндов нет.");
            return;
        }
        if (a.length >= 3 && a[1].equalsIgnoreCase("remove")) {
            Module m = module(a[2]);
            m.key = -1;
            Compat.chat("Бинд для " + m.name + " §cудалён");
            return;
        }
        if (a.length >= 4 && a[1].equalsIgnoreCase("add")) {
            Module m = module(a[2]);
            int key = Compat.parseKey(a[3]);
            if (key < 0) throw new IllegalArgumentException("неизвестная кнопка '" + a[3] + "' (примеры: r, b, f6, rshift)");
            m.key = key;
            Compat.chat(m.name + " §7привязан к §d" + Compat.keyName(key));
            return;
        }
        Compat.chat("§7Использование: §f.bind add <модуль> <кнопка> §7| §f.bind remove <модуль> §7| §f.bind list");
    }

    private static void cfg(String[] a) throws Exception {
        if (a.length < 2) { Compat.chat("§7Использование: §f.cfg save|load|list|delete <название>"); return; }
        switch (a[1].toLowerCase()) {
            case "save" -> {
                if (a.length < 3) { Compat.chat("§7Укажи название: §f.cfg save <название>"); return; }
                ConfigManager.save(a[2]);
                Compat.chat("Конфиг §d" + a[2] + " §aсохранён");
            }
            case "load" -> {
                if (a.length < 3) { Compat.chat("§7Укажи название: §f.cfg load <название>"); return; }
                Compat.chat(ConfigManager.load(a[2]) ? "Конфиг §d" + a[2] + " §aзагружен" : "§cТакого конфига нет");
            }
            case "delete" -> {
                if (a.length < 3) { Compat.chat("§7Укажи название"); return; }
                Compat.chat(ConfigManager.delete(a[2]) ? "Конфиг §cудалён" : "§cТакого конфига нет");
            }
            case "list" -> {
                var l = ConfigManager.list();
                Compat.chat(l.isEmpty() ? "§7Конфигов нет." : "§fКонфиги: §d" + String.join("§7, §d", l));
            }
            default -> Compat.chat("§7Использование: §f.cfg save|load|list|delete <название>");
        }
    }
}
