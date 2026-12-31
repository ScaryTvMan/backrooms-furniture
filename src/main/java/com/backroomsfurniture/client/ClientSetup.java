package com.backroomsfurniture.client;

import com.backroomsfurniture.BackroomsFurniture;
import com.backroomsfurniture.DecorArmorItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = BackroomsFurniture.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(BackroomsFurniture.SEAT.get(), NoopRenderer::new);
    }

    @SubscribeEvent
    public static void armorModels(RegisterClientExtensionsEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof DecorArmorItem armor) {
                event.registerItem(new ArmorExtensions(armor), item);
            }
        }
    }

    private static final class ArmorExtensions implements IClientItemExtensions {
        private final DecorArmorItem item;
        private HumanoidModel<LivingEntity> model;

        private ArmorExtensions(DecorArmorItem item) {
            this.item = item;
        }

        @Override
        @SuppressWarnings("unchecked")
        public Model getGenericArmorModel(LivingEntity wearer, ItemStack stack, EquipmentSlot slot,
                                          HumanoidModel<?> original) {
            if (model == null) model = ArmorModels.create(item.data);
            ((HumanoidModel<LivingEntity>) original).copyPropertiesTo(model);
            return model;
        }
    }
}
