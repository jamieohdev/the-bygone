package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.core.init.JamiesModTag;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;

import java.util.List;

public class ModTagProvider extends ModDataProvider {
    private static final List<String> SPECTRAL_SPAWNS = List.of("megalith_lantern", "byslate", "sable_moss_block",
        "sable_moss_carpet", "umbral_soil", "byslate_coal_ore", "byslate_copper_ore", "byslate_iron_ore",
        "alpha_moss_block");
    private static final List<String> COPPER_BLOCKS = List.of("minecraft:oxidized_copper", "minecraft:weathered_copper",
        "minecraft:exposed_copper", "minecraft:copper_block", "minecraft:copper_ore", "minecraft:deepslate_copper_ore",
        "minecraft:oxidized_cut_copper", "minecraft:weathered_cut_copper", "minecraft:exposed_cut_copper",
        "minecraft:cut_copper", "minecraft:oxidized_cut_copper_stairs", "minecraft:weathered_cut_copper_stairs",
        "minecraft:exposed_cut_copper_stairs", "minecraft:cut_copper_stairs", "minecraft:oxidized_cut_copper_slab",
        "minecraft:weathered_cut_copper_slab", "minecraft:exposed_cut_copper_slab", "minecraft:cut_copper_slab",
        "minecraft:waxed_copper_block", "minecraft:waxed_weathered_copper", "minecraft:waxed_exposed_copper",
        "minecraft:waxed_oxidized_copper", "minecraft:waxed_oxidized_cut_copper", "minecraft:waxed_weathered_cut_copper",
        "minecraft:waxed_exposed_cut_copper", "minecraft:waxed_cut_copper", "minecraft:waxed_oxidized_cut_copper_stairs",
        "minecraft:waxed_weathered_cut_copper_stairs", "minecraft:waxed_exposed_cut_copper_stairs",
        "minecraft:waxed_cut_copper_stairs", "minecraft:waxed_oxidized_cut_copper_slab",
        "minecraft:waxed_weathered_cut_copper_slab", "minecraft:waxed_exposed_cut_copper_slab",
        "minecraft:waxed_cut_copper_slab", "minecraft:lightning_rod", "minecraft:oxidized_chiseled_copper",
        "minecraft:weathered_chiseled_copper", "minecraft:exposed_chiseled_copper", "minecraft:chiseled_copper",
        "minecraft:waxed_oxidized_chiseled_copper", "minecraft:waxed_weathered_chiseled_copper",
        "minecraft:waxed_exposed_chiseled_copper", "minecraft:waxed_chiseled_copper", "minecraft:oxidized_copper_grate",
        "minecraft:weathered_copper_grate", "minecraft:exposed_copper_grate", "minecraft:copper_grate",
        "minecraft:waxed_oxidized_copper_grate", "minecraft:waxed_weathered_copper_grate",
        "minecraft:waxed_exposed_copper_grate", "minecraft:waxed_copper_grate", "minecraft:oxidized_copper_bulb",
        "minecraft:weathered_copper_bulb", "minecraft:exposed_copper_bulb", "minecraft:copper_bulb",
        "minecraft:waxed_oxidized_copper_bulb", "minecraft:waxed_weathered_copper_bulb",
        "minecraft:waxed_exposed_copper_bulb", "minecraft:waxed_copper_bulb", "minecraft:oxidized_copper_door",
        "minecraft:weathered_copper_door", "minecraft:exposed_copper_door", "minecraft:copper_door",
        "minecraft:waxed_oxidized_copper_door", "minecraft:waxed_weathered_copper_door",
        "minecraft:waxed_exposed_copper_door", "minecraft:waxed_copper_door", "minecraft:oxidized_copper_trapdoor",
        "minecraft:weathered_copper_trapdoor", "minecraft:exposed_copper_trapdoor", "minecraft:copper_trapdoor",
        "minecraft:waxed_oxidized_copper_trapdoor", "minecraft:waxed_weathered_copper_trapdoor",
        "minecraft:waxed_exposed_copper_trapdoor", "minecraft:waxed_copper_trapdoor", "minecraft:raw_copper_block",
        "bystone_copper_ore", "byslate_copper_ore");
    private static final List<String> FOREST_SPAWNS = List.of("ancient_leaves", "minecraft:moss_block", "mossy_claystone");
    private static final List<String> ANCIENT_LOGS = List.of("ancient_log", "ancient_wood", "stripped_ancient_log",
        "stripped_ancient_wood");
    private static final List<String> SABLE_LOGS = List.of("sable_log", "sable_wood", "stripped_sable_log",
        "stripped_sable_wood");
    private static final List<String> WHISKBILL_FOOD = List.of("glow_gourd_beige_slice", "glow_gourd_mauve_slice",
        "glow_gourd_verdant_slice", "glow_gourd_dango");
    private static final List<String> STONE_MATERIALS = List.of("cobbled_bystone", "cobbled_byslate", "shellstone");

    public ModTagProvider(PackOutput output) {
        super(output, PackOutput.Target.DATA_PACK, "Tags");
    }

    @Override
    protected void generate() {
        this.commonTags();
        this.bygoneBlocks();
        this.other();
        this.bygoneItems();
        this.worldgen();
        this.minecraftBlocks();
        this.minecraftItems();
    }

