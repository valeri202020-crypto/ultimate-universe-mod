package com.ultiverse;

import com.ultiverse.command.UniverseCommands;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class UltimateUniverseMod implements ModInitializer {
    public static final String MOD_ID = "ultimate_universe";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        UniverseCommands.register();
        LOGGER.info("The Ultimate Universe has begun expanding.");
    }
}
