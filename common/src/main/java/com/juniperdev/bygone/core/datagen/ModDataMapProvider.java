package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonObject;
import com.juniperdev.bygone.Bygone;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

public class ModDataMapProvider extends ModDataProvider {
    public ModDataMapProvider(PackOutput output) {
        super(output, PackOutput.Target.DATA_PACK, "Data maps");
    }

    @Override
    protected void generate() {
        this.itemDataMaps();
        this.strippables();
    }

    private void itemDataMaps() {
        JsonObject compost = new JsonObject();
        addItems(compost, 0.5, "ancient_sapling", "ancient_vines", "orange_fungi_vines", "purple_fungi_vines",
                "pink_fungi_vines");
        addItems(compost, 0.2, "charnia", "montsechia", "lime_sagaria", "pink_sagaria", "purple_sagaria",
                "yellow_sagaria", "under_grass", "creosote_sprouts", "shelf_mold", "shelf_roots", "shelf_fungus",
                "shelf_sprouts");
        addItems(compost, 0.8, "rafflesia");
        addItems(compost, 0.3, "ancient_roots", "ancient_leaves", "alpha_moss_carpet", "alpha_moss_block", "whirliweed");
        addItems(compost, 0.1, "belladonna", "coleus");
        addItems(compost, 0.4, "big_whirliweed", "amaranth_grain");
        this.save("jinxedlib/compostables/villagers_cannot_compost", object("values", compost, "can_villager_compost", false));

        JsonObject neoCompost = dataMap(compost, "chance");
        neoCompost.add("bygone:amaranth_grain", object("chance", 0.3));
        neoCompost.add("bygone:amaranth_seeds", object("chance", 0.1));
        this.save(ResourceLocation.parse("neoforge:data_maps/item/compostables"), object("values", neoCompost));

        JsonObject fuels = new JsonObject();
        addItems(fuels, 300, "ancient_sapling", "under_grass", "ancient_wood", "ancient_log", "ancient_planks",
                "ancient_stairs", "ancient_pressure_plate", "ancient_trapdoor", "ancient_fence_gate", "ancient_fence",
                "sable_wood", "sable_log", "sable_planks", "sable_stairs", "sable_pressure_plate", "sable_trapdoor",
                "sable_fence_gate", "sable_fence");
        addItems(fuels, 50, "charnia", "montsechia", "lime_sagaria", "pink_sagaria", "purple_sagaria", "yellow_sagaria",
                "ancient_roots", "belladonna", "coleus");
        addItems(fuels, 500, "rafflesia");
        addItems(fuels, 30, "alpha_moss_carpet");
        addItems(fuels, 60, "alpha_moss_block");
        addItems(fuels, 150, "ancient_slab", "sable_slab");
        addItems(fuels, 100, "ancient_button", "sable_button");
        addItems(fuels, 200, "ancient_door", "sable_door");
        addItems(fuels, 75, "whirliweed");
        addItems(fuels, 125, "big_whirliweed");
        this.save("jinxedlib/furnace_fuels/fuels", object("values", fuels));

        JsonObject neoFuels = dataMap(fuels, "burn_time");
        neoFuels.add("bygone:sable_sapling", object("burn_time", 300));
        this.save(ResourceLocation.parse("neoforge:data_maps/item/furnace_fuels"), object("values", neoFuels));
    }

    private void strippables() {
        JsonObject values = new JsonObject();
        Bygone.addStrippableBlocks((block, stripped) -> values.add(BuiltInRegistries.BLOCK.getKey(block).toString(),
                object("stripped_block", BuiltInRegistries.BLOCK.getKey(stripped))));
        this.save(ResourceLocation.parse("neoforge:data_maps/block/strippables"), object("values", values));
    }

    private static void addItems(JsonObject values, Number amount, String... items) {
        for (String item : items) values.addProperty(Bygone.id(item).toString(), amount);
    }

    private static JsonObject dataMap(JsonObject values, String key) {
        JsonObject result = new JsonObject();
        values.entrySet().forEach(entry -> result.add(entry.getKey(), object(key, entry.getValue())));
        return result;
    }
}
