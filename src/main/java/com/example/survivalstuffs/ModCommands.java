package com.example.survivalstuffs;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("survivalstuffs").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal(
                        "Survival Stuffs 1.0.0 - performance + vanilla visual pack."), false);
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(Commands.literal("perf").executes(context -> {
                context.getSource().sendSuccess(
                        () -> PerfMetrics.line(context.getSource().getServer()), false);
                return Command.SINGLE_SUCCESS;
            }));
        });
    }
}
