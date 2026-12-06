package com.example.survivalstuffs;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;

/**
 * Lightweight performance metrics (server side, tick + memory).
 */
public final class PerfMetrics {
    private static final long MB = 1024L * 1024L;

    private PerfMetrics() {
    }

    /** One line: TPS, MSPT, chunk view distance, heap use. */
    public static Component line(MinecraftServer server) {
        double mspt = mspt(server);
        double tps = Math.min(20.0, 1000.0 / Math.max(1.0, mspt));
        long usedMb = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / MB;
        long maxMb = Runtime.getRuntime().maxMemory() / MB;
        int view = server != null ? server.getPlayerList().getViewDistance() : -1;

        ChatFormatting tickColor = tps >= 19.0 ? ChatFormatting.GREEN
                : tps >= 15.0 ? ChatFormatting.YELLOW : ChatFormatting.RED;
        ChatFormatting memColor = usedMb < maxMb * 0.75 ? ChatFormatting.GREEN
                : usedMb < maxMb * 0.9 ? ChatFormatting.YELLOW : ChatFormatting.RED;

        return Component.literal("TPS ").withStyle(ChatFormatting.GRAY)
                .append(Component.literal(String.format("%.1f", tps)).withStyle(tickColor))
                .append(Component.literal(" | MSPT ").withStyle(ChatFormatting.GRAY))
                .append(Component.literal(String.format("%.1f", mspt)).withStyle(tickColor))
                .append(Component.literal(" | Heap ").withStyle(ChatFormatting.GRAY))
                .append(Component.literal(usedMb + "/" + maxMb + " MB").withStyle(memColor))
                .append(Component.literal(" | View ").withStyle(ChatFormatting.GRAY))
                .append(Component.literal(view + " chunks").withStyle(ChatFormatting.AQUA));
    }

    private static double mspt(MinecraftServer server) {
        if (server == null) {
            return 0.0;
        }
        long[] times = server.getTickTimesNanos();
        if (times == null || times.length == 0) {
            return 0.0;
        }
        long total = 0;
        for (long t : times) {
            total += t;
        }
        return total / (double) times.length / 1_000_000.0;
    }
}
