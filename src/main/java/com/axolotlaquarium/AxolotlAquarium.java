
package com.axolotlaquarium;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AxolotlAquarium implements ModInitializer {

    public static final String MOD_ID = "axolotl_aquarium";

    public static final Logger LOGGER =
        LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerItems();

        LOGGER.info("Axolotl Aquarium has started!");
    }
}
@Override
public void onInitialize() {
    ModItems.registerItems();
    ModBlocks.registerBlocks();

    LOGGER.info("Axolotl Aquarium has started!");
}
