package com.juniperdev.bygone.core.registry;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.common.block.entity.*;
import com.kekecreations.jinxedlib.core.util.JinxedRegistryHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

public class BGBlockEntities {
    //public static Supplier<BlockEntityType<BygonePortalBlockEntity>> BYGONE_PORTAL;
    public static Supplier<BlockEntityType<PrimordialVentEntity>> PRIMORDIAL_VENT;

    public static Supplier<BlockEntityType<SprinklerEntity>> SPRINKLER;

    public static Supplier<BlockEntityType<PrimordialUrchinEntity>> PRIMORDIAL_URCHIN;


    public static Supplier<BlockEntityType<BlemishCatalystBlockEntity>> BLEMISH_CATALYST;
    public static Supplier<BlockEntityType<AmphoraBlockEntity>> AMPHORA;

    public static Supplier<BlockEntityType<DoguEntity>> DOGU;

    public static Supplier<BlockEntityType<MegalithTotemEntity>> MEGALITH_TOTEM;
    public static Supplier<BlockEntityType<LithineLampBlockEntity>> LITHINE_LAMP;

    public static Supplier<BlockEntityType<GumboPotBlockEntity>> GUMBO_POT;
    public static Supplier<BlockEntityType<SeaglassBlockEntity>> SEAGLASS;

    public static <T extends BlockEntity> Supplier<BlockEntityType<T>> register(String name, Supplier<BlockEntityType<T>> type) {
        return JinxedRegistryHelper.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Bygone.MOD_ID, name, type);
    }

    public static void init() {
        BLEMISH_CATALYST = register("blemish_catalyst", () ->
                BlockEntityType.Builder.of(BlemishCatalystBlockEntity::new, BGBlocks.BLEMISH_CATALYST.get())
                        .build(null));
        SPRINKLER = register("ancient_sprinkler", () ->
                BlockEntityType.Builder.of(SprinklerEntity::new, BGBlocks.ANCIENT_SPRINKLER.get())
                        .build(null));
        PRIMORDIAL_VENT = register("primordial_vent", () ->
                BlockEntityType.Builder.of(PrimordialVentEntity::new, BGBlocks.PRIMORDIAL_VENT.get())
                        .build(null));
        PRIMORDIAL_URCHIN = register("primordial_urchin", () ->
                BlockEntityType.Builder.of(PrimordialUrchinEntity::new, BGBlocks.PRIMORDIAL_URCHIN.get())
                        .build(null));

        AMPHORA = register("amphora", () ->
                BlockEntityType.Builder.of(AmphoraBlockEntity::new,
                                BGBlocks.AMPHORA.get(), BGBlocks.BLACK_AMPHORA.get(), BGBlocks.BLUE_AMPHORA.get(),
                                BGBlocks.BROWN_AMPHORA.get(), BGBlocks.CYAN_AMPHORA.get(), BGBlocks.GILDED_AMPHORA.get(),
                                BGBlocks.GRAY_AMPHORA.get(), BGBlocks.GREEN_AMPHORA.get(), BGBlocks.LIGHT_BLUE_AMPHORA.get(),
                                BGBlocks.LIGHT_GRAY_AMPHORA.get(), BGBlocks.LIME_AMPHORA.get(), BGBlocks.MAGENTA_AMPHORA.get(),
                                BGBlocks.ORANGE_AMPHORA.get(), BGBlocks.PINK_AMPHORA.get(), BGBlocks.PURPLE_AMPHORA.get(),
                                BGBlocks.RED_AMPHORA.get(), BGBlocks.WHITE_AMPHORA.get(), BGBlocks.YELLOW_AMPHORA.get())
                        .build(null));

       // BYGONE_PORTAL = register(
       //         "bygone_portal", () ->
       //                 BlockEntityType.Builder.of(BygonePortalBlockEntity::new, BGBlocks.BYGONE_PORTAL.get()).build(null));

        MEGALITH_TOTEM = register("megalith_totem", () ->
                BlockEntityType.Builder.of(MegalithTotemEntity::new, BGBlocks.MEGALITH_TOTEM.get()).build(null));

        LITHINE_LAMP = register("lithine_lamp", () ->
            BlockEntityType.Builder.of(LithineLampBlockEntity::new, BGBlocks.LITHINE_LAMP.get()).build(null));

        GUMBO_POT = register("gumbo_pot", () ->
                BlockEntityType.Builder.of(GumboPotBlockEntity::new, BGBlocks.GUMBO_POT.get()).build(null));

        DOGU = register("dogu", () ->
                BlockEntityType.Builder.of(DoguEntity::new,
                                BGBlocks.PAINTED_DOGU.get(),
                                BGBlocks.ANCIENT_DOGU.get(),
                                BGBlocks.SHELLSTONE_DOGU.get())
                        .build(null));

        SEAGLASS = register("seaglass", () ->
                BlockEntityType.Builder.of(SeaglassBlockEntity::new, BGBlocks.SEAGLASS_BLOCK.get())
                        .build(null));
    }
}
