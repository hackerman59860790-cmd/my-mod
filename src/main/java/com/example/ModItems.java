package com.example;

import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ModItems {
    public static Item RUBY;
    public static Item RUBY_SWORD;
    public static Item RUBY_PICKAXE;
    public static Item RUBY_AXE;
    public static Item RUBY_SHOVEL;
    public static Item RUBY_HOE;

    public static Item RUBY_HELMET;
    public static Item RUBY_CHESTPLATE;
    public static Item RUBY_LEGGINGS;
    public static Item RUBY_BOOTS;

    public static void register() {
    RUBY = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby"),
        new Item(new Item.Settings().group(ItemGroup.MATERIALS)));

    RUBY_SWORD = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_sword"),
        new SwordItem(ModMaterials.RUBY_TOOL_MATERIAL, 3, -2.4F, new Item.Settings().group(ItemGroup.COMBAT)));

    RUBY_PICKAXE = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_pickaxe"),
        new PickaxeItem(ModMaterials.RUBY_TOOL_MATERIAL, 1, -2.8F, new Item.Settings().group(ItemGroup.TOOLS)));

    RUBY_AXE = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_axe"),
        new AxeItem(ModMaterials.RUBY_TOOL_MATERIAL, 6.0F, -3.0F, new Item.Settings().group(ItemGroup.TOOLS)));

    RUBY_SHOVEL = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_shovel"),
        new ShovelItem(ModMaterials.RUBY_TOOL_MATERIAL, 1.5F, -3.0F, new Item.Settings().group(ItemGroup.TOOLS)));

    RUBY_HOE = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_hoe"),
        new HoeItem(ModMaterials.RUBY_TOOL_MATERIAL, -1, 0.0F, new Item.Settings().group(ItemGroup.TOOLS)));

    RUBY_HELMET = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_helmet"),
        new ArmorItem(ModMaterials.RUBY_ARMOR_MATERIAL, EquipmentSlot.HEAD, new Item.Settings().group(ItemGroup.COMBAT)));

    RUBY_CHESTPLATE = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_chestplate"),
        new ArmorItem(ModMaterials.RUBY_ARMOR_MATERIAL, EquipmentSlot.CHEST, new Item.Settings().group(ItemGroup.COMBAT)));

    RUBY_LEGGINGS = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_leggings"),
        new ArmorItem(ModMaterials.RUBY_ARMOR_MATERIAL, EquipmentSlot.LEGS, new Item.Settings().group(ItemGroup.COMBAT)));

    RUBY_BOOTS = Registry.register(Registries.ITEM, new Identifier(MoreOres.MOD_ID, "ruby_boots"),
        new ArmorItem(ModMaterials.RUBY_ARMOR_MATERIAL, EquipmentSlot.FEET, new Item.Settings().group(ItemGroup.COMBAT)));
    }
}
