package dev.purpledlc.config;

import com.google.gson.*;
import dev.purpledlc.module.Module;
import dev.purpledlc.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static Path dir() {
        Path p = FabricLoader.getInstance().getConfigDir().resolve("purpledlc");
        try { Files.createDirectories(p); } catch (IOException ignored) {}
        return p;
    }

    private static String clean(String name) { return name.replaceAll("[^a-zA-Z0-9_\\-]", "_"); }

    public static void save(String name) throws IOException {
        JsonObject root = new JsonObject();
        for (Module m : ModuleManager.MODULES) {
            JsonObject o = new JsonObject();
            o.addProperty("enabled", m.isEnabled());
            o.addProperty("key", m.key);
            root.add(m.name, o);
        }
        Files.writeString(dir().resolve(clean(name) + ".json"), GSON.toJson(root));
    }

    public static boolean load(String name) throws IOException {
        Path f = dir().resolve(clean(name) + ".json");
        if (!Files.exists(f)) return false;
        JsonObject root = JsonParser.parseString(Files.readString(f)).getAsJsonObject();
        for (Module m : ModuleManager.MODULES) {
            if (!root.has(m.name)) continue;
            JsonObject o = root.getAsJsonObject(m.name);
            if (o.has("key")) m.key = o.get("key").getAsInt();
            if (o.has("enabled")) m.setEnabled(o.get("enabled").getAsBoolean());
        }
        return true;
    }

    public static boolean delete(String name) throws IOException {
        return Files.deleteIfExists(dir().resolve(clean(name) + ".json"));
    }

    public static List<String> list() {
        List<String> out = new ArrayList<>();
        try (Stream<Path> s = Files.list(dir())) {
            s.map(p -> p.getFileName().toString()).filter(n -> n.endsWith(".json"))
             .forEach(n -> out.add(n.substring(0, n.length() - 5)));
        } catch (IOException ignored) {}
        return out;
    }
}
