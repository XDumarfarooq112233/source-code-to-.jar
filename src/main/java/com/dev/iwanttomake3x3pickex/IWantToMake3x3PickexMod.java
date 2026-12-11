package com.dev.iwanttomake3x3pickex;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IWantToMake3x3PickexMod implements ModInitializer {
    public static final String MOD_ID = "iwanttomake3x3pickex";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final ResourceKey<Item> EXCAVATOR_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "excavator_pickaxe")
    );

    public static final Item EXCAVATOR_PICKAXE = Registry.register(
            BuiltInRegistries.ITEM,
            EXCAVATOR_KEY,
            new ExcavatorPickaxeItem(
                    ToolMaterial.DIAMOND,
                    1.0f,
                    -2.8f,
                    new Item.Properties().setId(EXCAVATOR_KEY).stacksTo(1)
            )
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Excavator Pickaxe Mod");

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {
            content.accept(EXCAVATOR_PICKAXE);
        });
    }
}
