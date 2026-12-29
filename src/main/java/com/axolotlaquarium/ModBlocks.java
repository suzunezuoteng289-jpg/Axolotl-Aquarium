
package com.axolotlaquarium;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;

public class ModBlocks {

    public static final Block AQUAMARINE_ORE =
        register("aquamarine_ore");

    public static final Block CORAL_ORE =
        register("coral_ore");

    public static final Block PRISM_ORE =
        register("prism_ore");

    public static final Block ABYSS_ORE =
        register("abyss_ore");

    private static Block register(String name) {
        Block block = new Block(
            FabricBlockSettings.copyOf(Blocks.IRON_ORE)
        );

        Registry.register(
            Registries.BLOCK,
            new Identifier(AxolotlAquarium.MOD_ID, name),
            block
        );

        Registry.register(
            Registries.ITEM,
            new Identifier(AxolotlAquarium.MOD_ID, name),
            new BlockItem(block, new Item.Settings())
        );

        return block;
    }

    public static void registerBlocks() {
        AxolotlAquarium.LOGGER.info(
            "Registering Axolotl Aquarium blocks!"
        );
    }
}
