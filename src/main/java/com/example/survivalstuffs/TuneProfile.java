package com.example.survivalstuffs;

/**
 * Performance tuning presets exposed through /survivalstuffs-tune.
 * Values are hints only - the pack never edits server.properties.
 */
public final class TuneProfile {
    public enum Level {
        LOW, BALANCED, HIGH
    }

    private TuneProfile() {
    }

    public static int suggestedViewDistance(Level level) {
        return switch (level) {
            case LOW -> 6;
            case BALANCED -> 10;
            case HIGH -> 14;
        };
    }

    public static int suggestedSimulationDistance(Level level) {
        return switch (level) {
            case LOW -> 5;
            case BALANCED -> 8;
            case HIGH -> 12;
        };
    }

    public static String describe(Level level) {
        return level + " - view " + suggestedViewDistance(level)
                + ", sim " + suggestedSimulationDistance(level)
                + " chunks. Set them in server.properties or the video settings screen.";
    }
}
