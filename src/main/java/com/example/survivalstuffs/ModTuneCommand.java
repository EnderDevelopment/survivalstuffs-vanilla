package com.example.survivalstuffs;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

/** /survivalstuffs-tune <low|balanced|high> prints performance preset suggestions. */
public final class ModTuneCommand {
    private ModTuneCommand() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            LiteralArgumentBuilder<net.minecraft.commands.CommandSourceStack> root =
                    Commands.literal("survivalstuffs-tune");
            for (TuneProfile.Level level : TuneProfile.Level.values()) {
                root.then(Commands.literal(level.name().toLowerCase()).executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Survival Stuffs preset: " + TuneProfile.describe(level)), false);
                    return Command.SINGLE_SUCCESS;
                }));
            }
            root.executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal(
                        "Usage: /survivalstuffs-tune <low|balanced|high>"), false);
                return Command.SINGLE_SUCCESS;
            });
            dispatcher.register(root);
        });
    }
}