    private void commonTags() {
        this.blockAndItem("ore_bearing_ground/byslate", "byslate");
        this.blockAndItem("ore_bearing_ground/bystone", "bystone");
        this.blockAndItem("ore_bearing_ground/plasmic_byslate", "plasmic_byslate");
        this.blockAndItem("ores_in_ground/byslate", "byslate_coal_ore", "byslate_copper_ore", "byslate_iron_ore",
                "byslate_gold_ore", "lithine_ore");
        this.blockAndItem("ores_in_ground/bystone", "bystone_coal_ore", "bystone_copper_ore", "bystone_iron_ore",
                "bystone_gold_ore");
        this.blockAndItem("ores_in_ground/plasmic_byslate", "plasmic_lithine_ore");
        this.blockAndItem("c:cobblestones", "#c:cobblestones/amber");
        this.blockAndItem("c:cobblestones/amber", "cobbled_amberstone");
        this.blockAndItem("c:cobblestones/deepslate", "cobbled_byslate");
        this.blockAndItem("c:cobblestones/normal", "cobbled_bystone");
        this.blockAndItem("c:fence_gates/wooden", "ancient_fence_gate", "sable_fence_gate");
        this.blockAndItem("c:fences/wooden", "ancient_fence", "sable_fence");
        this.blockAndItem("c:glass_blocks/colorless", "seaglass_block", "smooth_seaglass");
        this.blockAndItem("c:glass_panes/colorless", "seaglass_pane");
        this.blockAndItem("c:gravels", "glow_gravel");
        this.blockAndItem("c:ores", "lithine_ore", "plasmic_lithine_ore");
        this.blockAndItem("c:ores/coal", "bystone_coal_ore", "byslate_coal_ore");
        this.blockAndItem("c:ores/copper", "bystone_copper_ore", "byslate_copper_ore");
        this.blockAndItem("c:ores/gold", "bystone_gold_ore", "byslate_gold_ore");
        this.blockAndItem("c:ores/iron", "bystone_iron_ore", "byslate_iron_ore");
        this.blockAndItem("c:sands", "#c:sands/amber");
        this.blockAndItem("c:sands/amber", "amber_sand");
        this.blockAndItem("c:sandstone/amber_blocks", "amber_sandstone", "cut_amber_sandstone",
                "chiseled_amber_sandstone", "smooth_amber_sandstone");
        this.blockAndItem("c:sandstone/amber_slabs", "amber_sandstone_slab", "cut_amber_sandstone_slab",
                "smooth_amber_sandstone_slab");
        this.blockAndItem("c:sandstone/amber_stairs", "amber_sandstone_stairs", "smooth_amber_sandstone_stairs");
        this.blockAndItem("c:sandstone/blocks", "#c:sandstone/amber_blocks");
        this.blockAndItem("c:sandstone/slabs", "#c:sandstone/amber_slabs");
        this.blockAndItem("c:sandstone/stairs", "#c:sandstone/amber_stairs");
        this.blockAndItem("c:stones", "bystone", "byslate", "plasmic_byslate", "amberstone", "shellstone");
        this.blockAndItem("c:storage_blocks", "lithoplasmic_powder_block", "verdigris_block");
        this.blockAndItem("c:stripped_logs", "stripped_ancient_log", "stripped_sable_log");
        this.blockAndItem("c:stripped_woods", "stripped_ancient_wood", "stripped_sable_wood");

        List<String> colors = List.of("white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow",
                "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink");
        for (String color : colors) {
            this.blockAndItem("c:dyed/" + color, color + "_amphora", color + "_glow_concrete",
                    color + "_glow_concrete_powder");
        }
        this.blockAndItem("c:concretes", colors.stream().map(color -> color + "_glow_concrete").toList());
        this.tag(TagKey.create(Registries.ITEM, id("c:concrete_powders")),
                colors.stream().map(color -> color + "_glow_concrete_powder").toList());
        this.tag(TagKey.create(Registries.BLOCK, id("c:ores/lithine")), "lithine_ore", "plasmic_lithine_ore");
        this.tag(TagKey.create(Registries.ITEM, id("c:animal_foods")), "#bigbeak_breeding_food");
        this.tag(TagKey.create(Registries.ITEM, id("c:buckets")), "bucket_o_baitworms", "litho_bucket",
                "plasmilk_bucket");
        this.tag(TagKey.create(Registries.ITEM, id("c:buckets/entity_water")), "coelacanth_bucket", "bucket_o_amoeba",
                "primordial_fish_bucket");
        this.tag(TagKey.create(Registries.ITEM, id("c:crops")), "amaranth_grain");
        this.tag(TagKey.create(Registries.ITEM, id("c:dusts")), "lithoplasmic_powder");
        this.tag(TagKey.create(Registries.ITEM, id("c:feathers")), "exotic_plumage");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/bread")), "amaranth_loaf");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/candy")), "glow_gourd_dango");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/cooked_fish")), "cooked_coelacanth",
                "cooked_primordial_fish");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/food_poisoning")), "coelacanth", "cooked_coelacanth");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/fruit")), "roasted_sable_nut");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/raw_fish")), "coelacanth", "primordial_fish");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/soup")), "glow_gourd_soup");
        this.tag(TagKey.create(Registries.ITEM, id("c:foods/vegetable")), "glow_gourd_beige_slice",
                "glow_gourd_mauve_slice", "glow_gourd_verdant_slice");
        this.tag(TagKey.create(Registries.ITEM, id("c:gems")), "lithoplasm");
        this.tag(TagKey.create(Registries.ITEM, id("c:mushrooms")), "chantrelle");
        this.tag(TagKey.create(Registries.ITEM, id("c:music_discs")), "music_disc_shuffle", "music_disc_under");
        this.tag(TagKey.create(Registries.ITEM, id("c:nuggets")), "#c:nuggets/copper");
        this.tag(TagKey.create(Registries.ITEM, id("c:nuggets/copper")), "copper_nugget");
        this.tag(TagKey.create(Registries.ITEM, id("c:seeds")), "amaranth_seeds", "glow_gourd_beige_seeds",
                "glow_gourd_mauve_seeds", "glow_gourd_verdant_seeds", "plaga_seeds");
        this.tag(TagKey.create(Registries.ITEM, id("c:tools")), "ancient_hook");
        this.tag(TagKey.create(Registries.ITEM, id("c:tools/bow")), "verdigris_bow");
    }

    private void blockAndItem(String name, Object... entries) {
        ResourceLocation location = id(name);
        this.tag(TagKey.create(Registries.BLOCK, location), entries);
        this.tag(TagKey.create(Registries.ITEM, location), entries);
    }

    private void bygoneBlocks() {
        this.tag(JamiesModTag.AMOEBA_REPELLENTS, "minecraft:torch", "minecraft:soul_torch", "minecraft:lantern",
                "minecraft:soul_lantern", "minecraft:sea_lantern", "minecraft:shroomlight", "minecraft:verdant_froglight",
                "minecraft:ochre_froglight", "minecraft:pearlescent_froglight", "minecraft:glowstone",
                "minecraft:copper_bulb", "minecraft:exposed_copper_bulb", "minecraft:weathered_copper_bulb",
                "minecraft:oxidized_copper_bulb", "minecraft:waxed_copper_bulb", "minecraft:waxed_exposed_copper_bulb",
                "minecraft:waxed_weathered_copper_bulb", "minecraft:waxed_oxidized_copper_bulb",
                "minecraft:redstone_lamp", "minecraft:respawn_anchor", "minecraft:furnace", "minecraft:blast_furnace",
                "minecraft:smoker", "minecraft:sea_pickle");
        this.tag(TagKey.create(Registries.BLOCK, Bygone.id("ancient_logs")), ANCIENT_LOGS);
        this.tag(JamiesModTag.BIG_BEAK_SPAWNABLE_ON, FOREST_SPAWNS);
        this.tag(JamiesModTag.BLEMISH_REPLACEABLE, "#minecraft:base_stone_overworld", "#minecraft:dirt",
                "#minecraft:terracotta", "#minecraft:nylium", "#minecraft:base_stone_nether", "minecraft:sand",
                "minecraft:red_sand", "minecraft:gravel", "minecraft:soul_sand", "minecraft:soul_soil",
                "minecraft:calcite", "minecraft:smooth_basalt", "minecraft:clay", "minecraft:dripstone_block",
                "minecraft:end_stone", "minecraft:red_sandstone", "minecraft:sandstone", "bystone", "byslate",
                "minecraft:moss_block", "glow_gravel");
        this.tag(JamiesModTag.BLEMISH_REPLACEABLE_WORLD_GEN, "#minecraft:base_stone_overworld", "#minecraft:dirt",
                "#minecraft:terracotta", "#minecraft:nylium", "#minecraft:base_stone_nether", "minecraft:sand",
                "minecraft:red_sand", "minecraft:gravel", "minecraft:soul_sand", "minecraft:soul_soil",
                "minecraft:calcite", "minecraft:smooth_basalt", "minecraft:clay", "minecraft:dripstone_block",
                "minecraft:end_stone", "minecraft:red_sandstone", "minecraft:sandstone", "bystone", "byslate",
                "minecraft:moss_block", "minecraft:deepslate_bricks", "minecraft:deepslate_tiles",
                "minecraft:cobbled_deepslate", "minecraft:cracked_deepslate_bricks", "minecraft:cracked_deepslate_tiles",
                "minecraft:polished_deepslate", "glow_gravel");
        this.tag(TagKey.create(Registries.BLOCK, Bygone.id("bygone_carver_replaceables")), "alpha_moss_block",
                "alpha_mossy_claystone", "amber_sand", "amber_sandstone", "amberstone", "byslate", "bystone", "claystone",
                "coarse_claystone", "malachite", "mossy_claystone", "shelf_mycelium", "shellsand", "shellstone",
                "sable_moss_block", "umbral_soil", "minecraft:moss_block");
        this.tag(JamiesModTag.COPPER_BLOCKS_1, COPPER_BLOCKS);
        this.tag(JamiesModTag.CORAL_BLOCK_REPLACEABLE, "#corals", "#wall_corals", "#coral_plants", "charnia", "crinoid",
                "eelgrass", "eelgrass_plant", "breath_pod_plant", "primordial_urchin", "#minecraft:replaceable_by_trees",
                "minecraft:kelp", "minecraft:kelp_plant");
        this.tag(JamiesModTag.CORAL_BLOCKS, "rugosa_coral_block", "tabulata_coral_block", "pillar_coral_block",
                "thamnopora_coral_block");
        this.tag(JamiesModTag.CORAL_PLANTS, "rugosa_coral", "tabulata_coral", "pillar_coral", "thamnopora_coral");
        this.tag(JamiesModTag.CORALS, "rugosa_coral_fan", "tabulata_coral_fan", "pillar_coral_fan",
                "thamnopora_coral_fan");
        this.tag(JamiesModTag.CREOSOTE_MAY_PLACE_ON, "shellsand");
        this.tag(JamiesModTag.GLARE_SPAWNABLE_ON, FOREST_SPAWNS);
        this.tag(JamiesModTag.HAUNT_SPAWNABLE_ON, SPECTRAL_SPAWNS);
        this.tag(JamiesModTag.HEATER_BLOCKS, "minecraft:lava", "minecraft:magma_block", "minecraft:fire",
                "minecraft:soul_fire", "minecraft:campfire", "minecraft:soul_campfire");
        this.tag(JamiesModTag.HURT_SPECTRAL_BLOCKS, "minecraft:iron_block", "minecraft:raw_iron_block",
                "minecraft:iron_ore", "minecraft:deepslate_iron_ore", "minecraft:iron_door", "minecraft:iron_trapdoor",
                "minecraft:iron_bars", "minecraft:chain", "bystone_iron_ore", "byslate_iron_ore", "#minecraft:anvil",
                "#minecraft:cauldrons", "#minecraft:rails", "minecraft:lantern", "minecraft:soul_lantern",
                "minecraft:blast_furnace", "minecraft:tripwire_hook", "minecraft:stonecutter");
        this.tag(JamiesModTag.ICE_BOUQUET_FORBIDDEN, "#heater_blocks");
        this.tag(TagKey.create(Registries.BLOCK, Bygone.id("infiniburn_bygone")), "minecraft:netherrack",
                "minecraft:magma_block");
        this.tag(TagKey.create(Registries.BLOCK, Bygone.id("lichen_can_place_on")), "alpha_moss_block",
                "alpha_mossy_claystone", "amber", "amber_sand", "amber_sandstone", "amberstone", "byslate",
                "byslate_coal_ore", "byslate_copper_ore", "byslate_iron_ore", "bystone", "bystone_coal_ore",
                "bystone_copper_ore", "bystone_iron_ore", "claystone", "coarse_claystone", "cobbled_amber",
                "cracked_megalith_block", "glow_gravel", "glowing_amber", "lit_cracked_megalith_block", "lithine_ore",
                "malachite", "megalith_block", "mossy_claystone", "pointed_amber", "shelf_mold_block",
                "shelf_mold_moss_block", "shelf_mycelium", "shellsand", "shellstone", "minecraft:basalt",
                "minecraft:moss_block");
        this.tag(JamiesModTag.LITHOPLASM_LIGHT_BLOCKS, "litho", "lithoplasmic_powder", "lithoplasmic_powder_block",
                "megalith_totem", "glowing_plasmic_byslate_bricks", "glowing_cracked_plasmic_byslate_bricks",
                "glowing_plasmic_byslate_bricks_stairs", "glowing_plasmic_byslate_bricks_slab",
                "glowing_plasmic_byslate_bricks_wall", "lithine_lamp", "ice_bouquet");
        this.tag(JamiesModTag.LITHY_SPAWNABLE_ON, SPECTRAL_SPAWNS);
        this.tag(JamiesModTag.MEGALITH_BLOCKS, "angry_megalith_face", "cryptic_megalith_face", "hollow_megalith_face",
                "megalith_face", "angry_megalith_lantern", "cryptic_megalith_lantern", "hollow_megalith_lantern",
                "megalith_lantern");
        this.tag(JamiesModTag.MOLD_REPLACEABLE, "bystone", "byslate", "claystone", "#minecraft:base_stone_overworld",
                "#minecraft:cave_vines", "#minecraft:dirt");
        this.tag(JamiesModTag.MOSSY, "sable_moss_block", "sable_moss_carpet");
        this.tag(JamiesModTag.PEST_REPELLENTS, "plaga", "plaga_wall");
        this.tag(JamiesModTag.REAVER_SPAWNABLE_ON, SPECTRAL_SPAWNS);
        this.tag(JamiesModTag.SABEAST_REPELLENTS, "minecraft:torch", "minecraft:soul_torch", "minecraft:fire",
                "ice_bouquet");
        this.tag(JamiesModTag.SABLE_LOGS, SABLE_LOGS);
        this.tag(TagKey.create(Registries.BLOCK, Bygone.id("sable_moss_replaceable")), "#minecraft:moss_replaceable",
                "byslate");
        this.tag(JamiesModTag.SHELF_FUNGI);
        this.tag(JamiesModTag.SPECTRAL_BLOCKS, "glowing_plasmic_byslate_bricks", "glowing_cracked_plasmic_byslate_bricks",
                "glowing_plasmic_byslate_bricks_stairs", "glowing_plasmic_byslate_bricks_slab",
                "glowing_plasmic_byslate_bricks_wall", "plasmic_byslate_bricks", "chiseled_plasmic_byslate_bricks",
                "cracked_plasmic_byslate_bricks", "plasmic_byslate_bricks_stairs", "plasmic_byslate_bricks_slab",
                "plasmic_byslate_bricks_wall", "plasmic_byslate", "plasmic_byslate_stairs", "plasmic_byslate_slab",
                "plasmic_byslate_wall");
        this.tag(JamiesModTag.SPRINKLERS, "ancient_sprinkler");
        this.append(TagKey.create(Registries.BLOCK, Bygone.id("terraclaystone_ore_replaceables")), "terraclaystone");
        this.append(TagKey.create(Registries.BLOCK, Bygone.id("terracotta_ore_replaceables")), "minecraft:terracotta");
        this.tag(JamiesModTag.UMBRAL_SOIL, "umbral_soil");
        this.tag(TagKey.create(Registries.BLOCK, Bygone.id("vent_replaceable")), "#minecraft:base_stone_overworld",
                "#minecraft:cave_vines", "#minecraft:dirt");
        this.tag(JamiesModTag.WALL_CORALS, "rugosa_coral_wall_fan", "tabulata_coral_wall_fan", "pillar_coral_wall_fan",
                "thamnopora_coral_wall_fan");
        this.tag(JamiesModTag.WHIRLIWEEDS, "big_whirliweed", "whirliweed");
        this.tag(JamiesModTag.WISP_SPAWNABLE_ON, SPECTRAL_SPAWNS);
        this.tag(JamiesModTag.WRAITH_SPAWNABLE_ON, SPECTRAL_SPAWNS);
    }

    private void other() {
        this.tag(JamiesModTag.SPECTRAL_VULNERABLE_TO_DAMAGE, "#minecraft:bypasses_invulnerability", "haunted");
        this.tag(JamiesModTag.DimensionTypes.HAS_HAUNTINGS, "bygone");
        this.tag(JamiesModTag.DimensionTypes.MAPS_IGNORE_CEILING, "bygone");
        this.append(TagKey.create(Registries.ENCHANTMENT, Bygone.id("exclusive_set/theft")), "leeching", "siphoning");
        this.append(TagKey.create(Registries.ENCHANTMENT, Bygone.id("exclusive_set/theft_curse")), "suffocating_curse",
                "famine_curse");
        this.tag(JamiesModTag.COPPERBUGNEST_INHABITORS, "copperbug");
        this.tag(JamiesModTag.ICE_BOUQUET_HEALS, "wraith");
        this.tag(JamiesModTag.NOT_FREEZE_WALLOW, "mooboo", "sabeast");
        this.tag(JamiesModTag.SPECTRAL, "haunt", "mooboo", "wraith", "reaver", "geist", "wallow", "mourn", "whisper",
                "scare");
        this.tag(JamiesModTag.SPECTRAL_VULNERABLE_TO_ENTITY, "lithoplasm_arrow", "haunt", "reaver", "sabeast");
        this.tag(JamiesModTag.LITHO, "litho", "flowing_litho");
        this.tag(JamiesModTag.AIRLESS_BREATHING, "minecraft:water_breathing");
        this.tag(JamiesModTag.IGNORES_PLASMILK, "plasmilk");
        this.append(TagKey.create(Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace("curse")),
                "suffocating_curse", "famine_curse");
        this.append(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.withDefaultNamespace("arthropod")),
                "copperbug", "pesky", "pest", "trilobite");
        this.append(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.withDefaultNamespace("fall_damage_immune")),
                "mooboo", "whiskbill");
        this.append(
                TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.withDefaultNamespace("freeze_immune_entity_types")),
                "wraith", "minecraft:stray", "minecraft:polar_bear", "minecraft:snow_golem", "minecraft:wither", "geist",
                "reaver", "wallow", "haunt", "mourn", "whisper", "scare");
        this.append(TagKey.create(Registries.PAINTING_VARIANT, ResourceLocation.withDefaultNamespace("placeable")),
                "hanging", "shelves", "hallucigeania", "blubs");
    }

    private void bygoneItems() {
        this.tag(TagKey.create(Registries.ITEM, Bygone.id("ancient_logs")), ANCIENT_LOGS);
        this.tag(JamiesModTag.AQUIFAWN_FOOD, "amoeba_gel");
        this.tag(JamiesModTag.BIGBEAK_BREEDING_FOOD, "glow_gourd_beige_slice", "glow_gourd_mauve_slice",
                "glow_gourd_verdant_slice");
        this.tag(JamiesModTag.BIGBEAK_FOOD, TagEntry.optionalTag(ResourceLocation.parse("c:seeds")),
                "minecraft:wheat_seeds", "minecraft:pumpkin_seeds", "minecraft:melon_seeds", "minecraft:beetroot_seeds",
                "amaranth_seeds", "plaga_seeds", "minecraft:torchflower_seeds", "minecraft:pitcher_pod",
                "glow_gourd_beige_seeds", "glow_gourd_mauve_seeds", "glow_gourd_verdant_seeds");
        this.tag(JamiesModTag.CANNOT_ADD_TO_GUMBO, "gumbo_bowl", "gumbo_bottle");
        this.tag(JamiesModTag.COPPER_BLOCKS, COPPER_BLOCKS, "minecraft:copper_ingot", "minecraft:raw_copper", "copper_nugget");
        this.tag(JamiesModTag.GUMBO_MAKES_SAFE);
        this.tag(JamiesModTag.SABEAST_AFRAID_PLAYER_HOLD, "minecraft:torch", "minecraft:soul_torch");
        this.tag(TagKey.create(Registries.ITEM, Bygone.id("sable_logs")), SABLE_LOGS);
        this.tag(JamiesModTag.SPECTRAL_VULNERABLE_TO_ITEM, "minecraft:iron_shovel", "minecraft:iron_axe",
                "minecraft:iron_pickaxe", "minecraft:iron_sword", "minecraft:iron_hoe", "lithoplasm_arrow");
        this.tag(JamiesModTag.VERDAGRIS_ITEMS, "verdigris_scrap", "verdigris_ingot", "verdigris_blade", "verdigris_bow",
                "ancient_hook");
        this.tag(JamiesModTag.WHIRLIWEEDS_ITEM, "big_whirliweed", "whirliweed");
        this.tag(JamiesModTag.WHISKBILL_FOOD, WHISKBILL_FOOD);
    }

    private void worldgen() {
        this.tag(JamiesModTag.ALLOWS_PRIMORDIAL_FISH_SPAWNS_AT_ANY_HEIGHT, "primordial_ocean", "primordial_shores");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/abandonded_farm")), "underhang",
                "bygone_barrens");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/amber_ruin")), "amber_desert");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/bygone_mineshaft")), "underhang");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/fossil")), "underhang", "amber_desert",
                "bygone_barrens");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/roots")), "underhang");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/ruin")), "underhang");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/sewer")), "underhang", "amber_desert",
                "primordial_ocean");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/temple")), "underhang", "bygone_barrens",
                "alphahang", "shelfhollow", "amber_desert", "sable_forest", "megalith_field", "primordial_shores");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/underground_house")), "underhang",
                "bygone_barrens", "alphahang", "shelfhollow");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/village_sable")), "sable_forest");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("has_structure/village_underhang")), "underhang");
        this.tag(TagKey.create(Registries.BIOME, Bygone.id("is_bygone")), "alphahang", "amber_desert", "bygone_barrens",
                "megalith_field", "sable_forest", "shelfhollow", "underhang");
        this.tag(JamiesModTag.SPAWNS_WARM_BIGBEAKS, "amber_desert");
        this.tag(TagKey.create(Registries.STRUCTURE, Bygone.id("amber_ruins")), "amber_ruins");
        this.tag(TagKey.create(Registries.STRUCTURE, Bygone.id("ancient_roots")), "ancient_roots");
        this.tag(TagKey.create(Registries.STRUCTURE, Bygone.id("bygone_fossil")), "bygone_fossil");
        this.tag(JamiesModTag.BYGONE_ITEM_LOCATED, "bygone_portal", "bygone_portal_bygone");
        this.tag(TagKey.create(Registries.STRUCTURE, Bygone.id("bygone_mineshaft")), "bygone_mineshaft");
        this.tag(JamiesModTag.ON_BYGONE_PORTAL_MAPS, "bygone_portal");
        this.tag(TagKey.create(Registries.STRUCTURE, Bygone.id("ruin")), "ruin");
        this.append(TagKey.create(Registries.BIOME, ResourceLocation.withDefaultNamespace("has_closer_water_fog")),
                "primordial_ocean");
    }

    private void minecraftBlocks() {
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("bamboo_plantable_on")),
                "claystone", "mossy_claystone");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("ceiling_hanging_signs")),
                "ancient_hanging_sign", "sable_hanging_sign");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("climbable")), "ancient_vines",
                "cave_vines", "cave_vines_plant", "gourd_vine");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("crops")), "amaranth_crop");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("dirt")), "claystone",
                "coarse_claystone", "mossy_claystone", "shellsand", "alpha_mossy_claystone", "alpha_moss_block",
                "shelf_mycelium", "shelf_mold_block", "sable_moss_block", "umbral_soil", "wriggling_soil");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("doors")), "malachite_door");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("dripstone_replaceable_blocks")),
                "amber_sand", "amber_sandstone", "amber");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("enderman_holdable")),
                "glow_gravel");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("fence_gates")),
                "ancient_fence_gate", "sable_fence_gate");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("fences")), "ancient_fence",
                "sable_fence");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("flower_pots")),
                "potted_chantrelle", "potted_montsechia", "potted_moon_blossom", "potted_rose", "potted_lime_sagaria",
                "potted_pink_sagaria", "potted_purple_sagaria", "potted_yellow_sagaria");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("flowers")), "lime_sagaria",
                "pink_sagaria", "purple_sagaria", "yellow_sagaria", "belladonna", "coleus", "big_whirliweed",
                "whirliweed", "rose", "moon_blossom");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("inside_step_sound_blocks")),
                "belladonna", "coleus");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("leaves")), "ancient_leaves",
                "sable_leaves");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("logs")), "#sable_logs");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("logs_that_burn")),
                "#ancient_logs");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("maintains_farmland")),
                "amaranth_crop", "plaga_crop", "chantrelle");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("mineable/axe")), "ancient_log",
                "ancient_wood", "ancient_roots", "stripped_ancient_log", "stripped_ancient_wood", "ancient_planks",
                "ancient_stairs", "ancient_slab", "ancient_fence", "ancient_fence_gate", "ancient_door",
                "ancient_trapdoor", "ancient_pressure_plate", "ancient_button", "glow_gourd_beige", "glow_gourd_mauve",
                "glow_gourd_verdant", "orange_mushroom_block", "pink_mushroom_block", "purple_mushroom_block",
                "prototaxite_stem", "orange_fungal_bricks", "orange_fungal_stairs", "orange_fungal_wall",
                "orange_fungal_slab", "pink_fungal_bricks", "pink_fungal_stairs", "pink_fungal_wall", "pink_fungal_slab",
                "purple_fungal_bricks", "purple_fungal_stairs", "purple_fungal_wall", "purple_fungal_slab", "sable_log",
                "sable_wood", "stripped_sable_log", "stripped_sable_wood", "sable_planks", "sable_stairs", "sable_slab",
                "sable_fence", "sable_fence_gate", "sable_door", "sable_trapdoor", "sable_pressure_plate", "sable_button",
                "sable_nut", "sable_nut_block");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("mineable/hoe")),
                "sable_leaves", "ancient_leaves", "bale_block", "cloud", "blemish", "blemish_catalyst",
                "alpha_moss_block", "alpha_moss_carpet", "shelf_mold_moss_block", "belladonna", "coleus",
                "sable_moss_block", "sable_moss_carpet", "murkling_egg");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("mineable/pickaxe")), "bystone",
                "byslate", "cobbled_bystone", "cobbled_byslate", "bystone_gold_ore", "bystone_iron_ore",
                "bystone_copper_ore", "bystone_coal_ore", "byslate_gold_ore", "byslate_iron_ore", "byslate_copper_ore",
                "byslate_coal_ore", "malachite", "malachite_chiseled", "malachite_door", "malachite_pillar",
                "malachite_tile", "primordial_vent", "primordial_ventstone", "dead_rugosa_coral",
                "dead_rugosa_coral_block", "dead_rugosa_coral_fan", "dead_rugosa_coral_wall_fan", "rugosa_coral",
                "rugosa_coral_block", "rugosa_coral_fan", "rugosa_coral_wall_fan", "dead_tabulata_coral",
                "dead_tabulata_coral_block", "dead_tabulata_coral_fan", "dead_tabulata_coral_wall_fan", "tabulata_coral",
                "tabulata_coral_block", "tabulata_coral_fan", "tabulata_coral_wall_fan", "dead_pillar_coral",
                "dead_pillar_coral_block", "dead_pillar_coral_fan", "dead_pillar_coral_wall_fan", "pillar_coral",
                "pillar_coral_block", "pillar_coral_fan", "pillar_coral_wall_fan", "dead_thamnopora_coral",
                "dead_thamnopora_coral_block", "dead_thamnopora_coral_fan", "dead_thamnopora_coral_wall_fan",
                "thamnopora_coral", "thamnopora_coral_block", "thamnopora_coral_fan", "thamnopora_coral_wall_fan",
                "malachite_slab", "malachite_stairs", "malachite_wall", "malachite_tile_slab", "malachite_tile_stairs",
                "malachite_tile_wall", "cobbled_byslate_slab", "cobbled_byslate_stairs", "cobbled_byslate_wall",
                "cobbled_bystone_slab", "cobbled_bystone_stairs", "cobbled_bystone_wall", "amber", "amber_bricks",
                "cobbled_amber", "glowing_amber", "amberstone", "cobbled_amberstone", "amber_sandstone",
                "amber_sandstone_stairs", "amber_sandstone_slab", "amber_sandstone_wall", "chiseled_amber_sandstone",
                "cut_amber_sandstone", "cut_amber_sandstone_slab", "smooth_amber_sandstone",
                "smooth_amber_sandstone_stairs", "smooth_amber_sandstone_slab", "shelf_mycelium", "shelf_mold_block",
                "claystone_bricks", "claystone_bricks_stairs", "claystone_bricks_wall", "claystone_bricks_slab",
                "polished_bystone", "polished_bystone_slab", "polished_bystone_stairs", "polished_bystone_wall",
                "polished_bystone_bricks", "polished_bystone_bricks_slab", "polished_bystone_bricks_stairs",
                "polished_bystone_bricks_wall", "chiseled_polished_bystone", "polished_bystone_shingles",
                "polished_byslate", "polished_byslate_slab", "polished_byslate_stairs", "polished_byslate_wall",
                "polished_byslate_bricks", "polished_byslate_bricks_slab", "polished_byslate_bricks_stairs",
                "polished_byslate_bricks_wall", "chiseled_polished_byslate", "polished_byslate_shingles",
                "verdigris_block", "verdigris_scrap_block", "lithine_ore", "lithine_lamp", "megalith_block",
                "cracked_megalith_block", "lit_cracked_megalith_block", "angry_megalith_face", "angry_megalith_lantern",
                "cryptic_megalith_face", "cryptic_megalith_lantern", "hollow_megalith_face", "hollow_megalith_lantern",
                "megalith_face", "megalith_lantern", "megalith_totem", "gumbo_pot", "sable_mossy_byslate",
                "sable_mossy_byslate_slab", "sable_mossy_byslate_stairs", "sable_mossy_byslate_wall", "shellstone",
                "shellstone_slab", "shellstone_stairs", "shellstone_wall", "shellstone_bricks", "shellstone_bricks_slab",
                "shellstone_bricks_stairs", "shellstone_bricks_wall", "shellstone_pillar", "cracked_shellstone_bricks",
                "chiseled_shellstone_bricks", "white_glow_concrete", "orange_glow_concrete", "magenta_glow_concrete",
                "light_blue_glow_concrete", "yellow_glow_concrete", "lime_glow_concrete", "pink_glow_concrete",
                "gray_glow_concrete", "light_gray_glow_concrete", "cyan_glow_concrete", "purple_glow_concrete",
                "blue_glow_concrete", "brown_glow_concrete", "green_glow_concrete", "red_glow_concrete",
                "black_glow_concrete", "plasmic_lithine_ore", "chiseled_plasmic_byslate_bricks",
                "cracked_plasmic_byslate_bricks", "glowing_cracked_plasmic_byslate_bricks",
                "glowing_plasmic_byslate_bricks", "glowing_plasmic_byslate_bricks_slab",
                "glowing_plasmic_byslate_bricks_stairs", "glowing_plasmic_byslate_bricks_wall", "plasmic_byslate",
                "plasmic_byslate_slab", "plasmic_byslate_stairs", "plasmic_byslate_wall", "plasmic_byslate_bricks",
                "plasmic_byslate_bricks_slab", "plasmic_byslate_bricks_stairs", "plasmic_byslate_bricks_wall",
                "chiseled_terraclaystone", "embedded_chiseled_terraclaystone", "embedded_terraclaystone_bricks",
                "embedded_terraclaystone", "terraclaystone", "terraclaystone_slab", "terraclaystone_stairs",
                "terraclaystone_wall", "terraclaystone_bricks", "terraclaystone_bricks_slab",
                "terraclaystone_bricks_stairs", "terraclaystone_bricks_wall");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("mineable/shovel")),
                "claystone", "claystone_farmland", "coarse_claystone", "mossy_claystone", "alpha_mossy_claystone",
                "mossy_claystone_path", "alpha_mossy_claystone_path", "shellsand", "glow_gravel", "amber_sand",
                "umbral_soil", "wriggling_soil", "white_glow_concrete_powder", "orange_glow_concrete_powder",
                "magenta_glow_concrete_powder", "light_blue_glow_concrete_powder", "yellow_glow_concrete_powder",
                "lime_glow_concrete_powder", "pink_glow_concrete_powder", "gray_glow_concrete_powder",
                "light_gray_glow_concrete_powder", "cyan_glow_concrete_powder", "purple_glow_concrete_powder",
                "blue_glow_concrete_powder", "brown_glow_concrete_powder", "green_glow_concrete_powder",
                "red_glow_concrete_powder", "black_glow_concrete_powder");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("mooshrooms_spawnable_on")),
                "shelf_mycelium", "shelf_mold_block");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("mushroom_grow_block")),
                "shelf_mycelium", "shelf_mold_block");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("needs_diamond_tool")),
                "verdigris_block", "verdigris_scrap_block");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("needs_iron_tool")),
                "lithine_ore", "bystone_gold_ore", "byslate_gold_ore");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("needs_stone_tool")),
                "bystone_iron_ore", "bystone_copper_ore", "shellstone", "shellstone_slab", "shellstone_stairs",
                "shellstone_wall", "shellstone_bricks", "shellstone_bricks_slab", "shellstone_bricks_stairs",
                "shellstone_bricks_wall", "chiseled_shellstone_bricks", "shellstone_pillar", "cracked_shellstone_bricks",
                "byslate", "byslate_iron_ore", "byslate_copper_ore", "lithine_lamp", "megalith_block",
                "cracked_megalith_block", "lit_cracked_megalith_block", "angry_megalith_face", "angry_megalith_lantern",
                "cryptic_megalith_face", "cryptic_megalith_lantern", "hollow_megalith_face", "hollow_megalith_lantern",
                "megalith_face", "megalith_lantern", "megalith_totem");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("planks")), "ancient_planks",
                "sable_planks");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("replaceable")), "tall_grass",
                "under_grass", "montsechia", "lime_sagaria", "pink_sagaria", "purple_sagaria", "yellow_sagaria",
                "rafflesia", "gourd_vine", "creosote", "creosote_sprouts", "belladonna", "coleus", "shelf_roots",
                "shelf_mold", "shelf_fungus", "shelf_sprouts", "big_whirliweed", "whirliweed", "umbral_grass",
                "moon_blossom", "tall_umbral_grass", "sable_grass", "sable_grass_plant", "sablossom", "sable_branch",
                "sable_branch_plant", "thorny_sable_branch", "thorny_sable_branch_plant");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("replaceable_by_trees")),
                "tall_grass", "under_grass", "montsechia", "lime_sagaria", "pink_sagaria", "purple_sagaria",
                "yellow_sagaria", "rafflesia", "gourd_vine", "creosote", "creosote_sprouts", "belladonna", "coleus",
                "shelf_roots", "shelf_mold", "shelf_fungus", "shelf_sprouts", "big_whirliweed", "whirliweed",
                "umbral_grass", "moon_blossom", "tall_umbral_grass", "sable_grass", "sable_grass_plant", "sablossom",
                "sable_branch", "sable_branch_plant", "thorny_sable_branch", "thorny_sable_branch_plant");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("sand")), "shellsand",
                "amber_sand");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("sculk_replaceable")),
                "glow_gravel");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("slabs")),
                "cobbled_bystone_slab", "cobbled_byslate_slab", "ancient_slab", "malachite_slab", "malachite_tile_slab",
                "orange_fungal_slab", "pink_fungal_slab", "purple_fungal_slab", "claystone_bricks_slab",
                "polished_bystone_bricks_slab", "polished_bystone_slab", "polished_byslate_bricks_slab",
                "polished_byslate_slab", "amber_sandstone_slab", "cut_amber_sandstone_slab",
                "smooth_amber_sandstone_slab", "sable_mossy_byslate_slab", "shellstone_slab", "shellstone_bricks_slab",
                "glowing_plasmic_byslate_bricks_slab", "plasmic_byslate_bricks_slab", "plasmic_byslate_slab",
                "terraclaystone_bricks_slab", "terraclaystone_slab");
        this.tag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("smelts_to_glass")),
                "amber_sand");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("sniffer_diggable_block")),
                "claystone", "mossy_claystone");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("sniffer_egg_hatch_boost")),
                "mossy_claystone");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("stairs")),
                "cobbled_bystone_stairs", "cobbled_byslate_stairs", "malachite_stairs", "malachite_tile_stairs",
                "orange_fungal_stairs", "pink_fungal_stairs", "purple_fungal_stairs", "claystone_bricks_stairs",
                "polished_bystone_bricks_stairs", "polished_bystone_stairs", "polished_byslate_bricks_stairs",
                "polished_byslate_stairs", "amber_sandstone_stairs", "smooth_amber_sandstone_stairs",
                "sable_mossy_byslate_stairs", "shellstone_stairs", "shellstone_bricks_stairs",
                "glowing_plasmic_byslate_bricks_stairs", "plasmic_byslate_bricks_stairs", "plasmic_byslate_stairs",
                "terraclaystone_bricks_stairs", "terraclaystone_stairs");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("standing_signs")),
                "ancient_sign", "sable_sign");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("sword_efficient")),
                "belladonna", "coleus", "big_whirliweed", "whirliweed", "chantrelle");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wall_hanging_signs")),
                "ancient_wall_hanging_sign", "sable_wall_hanging_sign");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wall_signs")),
                "ancient_wall_sign", "sable_wall_sign");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("walls")),
                "malachite_tile_wall", "malachite_wall", "cobbled_byslate_wall", "cobbled_bystone_wall",
                "orange_fungal_wall", "pink_fungal_wall", "purple_fungal_wall", "claystone_bricks_wall",
                "polished_bystone_bricks_wall", "polished_bystone_wall", "polished_byslate_bricks_wall",
                "polished_byslate_wall", "amber_sandstone_wall", "sable_mossy_byslate_wall", "shellstone_wall",
                "shellstone_bricks_wall", "glowing_plasmic_byslate_bricks_wall", "plasmic_byslate_bricks_wall",
                "plasmic_byslate_wall", "terraclaystone_bricks_wall", "terraclaystone_wall");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_buttons")),
                "ancient_button", "sable_button");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_doors")),
                "ancient_door", "sable_door");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_fences")),
                "ancient_fence", "sable_fence");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_pressure_plates")),
                "ancient_pressure_plate", "sable_pressure_plate");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_slabs")),
                "ancient_slab", "sable_slab");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_stairs")),
                "ancient_stairs", "sable_stairs");
        this.append(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("wooden_trapdoors")),
                "ancient_trapdoor", "sable_trapdoor");
    }

    private void minecraftItems() {
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("enchantable/durability")),
                "ancient_hook");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("smelts_to_glass")),
                "amber_sand");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("swords")), "verdigris_blade");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("arrows")), "exotic_arrow",
                "lithoplasm_arrow");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("chest_armor")),
                "scale_chestplate");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("decorated_pot_sherds")),
                "beak_pottery_sherd", "murky_pottery_sherd");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("fishes")), "coelacanth",
                "cooked_coelacanth");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("foot_armor")), "scale_boots");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("hanging_signs")),
                "ancient_hanging_sign", "sable_hanging_sign");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("head_armor")), "scale_helmet");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("leaves")), "ancient_leaves",
                "sable_leaves");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("leg_armor")),
                "carapace_greaves", "scale_leggings");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("logs")), "ancient_log",
                "sable_log");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("logs_that_burn")),
                "ancient_log");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("piglin_loved")),
                "gold_beak_armor");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("planks")), "ancient_planks",
                "sable_planks");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("signs")), "ancient_sign",
                "sable_sign");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("slabs")),
                "cobbled_bystone_slab", "cobbled_byslate_slab", "ancient_slab", "sable_slab", "malachite_slab",
                "malachite_tile_slab", "polished_bystone_bricks_slab", "polished_bystone_slab",
                "polished_byslate_bricks_slab", "polished_byslate_slab", "amber_sandstone_slab",
                "cut_amber_sandstone_slab", "smooth_amber_sandstone_slab", "shellstone_slab", "shellstone_bricks_slab",
                "terraclaystone_slab", "terraclaystone_bricks_slab");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("small_flowers")),
                "lime_sagaria", "pink_sagaria", "purple_sagaria", "yellow_sagaria", "rafflesia", "montsechia");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("stairs")),
                "polished_bystone_bricks_stairs", "polished_bystone_stairs", "polished_byslate_bricks_stairs",
                "polished_byslate_stairs", "amber_sandstone_stairs", "smooth_amber_sandstone_stairs", "shellstone_stairs",
                "shellstone_bricks_stairs", "terraclaystone_stairs", "terraclaystone_bricks_stairs");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("stone_crafting_materials")),
                STONE_MATERIALS);
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("stone_tool_materials")),
                STONE_MATERIALS);
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("trim_materials")),
                "verdigris_ingot");
        this.append(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("trimmable_armor")),
                "scale_helmet", "scale_chestplate", "scale_leggings", "scale_boots");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("walls")),
                "polished_bystone_bricks_wall", "polished_bystone_wall", "polished_byslate_bricks_wall",
                "polished_byslate_wall", "amber_sandstone_wall", "shellstone_wall", "shellstone_bricks_wall",
                "terraclaystone_wall", "terraclaystone_bricks_wall");
        this.tag(TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("wooden_slabs")), "ancient_slab",
                "sable_slab");
    }

    private void append(TagKey<?> key, Object... entries) {
        this.write(key, true, entries);
    }

    private void tag(TagKey<?> key, Object... entries) {
        this.write(key, false, entries);
    }

    private void write(TagKey<?> key, boolean append, Object[] entries) {
        JsonArray values = new JsonArray();
        for (Object entry : entries) {
            if (entry instanceof List<?> list) {
                list.forEach(value -> values.add(element(value)));
            } else {
                values.add(element(entry));
            }
        }
        JsonObject tag = object("values", values);
        if (append) tag.addProperty("replace", false);
        this.save(key.location().withPrefix(Registries.tagsDirPath(key.registry()) + "/"), tag);
    }

    private static JsonElement element(Object value) {
        if (value instanceof TagEntry entry) return TagEntry.CODEC.encodeStart(JsonOps.INSTANCE, entry).getOrThrow();
        String name = (String) value;
        return new JsonPrimitive(name.startsWith("#") ? "#" + id(name.substring(1)) : id(name).toString());
    }
}
