package com.backroomsfurniture;

import com.google.gson.Gson;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Mod(BackroomsFurniture.ID)
public class BackroomsFurniture {
    public static final String ID = "backroomsfurniture";

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, ID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ID);

    public static final RegistryObject<EntityType<SeatEntity>> SEAT = ENTITIES.register("seat",
            () -> EntityType.Builder.<SeatEntity>of(SeatEntity::new, MobCategory.MISC)
                    .sized(0.01F, 0.01F).noSave().noSummon().build("seat"));

    public BackroomsFurniture() {
        Content content = load();
        Map<String, RegistryObject<Item>> items = new HashMap<>();

        for (BlockData data : content.blocks) {
            RegistryObject<Block> block = BLOCKS.register(data.id, () -> create(data));
            items.put(data.id, ITEMS.register(data.id, () -> new BlockItem(block.get(), new Item.Properties())));
        }
        for (ArmorData data : content.armor) {
            items.put(data.id, ITEMS.register(data.id, () -> new DecorArmorItem(data)));
        }
        for (int i = 0; i < content.tabs.size(); i++) {
            List<String> ids = content.tabs.get(i);
            String title = "itemGroup." + ID + "." + i;
            TABS.register("tab_" + i, () -> CreativeModeTab.builder()
                    .title(Component.translatable(title))
                    .icon(() -> new ItemStack(items.get(ids.get(0)).get()))
                    .displayItems((params, output) -> ids.forEach(id -> output.accept(items.get(id).get())))
                    .build());
        }

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ENTITIES.register(bus);
        TABS.register(bus);
    }

    private static Block create(BlockData d) {
        BlockBehaviour.Properties p = BlockBehaviour.Properties.of()
                .strength(d.hard, d.resist)
                .friction(d.friction)
                .lightLevel(state -> d.light)
                .sound(sound(d.sound));
        if (!d.full && !"slab".equals(d.type)) p.noOcclusion();
        if (d.box == null) p.noCollission();
        return switch (d.type) {
            case "slab" -> new DecorSlabBlock(p, d);
            case "wall" -> new DecorWallBlock(p, d);
            case "pillar" -> new RotatedPillarBlock(p);
            case "glazed" -> new GlazedTerracottaBlock(p);
            case "glass_block" -> new GlassBlock(p.isViewBlocking((s, l, pos) -> false).isSuffocating((s, l, pos) -> false));
            case "trapdoor" -> new TrapDoorBlock(p, BlockSetType.ACACIA);
            case "trapdoor_dark" -> new TrapDoorBlock(p, BlockSetType.DARK_OAK);
            case "web" -> new WebBlock(p.noCollission());
            case "ladder" -> new LadderBlock(p) { };
            case "vine" -> new VineBlock(p.noCollission());
            case "hanging_vine" -> new HangingVineBlock(p.noCollission());
            case "facing" -> new FacingDecorBlock(p, d);
            default -> new DecorBlock(p, d);
        };
    }

    private static SoundType sound(String name) {
        return switch (name) {
            case "stone" -> SoundType.STONE;
            case "metal" -> SoundType.METAL;
            case "glass" -> SoundType.GLASS;
            case "wool" -> SoundType.WOOL;
            case "web" -> SoundType.WOOL;
            case "ladder" -> SoundType.LADDER;
            case "vine" -> SoundType.VINE;
            case "froglight" -> SoundType.FROGLIGHT;
            default -> SoundType.WOOD;
        };
    }

    private static Content load() {
        String path = "/data/" + ID + "/registry.json";
        try (InputStream in = BackroomsFurniture.class.getResourceAsStream(path);
             Reader reader = new InputStreamReader(Objects.requireNonNull(in, path), StandardCharsets.UTF_8)) {
            return new Gson().fromJson(reader, Content.class);
        } catch (Exception e) {
            throw new IllegalStateException("Could not read " + path, e);
        }
    }

    public static class Content {
        List<BlockData> blocks;
        List<ArmorData> armor;
        List<List<String>> tabs;
    }
}
