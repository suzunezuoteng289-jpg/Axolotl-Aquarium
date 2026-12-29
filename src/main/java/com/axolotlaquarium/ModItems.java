
package com.axolotlaquarium;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;

public class ModItems {

    public static final Item CORAL_FRAGMENT = register(
        "coral_fragment",
        new Item(new FabricItemSettings())
    );

    private static Item register(String name, Item item) {
        return Registry.register(
            Registries.ITEM,
            new Identifier(AxolotlAquarium.MOD_ID, name),
            item
        );
    }

    public static void registerItems() {
        AxolotlAquarium.LOGGER.info(
            "Registering Axolotl Aquarium items!"
        );
    }
}
