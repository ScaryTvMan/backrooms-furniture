package com.backroomsfurniture;

import com.backroomsfurniture.client.ArmorModels;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

/** Wearable costume pieces with their own 3D models. */
public class DecorArmorItem extends ArmorItem {
    private final ArmorData data;

    public DecorArmorItem(ArmorData data) {
        super(new Material(data), "helmet".equals(data.slot) ? Type.HELMET : Type.CHESTPLATE, new Properties());
        this.data = data;
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return BackroomsFurniture.ID + ":textures/models/armor/" + data.id + ".png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private HumanoidModel<LivingEntity> model;

            @Override
            @SuppressWarnings("unchecked")
            public Model getGenericArmorModel(LivingEntity wearer, ItemStack stack, EquipmentSlot slot,
                                              HumanoidModel<?> original) {
                if (model == null) model = ArmorModels.create(data);
                ((HumanoidModel<LivingEntity>) original).copyPropertiesTo(model);
                return model;
            }
        });
    }

    private record Material(ArmorData data) implements ArmorMaterial {
        @Override public int getDurabilityForType(Type type) { return data.durability; }
        @Override public int getDefenseForType(Type type) { return data.defense; }
        @Override public int getEnchantmentValue() { return 10; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_LEATHER; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.EMERALD); }
        @Override public String getName() { return BackroomsFurniture.ID + ":" + data.id; }
        @Override public float getToughness() { return 0; }
        @Override public float getKnockbackResistance() { return 0; }
    }
}
