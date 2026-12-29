
package com.axolotlaquarium;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup AQUARIUM_GROUP = Registry.register(
        Registries.ITEM_GROUP,
        new Identifier(AxolotlAquarium.MOD_ID, "main"),
        FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.axolotl_aquarium.main"))
            .icon(() -> new ItemStack(ModItems.CORAL_FRAGMENT))
            .entries((context, entries) -> {
                entries.add(ModItems.CORAL_FRAGMENT);

                entries.add(ModBlocks.AQUAMARINE_ORE);
                entries.add(ModBlocks.CORAL_ORE);
                entries.add(ModBlocks.PRISM_ORE);
                entries.add(ModBlocks.ABYSS_ORE);
            })
            .build()
    );

    public static void registerItemGroups() {
        AxolotlAquarium.LOGGER.info(
            "Registering Axolotl Aquarium item groups!"
        );
    }
}
