package com.example.lamps;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class LampsMod implements ModInitializer {
    public static final String MOD_ID = "lampsmod";

    public static final Block CEILING_LAMP = new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.GOLD)
            .strength(0.3f)
            .luminance(state -> 15)
            .sounds(Blocks.GLASS.getSoundGroup()));

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, new Identifier(MOD_ID, "ceiling_lamp"), CEILING_LAMP);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "ceiling_lamp"),
                new BlockItem(CEILING_LAMP, new Item.Settings()));
    }
}
