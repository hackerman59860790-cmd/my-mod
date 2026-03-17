package com.example;

import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.item.Items;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

public class ModMaterials {
    // Use existing diamond tool material for ruby tools
    public static final ToolMaterial RUBY_TOOL_MATERIAL = ToolMaterial.DIAMOND;

    // Custom armor material for ruby armor
    public static final ArmorMaterial RUBY_ARMOR_MATERIAL = new ArmorMaterial() {
        private static final int[] BASE_DURABILITY = new int[] {13, 15, 16, 11};
        private static final int[] PROTECTION_VALUES = new int[] {3, 6, 8, 3};

        @Override
        public int getDurability(EquipmentSlot slot) {
            return BASE_DURABILITY[slot.getEntitySlotId()] * 33;
        }

        @Override
        public int getProtectionAmount(EquipmentSlot slot) {
            return PROTECTION_VALUES[slot.getEntitySlotId()];
        }

        @Override
        public int getEnchantability() {
            return 10;
        }

        @Override
        public SoundEvent getEquipSound() {
            return SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.ofItems(Items.DIAMOND);
        }

        @Override
        public String getName() {
            return "ruby";
        }

        @Override
        public float getToughness() {
            return 2.0F;
        }

        @Override
        public float getKnockbackResistance() {
            return 0.0F;
        }
    };
}
