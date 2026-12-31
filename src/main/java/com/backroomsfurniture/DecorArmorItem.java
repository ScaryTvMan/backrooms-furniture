package com.backroomsfurniture;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Map;

/** Wearable costume pieces. Their 3D models are attached in ClientSetup. */
public class DecorArmorItem extends ArmorItem {
    public final ArmorData data;

    public DecorArmorItem(ArmorData data, Holder<ArmorMaterial> material) {
        super(material, type(data), new Item.Properties().durability(data.durability));
        this.data = data;
    }

    private static ArmorItem.Type type(ArmorData data) {
        return "helmet".equals(data.slot) ? ArmorItem.Type.HELMET : ArmorItem.Type.CHESTPLATE;
    }

    static ArmorMaterial material(ArmorData data) {
        return new ArmorMaterial(Map.of(type(data), data.defense), 10, SoundEvents.ARMOR_EQUIP_LEATHER,
                () -> Ingredient.of(Items.EMERALD),
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(BackroomsFurniture.ID, data.id))),
                0, 0);
    }

    @Override
    public ResourceLocation getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot,
                                            ArmorMaterial.Layer layer, boolean innerModel) {
        return ResourceLocation.fromNamespaceAndPath(BackroomsFurniture.ID, "textures/models/armor/" + data.id + ".png");
    }
}
