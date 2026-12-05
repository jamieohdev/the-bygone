package com.juniperdev.bygone.core.registry;

import com.google.common.base.Suppliers;
import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.common.effect.*;
import com.kekecreations.jinxedlib.core.util.JinxedRegistryHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.function.Supplier;

public class BGMobEffects {

    public static Supplier<Holder<MobEffect>> HAUNTED = register("haunted", HauntedEffect::new);
    public static Supplier<Holder<MobEffect>> UPDRAFT = register("updraft", UpdraftEffect::new);
    public static Supplier<Holder<MobEffect>> SATIETY = register("satiety", () -> new SatietyEffect(0x9a5500));
    public static Supplier<Holder<MobEffect>> ASPHYXIATING = register(
            "asphyxiating",
            () -> new AsphyxiatingEffect(MobEffectCategory.HARMFUL, 0x5aafcf)
    );
	public static Supplier<Holder<MobEffect>> PLASMILK = register(
			"plasmilk",
			() -> new PlasmilkEffect(MobEffectCategory.NEUTRAL, 0x83ffe0)
	);
    public static Supplier<Holder<MobEffect>> SIPHONING = register(
            "siphoning",
            () -> new SiphoningEffect(MobEffectCategory.HARMFUL, 0x68b6d3)
    );

    public static Supplier<Holder<MobEffect>> PARALYZED = register("paralyzed", ParalyzedEffect::new);

    public static Supplier<Holder<MobEffect>> CARAPACE = register(
            "carapace", () -> new PublicMobEffect(MobEffectCategory.BENEFICIAL, 0x67CEEB).addAttributeModifier(
                    Attributes.WATER_MOVEMENT_EFFICIENCY,
                    Bygone.id("effect.carapace"),
                    1,
                    AttributeModifier.Operation.ADD_VALUE
            )
    );

    private static <T extends MobEffect> Supplier<Holder<MobEffect>> register(String name, Supplier<T> supplier) {
        JinxedRegistryHelper.register(BuiltInRegistries.MOB_EFFECT, Bygone.MOD_ID, name, supplier);
        return Suppliers.memoize(() -> BuiltInRegistries.MOB_EFFECT.getHolder(ResourceLocation.fromNamespaceAndPath(
                Bygone.MOD_ID,
                name
        )).orElseThrow());
    }



    public static void init() {
    }
}