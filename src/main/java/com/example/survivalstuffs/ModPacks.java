package com.example.survivalstuffs;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Marks the built-in "Vanilla+" resource pack as enabled by default so players
 * get enhanced vanilla visuals on first launch without touching the options screen.
 */
public final class ModPacks {
    private static final String PACK_ID = "file/survivalstuffs-vanilla-plus.zip";
    private static final List<String> DEFAULT_ENABLED = List.of(PACK_ID);

    private ModPacks() {
    }

    public static void init() {
        enableDefaultPack();
    }

    public static boolean isEnabled() {
        Path pack = FabricLoader.getInstance().getGameDir()
                .resolve("resourcepacks").resolve("survivalstuffs-vanilla-plus.zip");
        return Files.exists(pack);
    }

    private static void enableDefaultPack() {
        try {
            Path options = FabricLoader.getInstance().getGameDir().resolve("options.txt");
            if (!Files.exists(options)) {
                return;
            }
            String content = Files.readString(options);
            if (content.contains(PACK_ID)) {
                return;
            }
            String line = findLine(content, "resourcePacks");
            String updated;
            if (line == null) {
                updated = content + "resourcePacks:" + encodeList(DEFAULT_ENABLED) + System.lineSeparator();
            } else {
                updated = content.replace(line, "resourcePacks:" + encodeList(merge(line, PACK_ID)));
            }
            Files.writeString(options, updated);
        } catch (Exception e) {
            SurvivalStuffsMod.LOGGER.warn("[Survival Stuffs] could not enable default pack: {}", e.toString());
        }
    }

    private static String findLine(String content, String key) {
        for (String line : content.split("\n", -1)) {
            if (line.startsWith(key + ":")) {
                return line;
            }
        }
        return null;
    }

    /** Merge pack id into a Java-properties style list without touching other entries. */
    private static List<String> merge(String line, String packId) {
        String value = line.substring(line.indexOf(':') + 1);
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        if (value.startsWith("[") && value.endsWith("]")) {
            for (String entry : value.substring(1, value.length() - 1).split(",")) {
                String trimmed = entry.trim();
                if (!trimmed.isEmpty()) {
                    list.add(trimmed);
                }
            }
        }
        list.add(packId);
        return list;
    }

    /** Encode a list the way Minecraft writes properties values (backslash escapes). */
    private static String encodeList(List<String> values) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(values.get(i).replace("\\", "\\\\").replace(":", "\\:"));
        }
        return sb.append(']').toString();
    }
}
