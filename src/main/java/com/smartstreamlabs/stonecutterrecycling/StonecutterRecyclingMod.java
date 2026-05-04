package com.smartstreamlabs.stonecutterrecycling;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StonecutterRecyclingMod implements ModInitializer {
    public static final String MOD_ID = "stonecutter_recycling";
    private static final Logger LOGGER = LoggerFactory.getLogger(StonecutterRecyclingMod.class);

    @Override
    public void onInitialize() {
        LOGGER.info("Stonecutter Recycling loaded");
    }
}
