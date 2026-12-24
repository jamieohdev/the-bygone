package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonArray;
import net.minecraft.data.PackOutput;

public class ModParticleProvider extends ModDataProvider {
    public ModParticleProvider(PackOutput output) {
        super(output, PackOutput.Target.RESOURCE_PACK, "Particles");
    }

    @Override
    protected void generate() {
        this.particle("algae_bloom", "bygone:algae_bloom", 3);
        this.particle("amber_dust", "bygone:amber_dust", 1);
        this.particle("ancient_leaves", "bygone:ancient_leaves", 12);
        this.particle("arcane_symbol", "bygone:arcane_symbol", 1);
        this.particle("blemish_bubble", "bygone:blemish_bubble", 1);
        this.particle("blemish_spore", "minecraft:generic_0", 1);
        this.particle("rafflesia_spores", "bygone:drip_fall", 1);
        this.particle("sable_leaves", "bygone:sable_leaves", 12);
        this.particle("sablossom", "bygone:sablossom", 1);
        this.particle("shelf", "bygone:shelf", 7);
        this.particle("upside_down_rain", "minecraft:splash", 4);
        this.particle("worm", "bygone:worm", 8);
    }

    private void particle(String name, String texture, int frames) {
        JsonArray textures = new JsonArray();
        for (int frame = 0; frame < frames; frame++) textures.add(frames == 1 ? texture : texture + "_" + frame);
        this.save("particles/" + name, object("textures", textures));
    }
}
