package com.juniperdev.bygone.core.registry;

import com.juniperdev.bygone.Bygone;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class BGParticleTypes {

    public static final SimpleParticleType ARCANE_SYMBOL = simple();
    public static final SimpleParticleType AMBER_DUST = simple();
    public static final SimpleParticleType RAFFLESIA_SPORES = simple();
    public static final SimpleParticleType ALGAE_BLOOM = simple();

    public static final SimpleParticleType BLEMISH = simple();
    public static final SimpleParticleType SHELF = simple();
    public static final SimpleParticleType ANCIENT_LEAVES = simple();
    public static final SimpleParticleType SABLE_LEAVES = simple();
    public static final SimpleParticleType UPSIDEDOWN = simple();

    public static final SimpleParticleType WORM = simple();

    public static final SimpleParticleType SABLOSSOM = simple();


    public static void init() {
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("rafflesia_spores"), RAFFLESIA_SPORES);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("arcane_symbol"), ARCANE_SYMBOL);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("algae_bloom"), ALGAE_BLOOM);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("blemish_bubble"), BLEMISH);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("amber_dust"), AMBER_DUST);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("shelf"), SHELF);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("ancient_leaves"), ANCIENT_LEAVES);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("sable_leaves"), SABLE_LEAVES);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("upside_down_rain"), UPSIDEDOWN);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("worm"), WORM);

        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Bygone.id("sablossom"), SABLOSSOM);
    }

    public static SimpleParticleType simple() {
        return new SimpleParticleType(false) {
        };
    }

}
