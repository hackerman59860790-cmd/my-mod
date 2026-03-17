package com.example;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {
    public static Block RUBY_ORE;

    public static void register() {
        // 1. Fixed ExperienceDroppingBlock: It requires a UniformIntProvider for experience, not raw ints.
        // 2. Fixed duplicate imports and missing closing brace.
        RUBY_ORE = Registry.register(Registries.BLOCK, new Identifier("moreores", "ruby_ore"),
                new ExperienceDroppingBlock(AbstractBlock.Settings.copy(Blocks.IRON_ORE), 
                UniformIntProvider.create(3, 7)));

        Registry.register(Registries.ITEM, new Identifier("moreores", "ruby_ore"),
               new BlockItem(RUBY_ORE, new Item.Settings()));
    } // Added missing closing brace
}
