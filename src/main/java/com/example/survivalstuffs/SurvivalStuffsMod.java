package com.example.survivalstuffs;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Survival Stuffs - performance-focused companion mod for the Survival Stuffs modpack.
 * <p>
 * Ships a built-in vanilla-enhancing resource pack and a lightweight performance HUD.
 */
public final class SurvivalStuffsMod implements ModInitializer {
    public static final String MOD_ID = "survivalstuffs";
    public static final String MOD_NAME = "Survival Stuffs";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModPacks.init();
        ModCommands.init();
        ModTuneCommand.init();
        ModEvents.init();

        LOGGER.info("[{}] initialized: visual pack enabled = {}", MOD_NAME, ModPacks.isEnabled());
    }
}
