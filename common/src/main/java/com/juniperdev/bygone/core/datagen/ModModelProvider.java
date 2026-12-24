package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.data.PackOutput;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModModelProvider extends ModDataProvider {
    private static final String BLOCK = "bygone:block/";
    private final Map<String, JsonObject> templates = new HashMap<>();

    public ModModelProvider(PackOutput output) {
        super(output, PackOutput.Target.RESOURCE_PACK, "Block and item models");
    }

    @Override
    protected void generate() {
        this.buildingBlocks();
        this.simpleBlocks();
        this.otherBlocks();
        this.customBlocks();
        this.items();
    }

    private void buildingBlocks() {
        this.stairs("amber_sandstone_stairs", "amber_sandstone");
        this.wall("amber_sandstone_wall", "amber_sandstone");
        this.door("ancient_door");
        this.slab("ancient_slab", "ancient_planks");
        this.stairs("ancient_stairs", "ancient_planks");
        this.slab("claystone_bricks_slab", "claystone_bricks");
        this.stairs("claystone_bricks_stairs", "claystone_bricks");
        this.wall("claystone_bricks_wall", "claystone_bricks");
        this.slab("cobbled_byslate_slab", "cobbled_byslate");
        this.stairs("cobbled_byslate_stairs", "cobbled_byslate");
        this.wall("cobbled_byslate_wall", "cobbled_byslate");
        this.slab("cobbled_bystone_slab", "cobbled_bystone");
        this.stairs("cobbled_bystone_stairs", "cobbled_bystone");
        this.wall("cobbled_bystone_wall", "cobbled_bystone");
        this.slab("cut_amber_sandstone_slab",
            object(
                "bottom", "bygone:block/amber_sandstone_bottom", "side", "bygone:block/cut_amber_sandstone",
                "top", "bygone:block/amber_sandstone_top"));
        this.slab("glowing_plasmic_byslate_bricks_slab", "glowing_plasmic_byslate_bricks");
        this.stairs("glowing_plasmic_byslate_bricks_stairs", "glowing_plasmic_byslate_bricks");
        this.wall("glowing_plasmic_byslate_bricks_wall", "glowing_plasmic_byslate_bricks");
        this.door("malachite_door");
        this.slab("malachite_slab", "malachite");
        this.stairs("malachite_stairs", "malachite");
        this.slab("malachite_tile_slab", "malachite_tile");
        this.stairs("malachite_tile_stairs", "malachite_tile");
        this.wall("malachite_tile_wall", "malachite_tile");
        this.wall("malachite_wall", "malachite");
        this.slab("orange_fungal_slab", "orange_fungal_bricks");
        this.stairs("orange_fungal_stairs", "orange_fungal_bricks");
        this.wall("orange_fungal_wall", "orange_fungal_bricks");
        this.slab("pink_fungal_slab", "pink_fungal_bricks");
        this.stairs("pink_fungal_stairs", "pink_fungal_bricks");
        this.wall("pink_fungal_wall", "pink_fungal_bricks");
        this.slab("plasmic_byslate_bricks_slab", "plasmic_byslate_bricks");
        this.stairs("plasmic_byslate_bricks_stairs", "plasmic_byslate_bricks");
        this.wall("plasmic_byslate_bricks_wall", "plasmic_byslate_bricks");
        this.slab("plasmic_byslate_slab", "plasmic_byslate");
        this.stairs("plasmic_byslate_stairs", "plasmic_byslate");
        this.wall("plasmic_byslate_wall", "plasmic_byslate");
        this.slab("polished_byslate_bricks_slab", "polished_byslate_bricks");
        this.stairs("polished_byslate_bricks_stairs", "polished_byslate_bricks");
        this.wall("polished_byslate_bricks_wall", "polished_byslate_bricks");
        this.slab("polished_byslate_slab", "polished_byslate");
        this.stairs("polished_byslate_stairs", "polished_byslate");
        this.wall("polished_byslate_wall", "polished_byslate");
        this.slab("polished_bystone_bricks_slab", "polished_bystone_bricks");
        this.stairs("polished_bystone_bricks_stairs", "polished_bystone_bricks");
        this.wall("polished_bystone_bricks_wall", "polished_bystone_bricks");
        this.slab("polished_bystone_slab", "polished_bystone");
        this.stairs("polished_bystone_stairs", "polished_bystone");
        this.wall("polished_bystone_wall", "polished_bystone");
        this.slab("purple_fungal_slab", "purple_fungal_bricks");
        this.stairs("purple_fungal_stairs", "purple_fungal_bricks");
        this.wall("purple_fungal_wall", "purple_fungal_bricks");
        this.door("sable_door");
        this.slab("sable_mossy_byslate_slab", "sable_mossy_byslate");
        this.stairs("sable_mossy_byslate_stairs", "sable_mossy_byslate");
        this.wall("sable_mossy_byslate_wall", "sable_mossy_byslate");
        this.slab("sable_slab", "sable_planks");
        this.stairs("sable_stairs", "sable_planks");
        this.slab("shellstone_bricks_slab", "shellstone_bricks");
        this.stairs("shellstone_bricks_stairs", "shellstone_bricks");
        this.wall("shellstone_bricks_wall", "shellstone_bricks");
        this.slab("shellstone_slab", "shellstone");
        this.stairs("shellstone_stairs", "shellstone");
        this.wall("shellstone_wall", "shellstone");
        this.slab("smooth_amber_sandstone_slab", "smooth_amber_sandstone");
        this.stairs("smooth_amber_sandstone_stairs", "smooth_amber_sandstone");
        this.slab("terraclaystone_bricks_slab", "terraclaystone_bricks");
        this.stairs("terraclaystone_bricks_stairs", "terraclaystone_bricks");
        this.wall("terraclaystone_bricks_wall", "terraclaystone_bricks");
        this.slab("terraclaystone_slab", "terraclaystone");
        this.stairs("terraclaystone_stairs", "terraclaystone");
        this.wall("terraclaystone_wall", "terraclaystone");
    }

    private void simpleBlocks() {
        this.textured("cube_all", "all", "alpha_moss_block", "amber", "amber_bricks", "amber_sand", "amberstone",
                "ancient_leaves", "ancient_planks", "blemish", "bygone_portal_frame_block", "byslate", "byslate_coal_ore",
                "byslate_copper_ore", "byslate_gold_ore", "byslate_iron_ore", "bystone", "bystone_coal_ore",
                "bystone_copper_ore", "bystone_gold_ore", "bystone_iron_ore", "chiseled_terraclaystone", "claystone",
                "claystone_bricks", "cloud", "coarse_claystone", "cobbled_amber", "cobbled_amberstone", "cobbled_byslate",
                "cobbled_bystone", "cobbled_seaglass", "cracked_plasmic_byslate_bricks", "cracked_shellstone_bricks",
                "dead_pillar_coral_block", "dead_rugosa_coral_block", "dead_tabulata_coral_block",
                "dead_thamnopora_coral_block", "embedded_chiseled_terraclaystone", "embedded_terraclaystone",
                "embedded_terraclaystone_bricks", "glow_gravel", "glowing_amber",
                "glowing_cracked_plasmic_byslate_bricks", "glowing_plasmic_byslate_bricks", "lithine_lamp_1",
                "lithine_lamp_2", "lithine_lamp_3", "lithine_lamp_4", "lithine_lamp_5", "lithine_lamp_6",
                "lithine_lamp_7", "lithine_ore", "lithoplasmic_powder_block", "malachite", "malachite_tile",
                "orange_fungal_bricks", "orange_mushroom_block", "pillar_coral_block", "pink_fungal_bricks",
                "pink_mushroom_block", "plasmic_byslate", "plasmic_byslate_bricks", "plasmic_lithine_ore",
                "polished_byslate", "polished_byslate_bricks", "polished_byslate_shingles", "polished_bystone",
                "polished_bystone_bricks", "polished_bystone_shingles", "primordial_ventstone", "purple_fungal_bricks",
                "purple_mushroom_block", "rugosa_coral_block", "sable_leaves", "sable_mossy_byslate", "sable_planks",
                "shellsand", "shellstone", "shellstone_bricks", "smooth_amber_sandstone", "suspicious_claystone_0",
                "suspicious_claystone_1", "suspicious_claystone_2", "suspicious_claystone_3", "suspicious_shellsand_0",
                "suspicious_shellsand_1", "suspicious_shellsand_2", "suspicious_shellsand_3", "tabulata_coral_block",
                "terraclaystone", "terraclaystone_bricks", "thamnopora_coral_block", "umbral_soil", "verdigris_block",
                "wriggling_soil");
        this.textured("crop", "crop", "amaranth_crop_stage0", "amaranth_crop_stage1", "amaranth_crop_stage2",
                "amaranth_crop_stage3", "amaranth_crop_stage4", "amaranth_crop_stage5", "amaranth_crop_stage6",
                "amaranth_crop_stage7");
        this.textured("leaves", "all", "ancient_roots");
        this.textured("cross", "cross", "ancient_sapling", "big_whirliweed_bottom", "big_whirliweed_top", "cave_vines",
                "cave_vines_plant", "charnia_bottom", "charnia_top", "creosote", "creosote_sprouts", "crinoid",
                "dead_pillar_coral", "dead_rugosa_coral", "dead_tabulata_coral", "dead_thamnopora_coral", "gourd_vine",
                "montsechia", "moon_blossom", "pillar_coral", "rose", "rugosa_coral", "sable_branch",
                "sable_branch_plant", "sable_grass", "sable_grass_plant", "sable_sapling", "sablossom", "sagaria",
                "shelf_fungus", "shelf_mold_bottom", "shelf_mold_sprouts", "shelf_mold_top", "shelf_roots",
                "shelf_sprouts", "tabulata_coral", "tall_umbral_grass_bottom", "tall_umbral_grass_top",
                "thamnopora_coral", "thorny_sable_branch", "thorny_sable_branch_plant", "umbral_grass", "whirliweed");
        this.textured("coral_fan", "fan", "dead_pillar_coral_fan", "dead_rugosa_coral_fan", "dead_tabulata_coral_fan",
                "dead_thamnopora_coral_fan", "orange_fungi_fan", "pillar_coral_fan", "pink_fungi_fan", "purple_fungi_fan",
                "rugosa_coral_fan", "tabulata_coral_fan", "thamnopora_coral_fan");
        this.textured("carpet", "wool", "haunted_ground");
        this.textured("template_torch", "torch", "plaga");
        this.textured("tinted_cross", "cross", "speed_wheat_bottom", "speed_wheat_top", "tall_grass_bottom",
                "tall_grass_top");
    }

    private void otherBlocks() {
        this.block("alpha_moss_carpet", "minecraft:block/carpet", object("wool", "bygone:block/alpha_moss_block"));
        this.block("amber_sandstone", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/amber_sandstone_bottom", "side", "bygone:block/amber_sandstone",
                "top", "bygone:block/amber_sandstone_top"));
        this.block("amber_sandstone_slab", "minecraft:block/slab",
            object(
                "bottom", "bygone:block/amber_sandstone_bottom", "side", "bygone:block/amber_sandstone",
                "top", "bygone:block/amber_sandstone_top"));
        this.block("amber_sandstone_slab_top", "minecraft:block/slab_top",
            object(
                "bottom", "bygone:block/amber_sandstone", "side", "bygone:block/amber_sandstone",
                "top", "bygone:block/amber_sandstone"));
        this.block("ancient_button", "minecraft:block/button", object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_button_inventory", "minecraft:block/button_inventory",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_button_pressed", "minecraft:block/button_pressed",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_gate", "minecraft:block/template_fence_gate",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_gate_open", "minecraft:block/template_fence_gate_open",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_gate_wall", "minecraft:block/template_fence_gate_wall",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_gate_wall_open", "minecraft:block/template_fence_gate_wall_open",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_inventory", "minecraft:block/fence_inventory",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_post", "minecraft:block/fence_post",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_fence_side", "minecraft:block/fence_side",
            object("texture", "bygone:block/ancient_planks"));
        this.save("models/block/ancient_hanging_sign",
            object("textures", object("particle", "bygone:block/stripped_ancient_log")));
        this.block("ancient_log", "minecraft:block/cube_column",
            object("end", "bygone:block/ancient_log_top", "side", "bygone:block/ancient_log"));
        this.block("ancient_log_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/ancient_log_top", "side", "bygone:block/ancient_log"));
        this.block("ancient_pressure_plate", "minecraft:block/pressure_plate_up",
            object("texture", "bygone:block/ancient_planks"));
        this.block("ancient_pressure_plate_down", "minecraft:block/pressure_plate_down",
            object("texture", "bygone:block/ancient_planks"));
        this.save("models/block/ancient_sign", object("textures", object("particle", "bygone:block/ancient_planks")));
        this.block("ancient_trapdoor_bottom", "minecraft:block/template_trapdoor_bottom",
            object("texture", "bygone:block/ancient_trapdoor"));
        this.block("ancient_trapdoor_open", "minecraft:block/template_trapdoor_open",
            object("texture", "bygone:block/ancient_trapdoor"));
        this.block("ancient_trapdoor_top", "minecraft:block/template_trapdoor_top",
            object("texture", "bygone:block/ancient_trapdoor"));
        this.block("ancient_wood", "minecraft:block/cube_column",
            object("end", "bygone:block/ancient_log", "side", "bygone:block/ancient_log"));
        this.block("angry_megalith_face", "minecraft:block/orientable",
            object(
                "front", "bygone:block/angry_megalith_face", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("angry_megalith_lantern", "minecraft:block/orientable",
            object(
                "front", "bygone:block/angry_megalith_lantern", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("bale_block", "minecraft:block/cube_column",
            object("end", "bygone:block/amaranth_bale_top", "side", "bygone:block/amaranth_bale_side"));
        this.block("bale_block_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/amaranth_bale_top", "side", "bygone:block/amaranth_bale_side"));
        this.block("belladonna_1", "minecraft:block/flowerbed_1",
            object("flowerbed", "bygone:block/belladonna", "stem", "bygone:block/belladonna_stem"));
        this.block("belladonna_2", "minecraft:block/flowerbed_2",
            object("flowerbed", "bygone:block/belladonna", "stem", "bygone:block/belladonna_stem"));
        this.block("belladonna_3", "minecraft:block/flowerbed_3",
            object("flowerbed", "bygone:block/belladonna", "stem", "bygone:block/belladonna_stem"));
        this.block("belladonna_4", "minecraft:block/flowerbed_4",
            object("flowerbed", "bygone:block/belladonna", "stem", "bygone:block/belladonna_stem"));
        this.block("big_beak_egg_not_cracked", "bygone:block/big_beak_egg",
            object(
                "bottom", "bygone:block/big_beak_egg_not_cracked_bottom",
                "east", "bygone:block/big_beak_egg_not_cracked_east",
                "north", "bygone:block/big_beak_egg_not_cracked_north",
                "south", "bygone:block/big_beak_egg_not_cracked_south",
                "top", "bygone:block/big_beak_egg_not_cracked_top",
                "west", "bygone:block/big_beak_egg_not_cracked_west"));
        this.block("big_beak_egg_slightly_cracked", "bygone:block/big_beak_egg",
            object(
                "bottom", "bygone:block/big_beak_egg_slightly_cracked_bottom",
                "east", "bygone:block/big_beak_egg_slightly_cracked_east",
                "north", "bygone:block/big_beak_egg_slightly_cracked_north",
                "south", "bygone:block/big_beak_egg_slightly_cracked_south",
                "top", "bygone:block/big_beak_egg_slightly_cracked_top",
                "west", "bygone:block/big_beak_egg_slightly_cracked_west"));
        this.block("big_beak_egg_very_cracked", "bygone:block/big_beak_egg",
            object(
                "bottom", "bygone:block/big_beak_egg_very_cracked_bottom",
                "east", "bygone:block/big_beak_egg_very_cracked_east",
                "north", "bygone:block/big_beak_egg_very_cracked_north",
                "south", "bygone:block/big_beak_egg_very_cracked_south",
                "top", "bygone:block/big_beak_egg_very_cracked_top",
                "west", "bygone:block/big_beak_egg_very_cracked_west"));
        this.block("blemish_catalyst", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/blemish_catalyst_top", "side", "bygone:block/blemish_catalyst",
                "top", "bygone:block/blemish_catalyst_top"));
        this.block("blemish_catalyst_bloom", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/blemish_catalyst_top", "side", "bygone:block/blemish_catalyst_on",
                "top", "bygone:block/blemish_catalyst_top"));
        this.block("breath_pod_plant", "minecraft:block/cross", object("cross", "bygone:block/breath_pod"));
        this.block("bygone_portal_y", "minecraft:block/cube_all", object("all", "bygone:block/bygone_portal"));
        this.block("cave_vines_lit", "minecraft:block/cross", object("cross", "bygone:block/cave_vines"));
        this.block("cave_vines_plant_lit", "minecraft:block/cross", object("cross", "bygone:block/cave_vines_plant"));
        this.block("chantrelle", "minecraft:block/cross", object("cross", "bygone:block/chantrelle_crop_stage_3"));
        this.block("chantrelle_stage0", "minecraft:block/cross",
            object("cross", "bygone:block/chantrelle_crop_stage_0"));
        this.block("chantrelle_stage1", "minecraft:block/cross",
            object("cross", "bygone:block/chantrelle_crop_stage_1"));
        this.block("chantrelle_stage2", "minecraft:block/cross",
            object("cross", "bygone:block/chantrelle_crop_stage_2"));
        this.block("chantrelle_stage3", "minecraft:block/cross",
            object("cross", "bygone:block/chantrelle_crop_stage_3"));
        this.block("chiseled_amber_sandstone", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/amber_sandstone_bottom", "side", "bygone:block/chiseled_amber_sandstone",
                "top", "bygone:block/amber_sandstone_top"));
        this.block("chiseled_plasmic_byslate_bricks", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/chiseled_plasmic_byslate_bricks_top",
                "side", "bygone:block/chiseled_plasmic_byslate_bricks",
                "top", "bygone:block/chiseled_plasmic_byslate_bricks_top"));
        this.block("chiseled_polished_byslate", "minecraft:block/cube_column",
            object(
                "end", "bygone:block/chiseled_polished_byslate_top",
                "side", "bygone:block/chiseled_polished_byslate_side"));
        this.block("chiseled_polished_bystone", "minecraft:block/cube_column",
            object(
                "end", "bygone:block/chiseled_polished_bystone_top",
                "side", "bygone:block/chiseled_polished_bystone_side"));
        this.block("chiseled_shellstone_bricks", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/chiseled_shellstone_bricks_bottom",
                "side", "bygone:block/chiseled_shellstone_bricks",
                "top", "bygone:block/chiseled_shellstone_bricks_top"));
        this.block("claystone_farmland", "minecraft:block/template_farmland",
            object("dirt", "bygone:block/claystone", "top", "bygone:block/claystone_farmland"));
        this.block("claystone_farmland_moist", "minecraft:block/template_farmland",
            object("dirt", "bygone:block/claystone", "top", "bygone:block/claystone_farmland_moist"));
        this.block("coleus_1", "minecraft:block/flowerbed_1",
            object("flowerbed", "bygone:block/coleus", "stem", "bygone:block/coleus_stem"));
        this.block("coleus_2", "minecraft:block/flowerbed_2",
            object("flowerbed", "bygone:block/coleus", "stem", "bygone:block/coleus_stem"));
        this.block("coleus_3", "minecraft:block/flowerbed_3",
            object("flowerbed", "bygone:block/coleus", "stem", "bygone:block/coleus_stem"));
        this.block("coleus_4", "minecraft:block/flowerbed_4",
            object("flowerbed", "bygone:block/coleus", "stem", "bygone:block/coleus_stem"));
        this.block("cracked_megalith_block", "minecraft:block/cube_column",
            object("end", "bygone:block/megalith_block_bottom", "side", "bygone:block/cracked_megalith_block_side"));
        this.block("cracked_megalith_block_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/megalith_block_bottom", "side", "bygone:block/cracked_megalith_block_side"));
        this.block("cryptic_megalith_face", "minecraft:block/orientable",
            object(
                "front", "bygone:block/cryptic_megalith_face", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("cryptic_megalith_lantern", "minecraft:block/orientable",
            object(
                "front", "bygone:block/cryptic_megalith_lantern", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("cut_amber_sandstone", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/amber_sandstone_bottom", "side", "bygone:block/cut_amber_sandstone",
                "top", "bygone:block/amber_sandstone_top"));
        this.block("dead_pillar_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/dead_pillar_coral_fan"));
        this.block("dead_rugosa_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/dead_rugosa_coral_fan"));
        this.block("dead_tabulata_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/dead_tabulata_coral_fan"));
        this.block("dead_thamnopora_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/dead_thamnopora_coral_fan"));
        this.block("eelgrass", "minecraft:block/cross", object("cross", "bygone:block/eelgrass_top"));
        this.block("eelgrass_plant", "minecraft:block/cross", object("cross", "bygone:block/eelgrass_body"));
        this.block("hollow_megalith_face", "minecraft:block/orientable",
            object(
                "front", "bygone:block/hollow_megalith_face", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("hollow_megalith_lantern", "minecraft:block/orientable",
            object(
                "front", "bygone:block/hollow_megalith_lantern", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.save("models/block/ice_bouquet_floor0",
            object(
                "parent", "minecraft:block/template_fire_floor", "render_type", "cutout",
                "textures", object("fire", "bygone:block/ice_bouquet_0")));
        this.save("models/block/ice_bouquet_floor1",
            object(
                "parent", "minecraft:block/template_fire_floor", "render_type", "cutout",
                "textures", object("fire", "bygone:block/ice_bouquet_1")));
        this.save("models/block/ice_bouquet_side0",
            object(
                "parent", "minecraft:block/template_fire_side", "render_type", "cutout",
                "textures", object("fire", "bygone:block/ice_bouquet_0")));
        this.save("models/block/ice_bouquet_side1",
            object(
                "parent", "minecraft:block/template_fire_side", "render_type", "cutout",
                "textures", object("fire", "bygone:block/ice_bouquet_1")));
        this.save("models/block/ice_bouquet_side_alt0",
            object(
                "parent", "minecraft:block/template_fire_side_alt", "render_type", "cutout",
                "textures", object("fire", "bygone:block/ice_bouquet_0")));
        this.save("models/block/ice_bouquet_side_alt1",
            object(
                "parent", "minecraft:block/template_fire_side_alt", "render_type", "cutout",
                "textures", object("fire", "bygone:block/ice_bouquet_1")));
        this.block("lime_sagaria", "minecraft:block/cross", object("cross", "bygone:block/sagaria_lime"));
        this.block("lit_cracked_megalith_block", "minecraft:block/cube_column",
            object(
                "end", "bygone:block/megalith_block_bottom", "side", "bygone:block/lit_cracked_megalith_block_side"));
        this.block("lit_cracked_megalith_block_horizontal", "minecraft:block/cube_column_horizontal",
            object(
                "end", "bygone:block/megalith_block_bottom", "side", "bygone:block/lit_cracked_megalith_block_side"));
        this.block("lithine_lamp", "minecraft:block/cube_all", object("all", "bygone:block/lithine_lamp_0"));
        this.save("models/block/litho",
            object("render_type", "minecraft:translucent", "textures", object("particle", "bygone:block/litho_still")));
        this.block("lithoplasmic_powder_side0", "bygone:block/lithoplasmic_powder_side",
            object("line", "bygone:block/lithoplasmic_powder_line0"));
        this.block("lithoplasmic_powder_side1", "bygone:block/lithoplasmic_powder_side",
            object("line", "bygone:block/lithoplasmic_powder_line1"));
        this.block("lithoplasmic_powder_side_alt0", "bygone:block/lithoplasmic_powder_side_alt",
            object("line", "bygone:block/lithoplasmic_powder_line0"));
        this.block("lithoplasmic_powder_side_alt1", "bygone:block/lithoplasmic_powder_side_alt",
            object("line", "bygone:block/lithoplasmic_powder_line1"));
        this.block("malachite_chiseled", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/malachite_chiseled_bottom", "side", "bygone:block/malachite_chiseled",
                "top", "bygone:block/malachite_chiseled_top"));
        this.block("malachite_pillar", "minecraft:block/cube_column",
            object("end", "bygone:block/malachite_pillar_top", "side", "bygone:block/malachite_pillar_side"));
        this.block("malachite_pillar_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/malachite_pillar_top", "side", "bygone:block/malachite_pillar_side"));
        this.block("megalith_block", "minecraft:block/cube_column",
            object("end", "bygone:block/megalith_block_bottom", "side", "bygone:block/megalith_block_side"));
        this.block("megalith_block_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/megalith_block_bottom", "side", "bygone:block/megalith_block_side"));
        this.block("megalith_face", "minecraft:block/orientable",
            object(
                "front", "bygone:block/megalith_face", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("megalith_lantern", "minecraft:block/orientable",
            object(
                "front", "bygone:block/megalith_lantern", "side", "bygone:block/megalith_block_side",
                "top", "bygone:block/megalith_block_top", "bottom", "bygone:block/megalith_block_bottom"));
        this.block("murkling_egg", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/murkling_egg_bottom", "side", "bygone:block/murkling_egg_side",
                "top", "bygone:block/murkling_egg_top"));
        this.block("orange_fungi_vines", "minecraft:block/cross",
            object("cross", "bygone:block/orange_fungi_vines_plant"));
        this.block("orange_fungi_vines_plant", "minecraft:block/cross",
            object("cross", "bygone:block/orange_fungi_vines"));
        this.block("orange_fungi_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/orange_fungi_fan"));
        this.block("pillar_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/pillar_coral_fan"));
        this.block("pink_fungi_vines", "minecraft:block/cross", object("cross", "bygone:block/pink_fungi_vines_plant"));
        this.block("pink_fungi_vines_plant", "minecraft:block/cross", object("cross", "bygone:block/pink_fungi_vines"));
        this.block("pink_fungi_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/pink_fungi_fan"));
        this.block("pink_sagaria", "minecraft:block/cross", object("cross", "bygone:block/sagaria_pink"));
        this.block("plaga_crop_stage0", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_0"));
        this.block("plaga_crop_stage1", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_1"));
        this.block("plaga_crop_stage2", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_1"));
        this.block("plaga_crop_stage3", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_2"));
        this.block("plaga_crop_stage4", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_2"));
        this.block("plaga_crop_stage5", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_3"));
        this.block("plaga_crop_stage6", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_3"));
        this.block("plaga_crop_stage7", "minecraft:block/cross", object("cross", "bygone:block/plaga_crop_stage_4"));
        this.block("plaga_wall", "minecraft:block/template_torch_wall", object("torch", "bygone:block/plaga"));
        this.block("pointed_amber_down_base", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_down_base"));
        this.block("pointed_amber_down_frustum", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_down_frustum"));
        this.block("pointed_amber_down_middle", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_down_middle"));
        this.block("pointed_amber_down_tip", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_down_tip"));
        this.block("pointed_amber_down_tip_merge", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_down_tip_merge"));
        this.block("pointed_amber_up_base", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_up_base"));
        this.block("pointed_amber_up_frustum", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_up_frustum"));
        this.block("pointed_amber_up_middle", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_up_middle"));
        this.block("pointed_amber_up_tip", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_up_tip"));
        this.block("pointed_amber_up_tip_merge", "bygone:block/pointed_amber",
            object("cross", "bygone:block/pointed_amber_up_tip_merge"));
        this.block("potted_chantrelle", "minecraft:block/flower_pot_cross",
            object("plant", "bygone:block/chantrelle_crop_stage_3"));
        this.block("potted_lime_sagaria", "minecraft:block/flower_pot_cross",
            object("plant", "bygone:block/sagaria_lime"));
        this.block("potted_montsechia", "minecraft:block/flower_pot_cross", object("plant", "bygone:block/montsechia"));
        this.block("potted_moon_blossom", "minecraft:block/flower_pot_cross",
            object("plant", "bygone:block/moon_blossom"));
        this.block("potted_pink_sagaria", "minecraft:block/flower_pot_cross",
            object("plant", "bygone:block/sagaria_pink"));
        this.block("potted_purple_sagaria", "minecraft:block/flower_pot_cross",
            object("plant", "bygone:block/sagaria_purple"));
        this.block("potted_rose", "minecraft:block/flower_pot_cross", object("plant", "bygone:block/rose"));
        this.block("potted_sagaria", "minecraft:block/flower_pot_cross", object("plant", "bygone:block/sagaria"));
        this.block("potted_yellow_sagaria", "minecraft:block/flower_pot_cross",
            object("plant", "bygone:block/sagaria_yellow"));
        this.block("prototaxite_stem", "minecraft:block/cube_column",
            object("end", "bygone:block/prototaxite_stem_top", "side", "bygone:block/prototaxite_stem"));
        this.block("prototaxite_stem_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/prototaxite_stem_top", "side", "bygone:block/prototaxite_stem"));
        this.block("purple_fungi_vines", "minecraft:block/cross",
            object("cross", "bygone:block/purple_fungi_vines_plant"));
        this.block("purple_fungi_vines_plant", "minecraft:block/cross",
            object("cross", "bygone:block/purple_fungi_vines"));
        this.block("purple_fungi_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/purple_fungi_fan"));
        this.block("purple_sagaria", "minecraft:block/cross", object("cross", "bygone:block/sagaria_purple"));
        this.block("rugosa_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/rugosa_coral_fan"));
        this.block("sable_button", "minecraft:block/button", object("texture", "bygone:block/sable_planks"));
        this.block("sable_button_inventory", "minecraft:block/button_inventory",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_button_pressed", "minecraft:block/button_pressed",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_gate", "minecraft:block/template_fence_gate",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_gate_open", "minecraft:block/template_fence_gate_open",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_gate_wall", "minecraft:block/template_fence_gate_wall",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_gate_wall_open", "minecraft:block/template_fence_gate_wall_open",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_inventory", "minecraft:block/fence_inventory",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_post", "minecraft:block/fence_post", object("texture", "bygone:block/sable_planks"));
        this.block("sable_fence_side", "minecraft:block/fence_side", object("texture", "bygone:block/sable_planks"));
        this.save("models/block/sable_hanging_sign",
            object("textures", object("particle", "bygone:block/stripped_sable_log")));
        this.block("sable_log", "minecraft:block/cube_column",
            object("end", "bygone:block/sable_log_top", "side", "bygone:block/sable_log"));
        this.block("sable_log_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/sable_log_top", "side", "bygone:block/sable_log"));
        this.block("sable_moss_block", "minecraft:block/cube_all", object("all", "bygone:block/sable_moss"));
        this.block("sable_moss_carpet", "minecraft:block/carpet", object("wool", "bygone:block/sable_moss"));
        this.block("sable_nut_block", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/sable_nut_block_bottom", "side", "bygone:block/sable_nut_block_side",
                "top", "bygone:block/sable_nut_block_top"));
        this.block("sable_pressure_plate", "minecraft:block/pressure_plate_up",
            object("texture", "bygone:block/sable_planks"));
        this.block("sable_pressure_plate_down", "minecraft:block/pressure_plate_down",
            object("texture", "bygone:block/sable_planks"));
        this.save("models/block/sable_sign", object("textures", object("particle", "bygone:block/sable_planks")));
        this.block("sable_trapdoor_bottom", "minecraft:block/template_trapdoor_bottom",
            object("texture", "bygone:block/sable_trapdoor"));
        this.block("sable_trapdoor_open", "minecraft:block/template_trapdoor_open",
            object("texture", "bygone:block/sable_trapdoor"));
        this.block("sable_trapdoor_top", "minecraft:block/template_trapdoor_top",
            object("texture", "bygone:block/sable_trapdoor"));
        this.block("sable_wood", "minecraft:block/cube_column",
            object("end", "bygone:block/sable_log", "side", "bygone:block/sable_log"));
        this.save("models/block/seaglass_block",
            object(
                "parent", "block/cube_all", "render_type", "translucent",
                "textures", object("all", "bygone:block/seaglass_block")));
        this.block("seaglass_pane_noside", "minecraft:block/template_glass_pane_noside",
            object("pane", "bygone:block/seaglass_block"));
        this.block("seaglass_pane_noside_alt", "minecraft:block/template_glass_pane_noside_alt",
            object("pane", "bygone:block/seaglass_block"));
        this.block("seaglass_pane_post", "minecraft:block/template_glass_pane_post",
            object("edge", "bygone:block/seaglass_pane_top", "pane", "bygone:block/seaglass_block"));
        this.block("seaglass_pane_side", "minecraft:block/template_glass_pane_side",
            object("edge", "bygone:block/seaglass_pane_top", "pane", "bygone:block/seaglass_block"));
        this.block("seaglass_pane_side_alt", "minecraft:block/template_glass_pane_side_alt",
            object("edge", "bygone:block/seaglass_pane_top", "pane", "bygone:block/seaglass_block"));
        this.block("shelf_mold_moss_block", "minecraft:block/cube_all",
            object("all", "bygone:block/shelf_mold_block_top"));
        this.block("shellstone_pillar", "minecraft:block/cube_column",
            object("end", "bygone:block/shellstone_pillar_top", "side", "bygone:block/shellstone_pillar_side"));
        this.block("shellstone_pillar_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/shellstone_pillar_top", "side", "bygone:block/shellstone_pillar_side"));
        this.save("models/block/smooth_seaglass",
            object(
                "parent", "block/cube_all", "render_type", "cutout_mipped",
                "textures", object("all", "bygone:block/seaglass_all")));
        this.save("models/block/smooth_seaglass_all",
            object(
                "parent", "block/cube_all", "render_type", "cutout_mipped",
                "textures", object("all", "bygone:block/seaglass_blank")));
        this.save("models/block/smooth_seaglass_down",
            object(
                "parent", "block/cube", "render_type", "cutout_mipped",
                "textures", object(
                    "particle", "bygone:block/seaglass_all", "down", "bygone:block/seaglass_blank",
                    "up", "bygone:block/seaglass_blank", "north", "bygone:block/seaglass_down",
                    "east", "bygone:block/seaglass_down", "south", "bygone:block/seaglass_down",
                    "west", "bygone:block/seaglass_down")));
        this.save("models/block/smooth_seaglass_left",
            object(
                "parent", "block/cube", "render_type", "cutout_mipped",
                "textures", object(
                    "particle", "bygone:block/seaglass_all", "down", "bygone:block/seaglass_left",
                    "up", "bygone:block/seaglass_left", "north", "bygone:block/seaglass_right",
                    "east", "bygone:block/seaglass_blank", "south", "bygone:block/seaglass_left",
                    "west", "bygone:block/seaglass_blank")));
        this.save("models/block/smooth_seaglass_right",
            object(
                "parent", "block/cube", "render_type", "cutout_mipped",
                "textures", object(
                    "particle", "bygone:block/seaglass_all", "down", "bygone:block/seaglass_right",
                    "up", "bygone:block/seaglass_right", "north", "bygone:block/seaglass_left",
                    "east", "bygone:block/seaglass_blank", "south", "bygone:block/seaglass_right",
                    "west", "bygone:block/seaglass_blank")));
        this.save("models/block/smooth_seaglass_up",
            object(
                "parent", "block/cube", "render_type", "cutout_mipped",
                "textures", object(
                    "particle", "bygone:block/seaglass_all", "down", "bygone:block/seaglass_blank",
                    "up", "bygone:block/seaglass_blank", "north", "bygone:block/seaglass_up",
                    "east", "bygone:block/seaglass_up", "south", "bygone:block/seaglass_up",
                    "west", "bygone:block/seaglass_up")));
        this.block("stripped_ancient_log", "minecraft:block/cube_column",
            object("end", "bygone:block/stripped_ancient_log_top", "side", "bygone:block/stripped_ancient_log"));
        this.block("stripped_ancient_log_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/stripped_ancient_log_top", "side", "bygone:block/stripped_ancient_log"));
        this.block("stripped_ancient_wood", "minecraft:block/cube_column",
            object("end", "bygone:block/stripped_ancient_log", "side", "bygone:block/stripped_ancient_log"));
        this.block("stripped_sable_log", "minecraft:block/cube_column",
            object("end", "bygone:block/stripped_sable_log_top", "side", "bygone:block/stripped_sable_log"));
        this.block("stripped_sable_log_horizontal", "minecraft:block/cube_column_horizontal",
            object("end", "bygone:block/stripped_sable_log_top", "side", "bygone:block/stripped_sable_log"));
        this.block("stripped_sable_wood", "minecraft:block/cube_column",
            object("end", "bygone:block/stripped_sable_log", "side", "bygone:block/stripped_sable_log"));
        this.block("suspicious_umber_0", "minecraft:block/cube_all",
            object("all", "bygone:block/suspicious_amber_sand_0"));
        this.block("suspicious_umber_1", "minecraft:block/cube_all",
            object("all", "bygone:block/suspicious_amber_sand_1"));
        this.block("suspicious_umber_2", "minecraft:block/cube_all",
            object("all", "bygone:block/suspicious_amber_sand_2"));
        this.block("suspicious_umber_3", "minecraft:block/cube_all",
            object("all", "bygone:block/suspicious_amber_sand_3"));
        this.block("tabulata_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/tabulata_coral_fan"));
        this.block("thamnopora_coral_wall_fan", "minecraft:block/coral_wall_fan",
            object("fan", "bygone:block/thamnopora_coral_fan"));
        this.block("umbral_soil_mossy", "minecraft:block/cube_bottom_top",
            object(
                "bottom", "bygone:block/umbral_soil", "particle", "bygone:block/umbral_soil",
                "side", "bygone:block/umbral_soil_grassy_side", "top", "bygone:block/sable_moss"));
        this.block("under_grass", "bygone:block/under_base", object("cross", "bygone:block/under_grass"));
        this.block("verdigris_scrap_block", "minecraft:block/cube_column",
            object("end", "bygone:block/verdigris_scrap_block_top", "side", "bygone:block/verdigris_scrap_block"));
        this.block("yellow_sagaria", "minecraft:block/cross", object("cross", "bygone:block/sagaria_yellow"));
    }

    private void customBlocks() {
        this.variants("amphora", "amphora", "black_amphora", "blue_amphora", "brown_amphora", "cyan_amphora",
                "gilded_amphora", "gray_amphora", "green_amphora", "light_blue_amphora", "light_gray_amphora",
                "lime_amphora", "magenta_amphora", "orange_amphora", "pink_amphora", "purple_amphora", "red_amphora",
                "white_amphora", "yellow_amphora");
        this.variants("dogu", "ancient_dogu", "painted_dogu", "shellstone_dogu");
        for (String color : List.of("beige", "mauve", "verdant")) {
            String name = "glow_gourd_" + color;
            JsonObject textures = object("0", BLOCK + name, "particle", BLOCK + name + "_particles");
            this.custom(name, "glow_gourd", textures);
            this.custom(name + "_stage_0", "glow_gourd_stage_0", textures);
            this.custom(name + "_stage_1", "glow_gourd_stage_1", textures);
            this.custom(name + "_stage_2", "glow_gourd", textures);
        }
        this.gumboPot();

        this.custom("alpha_mossy_claystone", "claystone",
            object(
                "particle", "bygone:block/claystone", "bottom", "bygone:block/claystone",
                "top", "bygone:block/alpha_moss_block", "side", "bygone:block/alpha_mossy_claystone_side",
                "overlay", "bygone:block/alpha_mossy_claystone_side"));
        this.custom("alpha_mossy_claystone_path", "claystone_path",
            object(
                "particle", "bygone:block/claystone", "bottom", "bygone:block/claystone",
                "top", "bygone:block/alpha_mossy_claystone_path_top",
                "side", "bygone:block/alpha_mossy_claystone_path_side",
                "overlay", "bygone:block/alpha_mossy_claystone_path_side"));
        this.custom("amber_clump", "amber_clump",
            object("particle", "bygone:block/amber_clump", "glow_lichen", "bygone:block/amber_clump"));
        this.custom("ancient_sprinkler", "ancient_sprinkler",
            object("1", "bygone:block/ancient_sprinkler", "particle", "bygone:block/alpha_moss_block"));
        this.custom("ancient_vines", "ancient_vines",
            object("particle", "bygone:block/ancient_vines", "vine", "bygone:block/ancient_vines"));
        this.custom("arcane_core", "arcane_core",
            object("all", "bygone:block/arcane_core", "particle", "bygone:block/arcane_core"));
        this.custom("big_beak_egg", "big_beak_egg", object("particle", "#north"));
        this.custom("blemish_vein", "blemish_vein",
            object("particle", "bygone:block/blemish_vein", "vein", "bygone:block/blemish_vein"));
        this.custom("blue_algae", "blue_algae",
            object("particle", "bygone:block/blue_algae", "texture", "bygone:block/blue_algae"));
        this.custom("broken_verdigris_cog", "ancient_vines",
            object("particle", "bygone:block/broken_verdigris_cog", "vine", "bygone:block/broken_verdigris_cog"));
        this.custom("bygone_portal_ew", "bygone_portal_ew",
            object("particle", "bygone:block/bygone_portal", "portal", "bygone:block/bygone_portal"));
        this.custom("bygone_portal_frame", "bygone_portal_frame",
            object(
                "particle", "bygone:block/bygone_portal_frame_side",
                "bottom", "bygone:block/bygone_portal_frame_bottom", "top", "bygone:block/bygone_portal_frame_top",
                "side", "bygone:block/bygone_portal_frame_side"));
        this.custom("bygone_portal_frame_filled", "bygone_portal_frame_filled",
            object(
                "particle", "bygone:block/bygone_portal_frame_side",
                "bottom", "bygone:block/bygone_portal_frame_bottom", "top", "bygone:block/bygone_portal_frame_top",
                "side", "bygone:block/bygone_portal_frame_side", "eye", "bygone:block/bygone_portal_arcane_eye"));
        this.custom("bygone_portal_frame_placeable", "bygone_portal_frame",
            object(
                "particle", "bygone:block/bygone_portal_frame_side",
                "bottom", "bygone:block/bygone_portal_frame_bottom",
                "top", "bygone:block/bygone_portal_frame_bottom", "side", "bygone:block/bygone_portal_frame_side"));
        this.custom("bygone_portal_ns", "bygone_portal_ns",
            object("particle", "bygone:block/bygone_portal", "portal", "bygone:block/bygone_portal"));
        this.custom("glow_gourd_dango", "glow_gourd_dango",
            object("0", "bygone:block/glow_gourd_dango", "particle", "bygone:block/glow_gourd_dango_particles"));
        this.custom("glow_gourd_dango_wall", "glow_gourd_dango_wall",
            object("0", "bygone:block/glow_gourd_dango", "particle", "bygone:block/glow_gourd_dango_particles"));
        this.custom("gourd_lantern", "gourd_lantern",
            object(
                "0", "bygone:block/gourd_lantern", "1", "bygone:block/gourd_lantern",
                "particle", "bygone:block/gourd_lantern"));
        this.custom("gourd_lantern_hanging", "gourd_lantern_hanging",
            object(
                "0", "bygone:block/gourd_lantern", "1", "bygone:block/gourd_lantern",
                "particle", "bygone:block/gourd_lantern"));
        this.custom("grassy_claystone", "claystone",
            object(
                "particle", "bygone:block/claystone", "bottom", "bygone:block/claystone",
                "top", "bygone:block/grassy_claystone_top", "side", "bygone:block/grassy_claystone_side",
                "overlay", "bygone:block/grassy_claystone_side"));
        this.custom("lithoplasmic_powder_dot", "lithoplasmic_powder_dot",
            object(
                "particle", "bygone:block/lithoplasmic_powder_dot", "line", "bygone:block/lithoplasmic_powder_dot",
                "overlay", "bygone:block/lithoplasmic_powder_overlay"));
        this.custom("lithoplasmic_powder_side", "lithoplasmic_powder_side",
            object(
                "particle", "bygone:block/lithoplasmic_powder_dot",
                "overlay", "bygone:block/lithoplasmic_powder_overlay"));
        this.custom("lithoplasmic_powder_side_alt", "lithoplasmic_powder_side_alt",
            object(
                "particle", "bygone:block/lithoplasmic_powder_dot",
                "overlay", "bygone:block/lithoplasmic_powder_overlay"));
        this.custom("lithoplasmic_powder_up", "lithoplasmic_powder_up",
            object(
                "particle", "bygone:block/lithoplasmic_powder_dot", "line", "bygone:block/lithoplasmic_powder_line0",
                "overlay", "bygone:block/lithoplasmic_powder_overlay"));
        this.custom("megalith_totem", "megalith_totem",
            object("0", "bygone:block/megalith_totem", "particle", "bygone:block/megalith_totem"));
        this.custom("mossy_claystone", "claystone",
            object(
                "particle", "bygone:block/claystone", "bottom", "bygone:block/claystone",
                "top", "minecraft:block/moss_block", "side", "bygone:block/mossy_claystone_side",
                "overlay", "bygone:block/mossy_claystone_side"));
        this.custom("mossy_claystone_path", "claystone_path",
            object(
                "particle", "bygone:block/claystone", "bottom", "bygone:block/claystone",
                "top", "bygone:block/mossy_claystone_path_top", "side", "bygone:block/mossy_claystone_path_side",
                "overlay", "bygone:block/mossy_claystone_path_side"));
        this.custom("plaga_side", "plaga_side",
            object("plaga_side", "bygone:block/plaga_side", "particle", "bygone:block/plaga_side"));
        this.custom("pointed_amber", "pointed_amber", object("particle", "#cross"));
        this.custom("primordial_urchin", "primordial_urchin",
            object("0", "bygone:block/primordial_urchin", "particle", "bygone:block/primordial_urchin_particles"));
        this.custom("primordial_urchin_active", "primordial_urchin_active",
            object(
                "0", "bygone:block/primordial_urchin_active", "particle", "bygone:block/primordial_urchin_particles"));
        this.custom("primordial_vent", "primordial_vent",
            object("0", "bygone:block/primordial_vent", "particle", "bygone:block/primordial_ventstone"));
        this.custom("pristine_verdigris_cog", "ancient_vines",
            object("particle", "bygone:block/pristine_verdigris_cog", "vine", "bygone:block/pristine_verdigris_cog"));
        this.custom("rafflesia", "rafflesia",
            object("1", "bygone:block/rafflesia", "particle", "bygone:block/rafflesia"));
        this.custom("ramshackled_verdigris_cog", "ancient_vines",
            object(
                "particle", "bygone:block/ramshackled_verdigris_cog",
                "vine", "bygone:block/ramshackled_verdigris_cog"));
        this.custom("sable_nut_0", "sable_nut_0",
            object("0", "bygone:block/sable_nut_0", "particle", "bygone:block/sable_nut_0"));
        this.custom("sable_nut_1", "sable_nut_1",
            object("0", "bygone:block/sable_nut_1", "particle", "bygone:block/sable_nut_1"));
        this.custom("sable_nut_2", "sable_nut_2",
            object("0", "bygone:block/sable_nut_2", "particle", "bygone:block/sable_nut_2"));
        this.custom("sable_nut_3", "sable_nut_3",
            object("0", "bygone:block/sable_nut_3", "particle", "bygone:block/sable_nut_3"));
        this.custom("shelf_mold_block", "claystone",
            object(
                "particle", "bygone:block/bystone", "bottom", "bygone:block/bystone",
                "top", "bygone:block/shelf_mold_block_top", "side", "bygone:block/shelf_mold_block_side",
                "overlay", "bygone:block/shelf_mold_block_side"));
        this.custom("shelf_mycelium", "claystone",
            object(
                "particle", "bygone:block/bystone", "bottom", "bygone:block/bystone",
                "top", "bygone:block/shelf_mycelium", "side", "bygone:block/shelf_mycelium_side",
                "overlay", "bygone:block/shelf_mycelium_side"));
        this.custom("tarnished_verdigris_cog", "ancient_vines",
            object("particle", "bygone:block/tarnished_verdigris_cog", "vine", "bygone:block/tarnished_verdigris_cog"));
        this.custom("under_base", "under_base", object("particle", "#cross"));
    }

    private void items() {
        this.blockItems("alpha_moss_block", "alpha_moss_carpet", "alpha_mossy_claystone", "alpha_mossy_claystone_path",
                "amber", "amber_bricks", "amber_sand", "amber_sandstone", "amber_sandstone_slab",
                "amber_sandstone_stairs", "amberstone", "ancient_fence_gate", "ancient_leaves", "ancient_log",
                "ancient_planks", "ancient_pressure_plate", "ancient_roots", "ancient_slab", "ancient_sprinkler",
                "ancient_stairs", "ancient_wood", "angry_megalith_face", "angry_megalith_lantern", "bale_block",
                "blemish", "blemish_catalyst", "bygone_portal_frame", "bygone_portal_frame_block",
                "bygone_portal_frame_placeable", "byslate", "byslate_coal_ore", "byslate_copper_ore", "byslate_gold_ore",
                "byslate_iron_ore", "bystone", "bystone_coal_ore", "bystone_copper_ore", "bystone_gold_ore",
                "bystone_iron_ore", "cave_vines", "cave_vines_plant", "chiseled_amber_sandstone",
                "chiseled_plasmic_byslate_bricks", "chiseled_polished_byslate", "chiseled_polished_bystone",
                "chiseled_shellstone_bricks", "chiseled_terraclaystone", "claystone", "claystone_bricks",
                "claystone_bricks_slab", "claystone_bricks_stairs", "claystone_farmland", "cloud", "coarse_claystone",
                "cobbled_amber", "cobbled_amberstone", "cobbled_byslate", "cobbled_byslate_slab",
                "cobbled_byslate_stairs", "cobbled_bystone", "cobbled_bystone_slab", "cobbled_bystone_stairs",
                "cobbled_seaglass", "cracked_megalith_block", "cracked_plasmic_byslate_bricks",
                "cracked_shellstone_bricks", "cryptic_megalith_face", "cryptic_megalith_lantern", "cut_amber_sandstone",
                "cut_amber_sandstone_slab", "dead_pillar_coral_block", "dead_pillar_coral_wall_fan",
                "dead_rugosa_coral_block", "dead_rugosa_coral_wall_fan", "dead_tabulata_coral_block",
                "dead_tabulata_coral_wall_fan", "dead_thamnopora_coral_block", "dead_thamnopora_coral_wall_fan",
                "embedded_chiseled_terraclaystone", "embedded_terraclaystone", "embedded_terraclaystone_bricks",
                "glow_gourd_beige", "glow_gourd_mauve", "glow_gourd_verdant", "glow_gravel", "glowing_amber",
                "glowing_cracked_plasmic_byslate_bricks", "glowing_plasmic_byslate_bricks",
                "glowing_plasmic_byslate_bricks_slab", "glowing_plasmic_byslate_bricks_stairs", "haunted_ground",
                "hollow_megalith_face", "hollow_megalith_lantern", "lit_cracked_megalith_block", "lithine_lamp",
                "lithine_ore", "lithoplasmic_powder_block", "malachite", "malachite_chiseled", "malachite_pillar",
                "malachite_slab", "malachite_stairs", "malachite_tile", "malachite_tile_slab", "malachite_tile_stairs",
                "megalith_block", "megalith_face", "megalith_lantern", "mossy_claystone", "mossy_claystone_path",
                "murkling_egg", "orange_fungal_bricks", "orange_fungal_slab", "orange_fungal_stairs",
                "orange_mushroom_block", "pillar_coral_block", "pillar_coral_wall_fan", "pink_fungal_bricks",
                "pink_fungal_slab", "pink_fungal_stairs", "pink_mushroom_block", "plasmic_byslate",
                "plasmic_byslate_bricks", "plasmic_byslate_bricks_slab", "plasmic_byslate_bricks_stairs",
                "plasmic_byslate_slab", "plasmic_byslate_stairs", "plasmic_lithine_ore", "polished_byslate",
                "polished_byslate_bricks", "polished_byslate_bricks_slab", "polished_byslate_bricks_stairs",
                "polished_byslate_shingles", "polished_byslate_slab", "polished_byslate_stairs", "polished_bystone",
                "polished_bystone_bricks", "polished_bystone_bricks_slab", "polished_bystone_bricks_stairs",
                "polished_bystone_shingles", "polished_bystone_slab", "polished_bystone_stairs", "potted_chantrelle",
                "potted_montsechia", "potted_moon_blossom", "potted_rose", "potted_sagaria", "primordial_vent",
                "primordial_ventstone", "prototaxite_stem", "purple_fungal_bricks", "purple_fungal_slab",
                "purple_fungal_stairs", "purple_mushroom_block", "rafflesia", "rugosa_coral_block",
                "rugosa_coral_wall_fan", "sable_fence_gate", "sable_leaves", "sable_log", "sable_moss_block",
                "sable_moss_carpet", "sable_mossy_byslate", "sable_mossy_byslate_slab", "sable_mossy_byslate_stairs",
                "sable_nut_block", "sable_planks", "sable_pressure_plate", "sable_slab", "sable_stairs", "sable_wood",
                "seaglass_block", "shelf_mold_block", "shelf_mold_moss_block", "shelf_mycelium", "shellsand",
                "shellstone", "shellstone_bricks", "shellstone_bricks_slab", "shellstone_bricks_stairs",
                "shellstone_pillar", "shellstone_slab", "shellstone_stairs", "smooth_amber_sandstone",
                "smooth_amber_sandstone_slab", "smooth_amber_sandstone_stairs", "smooth_seaglass", "stripped_ancient_log",
                "stripped_ancient_wood", "stripped_sable_log", "stripped_sable_wood", "tabulata_coral_block",
                "tabulata_coral_wall_fan", "terraclaystone", "terraclaystone_bricks", "terraclaystone_bricks_slab",
                "terraclaystone_bricks_stairs", "terraclaystone_slab", "terraclaystone_stairs", "thamnopora_coral_block",
                "thamnopora_coral_wall_fan", "umbral_soil", "verdigris_block", "verdigris_scrap_block", "wriggling_soil");
        this.inventoryItems("amber_sandstone_wall", "ancient_button", "ancient_fence", "claystone_bricks_wall",
                "cobbled_byslate_wall", "cobbled_bystone_wall", "glowing_plasmic_byslate_bricks_wall",
                "malachite_tile_wall", "malachite_wall", "orange_fungal_wall", "pink_fungal_wall",
                "plasmic_byslate_bricks_wall", "plasmic_byslate_wall", "polished_byslate_bricks_wall",
                "polished_byslate_wall", "polished_bystone_bricks_wall", "polished_bystone_wall", "purple_fungal_wall",
                "sable_button", "sable_fence", "sable_mossy_byslate_wall", "shellstone_bricks_wall", "shellstone_wall",
                "terraclaystone_bricks_wall", "terraclaystone_wall");
        this.spawnEggs("amoeba_spawn_egg", "aquifawn_spawn_egg", "big_beak_spawn_egg", "coelacanth_spawn_egg",
                "copperbug_spawn_egg", "fungal_parent_spawn_egg", "geist_spawn_egg", "haunt_spawn_egg", "lithy_spawn_egg",
                "mooboo_spawn_egg", "mourn_spawn_egg", "murkling_spawn_egg", "nectaur_spawn_egg", "pesky_spawn_egg",
                "pest_spawn_egg", "primordial_fish_spawn_egg", "reaver_spawn_egg", "sabeast_spawn_egg", "scare_spawn_egg",
                "scuttle_spawn_egg", "skipper_spawn_egg", "trilobite_spawn_egg", "wallow_spawn_egg",
                "whiskbill_spawn_egg", "whisper_spawn_egg", "wisp_spawn_egg", "wraith_spawn_egg");
        this.flatItems("amaranth_grain", "amaranth_loaf", "amaranth_seeds", "amoeba_gel", "ancient_boat",
                "ancient_chest_boat", "ancient_door", "ancient_hanging_sign", "ancient_sign", "arcane_core",
                "arcane_mechanism", "beak_pottery_sherd", "belladonna", "big_beak_egg", "breath_pod", "bucket_o_amoeba",
                "bucket_o_baitworms", "bucket_o_trilobite", "carapace_greaves", "chantrelle", "chantrelle_spores",
                "coelacanth", "coelacanth_bucket", "coleus", "cooked_coelacanth", "cooked_poultry",
                "cooked_primordial_fish", "copper_nugget", "crushed_seaglass", "diamond_beak_armor", "exotic_arrow",
                "exotic_plumage", "glow_chitin", "glow_gourd_beige_seeds", "glow_gourd_beige_slice", "glow_gourd_dango",
                "glow_gourd_mauve_seeds", "glow_gourd_mauve_slice", "glow_gourd_seeds", "glow_gourd_soup",
                "glow_gourd_verdant_seeds", "glow_gourd_verdant_slice", "gold_beak_armor", "gumbo_bottle", "gumbo_bowl",
                "ice_charge", "iron_beak_armor", "litho_bucket", "lithoplasm", "lithoplasm_arrow", "lithoplasmic_powder",
                "malachite_door", "murky_pottery_sherd", "music_disc_shuffle", "music_disc_under", "nectaur_petal",
                "plaga", "plaga_seeds", "poultry", "primordial_fish", "primordial_fish_bucket", "roasted_sable_nut",
                "sable_door", "sable_hanging_sign", "sable_nut", "sable_sign", "scale", "scale_boots", "scale_chestplate",
                "scale_helmet", "scale_leggings", "scuttle_spike", "seaglass_prism", "speed_wheat", "verdigris_ingot",
                "verdigris_scrap", "verdigris_spurs", "whirliweed_bundle");
        this.glowingConcrete("black", "blue", "brown", "cyan", "gray", "green", "light_blue", "light_gray", "lime",
                "magenta", "orange", "pink", "purple", "red", "white", "yellow");
        this.clock();
        this.instrument("echo_gong");
        this.instrument("malicious_war_horn");
        this.save("models/item/amber_clump",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/amber_clump")));
        this.save("models/item/amoeba_gel_on_a_stick",
            object(
                "parent", "minecraft:item/handheld_rod",
                "textures", object("layer0", "bygone:item/amoeba_gel_on_a_stick")));
        this.save("models/item/ancient_dogu",
            object("parent", "bygone:block/ancient_dogu", "textures", object("particle", "bygone:block/ancient_dogu")));
        this.save("models/item/ancient_hook",
            object(
                "parent", "item/handheld_rod", "textures", object("layer0", "bygone:item/ancient_hook"),
                "overrides", array(object("predicate", object("bygone:cast", 1), "model", "bygone:item/ancient_hook_cast"))));
        this.save("models/item/ancient_hook_cast",
            object(
                "parent", "bygone:item/ancient_hook", "textures", object("layer0", "bygone:item/ancient_hook_cast")));
        this.save("models/item/ancient_sapling",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/ancient_sapling")));
        this.save("models/item/ancient_trapdoor", object("parent", "bygone:block/ancient_trapdoor_bottom"));
        this.save("models/item/ancient_vines",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/ancient_vines")));
        this.save("models/item/big_whirliweed",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/big_whirliweed_top")));
        this.save("models/item/blemish_vein",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/blemish_vein")));
        this.save("models/item/blue_algae",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/blue_algae")));
        this.save("models/item/breath_pod_plant",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:item/breath_pod")));
        this.save("models/item/broken_verdigris_cog",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/broken_verdigris_cog")));
        this.save("models/item/charnia",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/charnia_top")));
        this.save("models/item/creosote",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/creosote")));
        this.save("models/item/creosote_sprouts",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/creosote_sprouts")));
        this.save("models/item/crinoid",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/crinoid")));
        this.save("models/item/dead_pillar_coral",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/dead_pillar_coral")));
        this.save("models/item/dead_pillar_coral_fan",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/dead_pillar_coral_fan")));
        this.save("models/item/dead_rugosa_coral",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/dead_rugosa_coral")));
        this.save("models/item/dead_rugosa_coral_fan",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/dead_rugosa_coral_fan")));
        this.save("models/item/dead_tabulata_coral",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/dead_tabulata_coral")));
        this.save("models/item/dead_tabulata_coral_fan",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/dead_tabulata_coral_fan")));
        this.save("models/item/dead_thamnopora_coral",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/dead_thamnopora_coral")));
        this.save("models/item/dead_thamnopora_coral_fan",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/dead_thamnopora_coral_fan")));
        this.save("models/item/eelgrass",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/eelgrass_top")));
        this.save("models/item/gear_bag",
            object(
                "parent", "item/generated", "textures", object("layer0", "bygone:item/gear_bag_open"),
                "overrides", array(object("predicate", object("bygone:filled", 1e-07), "model", "bygone:item/gear_bag_filled"))));
        this.save("models/item/gear_bag_filled",
            object("parent", "bygone:item/gear_bag", "textures", object("layer0", "bygone:item/gear_bag_closed")));
        this.save("models/item/gourd_vine",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/gourd_vine")));
        this.save("models/item/gumbo_pot", object("parent", "bygone:block/gumbo_pot_empty"));
        this.save("models/item/handheld_rod",
            object(
                "parent", "item/handheld",
                "display", object(
                    "thirdperson_righthand", object(
                        "rotation", array(0, 90, 55), "translation", array(0, 4.0, 2.5),
                        "scale", array(0.85, 0.85, 0.85)),
                    "thirdperson_lefthand", object(
                        "rotation", array(0, -90, -55), "translation", array(0, 4.0, 2.5),
                        "scale", array(0.85, 0.85, 0.85)),
                    "firstperson_righthand", object(
                        "rotation", array(0, 90, 25), "translation", array(0, 1.6, 0.8),
                        "scale", array(0.68, 0.68, 0.68)),
                    "firstperson_lefthand", object(
                        "rotation", array(0, -90, -25), "translation", array(0, 1.6, 0.8),
                        "scale", array(0.68, 0.68, 0.68)))));
        this.save("models/item/ice_bouquet",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:item/ice_charge")));
        this.save("models/item/lime_sagaria",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sagaria_lime")));
        this.save("models/item/megalith_totem",
            object(
                "parent", "bygone:block/megalith_totem",
                "textures", object("particle", "bygone:block/megalith_totem")));
        this.save("models/item/montsechia",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/montsechia")));
        this.save("models/item/moon_blossom",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/moon_blossom")));
        this.save("models/item/orange_fungi_fan",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/orange_fungi_fan")));
        this.save("models/item/orange_fungi_vines",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/orange_fungi_vines")));
        this.save("models/item/orange_fungi_vines_plant",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/orange_fungi_vines")));
        this.save("models/item/painted_dogu",
            object("parent", "bygone:block/painted_dogu", "textures", object("particle", "bygone:block/painted_dogu")));
        this.save("models/item/pillar_coral",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/pillar_coral")));
        this.save("models/item/pillar_coral_fan",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/pillar_coral_fan")));
        this.save("models/item/pink_fungi_fan",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/pink_fungi_fan")));
        this.save("models/item/pink_fungi_vines",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/pink_fungi_vines")));
        this.save("models/item/pink_fungi_vines_plant",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/pink_fungi_vines")));
        this.save("models/item/pink_sagaria",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sagaria_pink")));
        this.save("models/item/plasmilk_bucket",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:item/ectoplasm_bucket")));
        this.save("models/item/pointed_amber",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:item/pointed_amber"),
                "display", object(
                    "thirdperson_righthand", object(
                        "rotation", array(0, 100, 0), "translation", array(-1, -1, 0), "scale", array(0.9, 0.9, 0.9)),
                    "firstperson_righthand", object(
                        "rotation", array(0, 100, 0), "translation", array(0, -2, 0), "scale", array(0.9, 0.9, 0.9)))));
        this.save("models/item/primordial_urchin",
            object(
                "parent", "bygone:block/primordial_urchin",
                "textures", object("particle", "bygone:block/primordial_urchin")));
        this.save("models/item/pristine_verdigris_cog",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/pristine_verdigris_cog")));
        this.save("models/item/purple_fungi_fan",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/purple_fungi_fan")));
        this.save("models/item/purple_fungi_vines",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/purple_fungi_vines")));
        this.save("models/item/purple_fungi_vines_plant",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/purple_fungi_vines")));
        this.save("models/item/purple_sagaria",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sagaria_purple")));
        this.save("models/item/ramshackled_verdigris_cog",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/ramshackled_verdigris_cog")));
        this.save("models/item/rose",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/rose")));
        this.save("models/item/rugosa_coral",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/rugosa_coral")));
        this.save("models/item/rugosa_coral_fan",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/rugosa_coral_fan")));
        this.save("models/item/sable_branch",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/sable_branch_plant")));
        this.save("models/item/sable_grass",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sable_grass_plant")));
        this.save("models/item/sable_sapling",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sable_sapling")));
        this.save("models/item/sable_trapdoor", object("parent", "bygone:block/sable_trapdoor_bottom"));
        this.save("models/item/sablossom",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sablossom")));
        this.save("models/item/sagaria",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sagaria")));
        this.save("models/item/seaglass_pane",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/seaglass_block")));
        this.save("models/item/shelf_fungus",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/shelf_fungus")));
        this.save("models/item/shelf_mold",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/shelf_mold_top")));
        this.save("models/item/shelf_mold_sprouts",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/shelf_mold_sprouts")));
        this.save("models/item/shelf_roots",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/shelf_roots")));
        this.save("models/item/shelf_sprouts",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/shelf_sprouts")));
        this.save("models/item/shellstone_dogu",
            object(
                "parent", "bygone:block/shellstone_dogu",
                "textures", object("particle", "bygone:block/shellstone_dogu")));
        this.save("models/item/suspicious_claystone", object("parent", "bygone:block/suspicious_claystone_0"));
        this.save("models/item/suspicious_shellsand", object("parent", "bygone:block/suspicious_shellsand_0"));
        this.save("models/item/suspicious_umber", object("parent", "bygone:block/suspicious_amber_sand_0"));
        this.save("models/item/tabulata_coral",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/tabulata_coral")));
        this.save("models/item/tabulata_coral_fan",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/tabulata_coral_fan")));
        this.save("models/item/tall_umbral_grass",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/tall_umbral_grass_top")));
        this.save("models/item/tarnished_verdigris_cog",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/tarnished_verdigris_cog")));
        this.save("models/item/thamnopora_coral",
            object(
                "parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/thamnopora_coral")));
        this.save("models/item/thamnopora_coral_fan",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/thamnopora_coral_fan")));
        this.save("models/item/thorny_sable_branch",
            object(
                "parent", "minecraft:item/generated",
                "textures", object("layer0", "bygone:block/thorny_sable_branch_plant")));
        this.save("models/item/umbral_grass",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/umbral_grass")));
        this.save("models/item/under_grass",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/under_grass")));
        this.save("models/item/verdigris_blade",
            object(
                "parent", "minecraft:item/handheld", "textures", object("layer0", "bygone:item/verdigris_blade"),
                "overrides", array(
                    object("predicate", object("bygone:blocking", 0), "model", "bygone:item/verdigris_blade"),
                    object("predicate", object("bygone:blocking", 1), "model", "bygone:item/verdigris_blade_blocking"))));
        this.save("models/item/verdigris_blade_blocking",
            object(
                "parent", "bygone:item/verdigris_blade", "textures", object("layer0", "bygone:item/verdigris_blade"),
                "display", object(
                    "thirdperson_righthand", object(
                        "rotation", array(0, -90, 55), "translation", array(0, 4.0, 0.5),
                        "scale", array(0.85, 0.85, 0.85)),
                    "thirdperson_lefthand", object(
                        "rotation", array(0, 90, -55), "translation", array(0, 4.0, 0.5),
                        "scale", array(0.85, 0.85, 0.85)),
                    "firstperson_righthand", object(
                        "rotation", array(0, 0, 90), "translation", array(-1.13, 3.2, 1.13),
                        "scale", array(0.68, 0.68, 0.68)),
                    "firstperson_lefthand", object(
                        "rotation", array(0, 90, -25), "translation", array(1.13, 3.2, 1.13),
                        "scale", array(0.68, 0.68, 0.68)))));
        this.save("models/item/verdigris_bow",
            object(
                "parent", "item/generated", "textures", object("layer0", "bygone:item/verdigris_bow"),
                "display", object(
                    "thirdperson_righthand", object(
                        "rotation", array(-80, 260, -40), "translation", array(-1, -2, 2.5),
                        "scale", array(0.9, 0.9, 0.9)),
                    "thirdperson_lefthand", object(
                        "rotation", array(-80, -280, 40), "translation", array(-1, -2, 2.5),
                        "scale", array(0.9, 0.9, 0.9)),
                    "firstperson_righthand", object(
                        "rotation", array(0, -90, 25), "translation", array(1.13, 3.2, 1.13),
                        "scale", array(0.68, 0.68, 0.68)),
                    "firstperson_lefthand", object(
                        "rotation", array(0, 90, -25), "translation", array(1.13, 3.2, 1.13),
                        "scale", array(0.68, 0.68, 0.68)))));
        this.save("models/item/verdigris_bow_charging_0",
            object(
                "parent", "bygone:item/verdigris_bow",
                "textures", object("layer0", "bygone:item/verdigris_bow_charging_0")));
        this.save("models/item/verdigris_bow_charging_1",
            object(
                "parent", "bygone:item/verdigris_bow",
                "textures", object("layer0", "bygone:item/verdigris_bow_charging_1")));
        this.save("models/item/verdigris_bow_charging_2",
            object(
                "parent", "bygone:item/verdigris_bow",
                "textures", object("layer0", "bygone:item/verdigris_bow_charging_2")));
        this.save("models/item/whirliweed",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/whirliweed")));
        this.save("models/item/yellow_sagaria",
            object("parent", "minecraft:item/generated", "textures", object("layer0", "bygone:block/sagaria_yellow")));
    }

    private void block(String name, String parent, JsonObject textures) {
        this.save("models/block/" + name, object("parent", parent, "textures", textures));
    }

    private void textured(String parent, String slot, String... names) {
        for (String name : names) this.block(name, "minecraft:block/" + parent, object(slot, BLOCK + name));
    }

    private static JsonObject sides(String texture) {
        return object("bottom", BLOCK + texture, "side", BLOCK + texture, "top", BLOCK + texture);
    }

    private void slab(String name, String texture) {
        this.slab(name, sides(texture));
    }

    private void slab(String name, JsonObject textures) {
        this.block(name, "minecraft:block/slab", textures);
        this.block(name + "_top", "minecraft:block/slab_top", textures);
    }

    private void stairs(String name, String texture) {
        this.stairs(name, sides(texture));
    }

    private void stairs(String name, JsonObject textures) {
        this.block(name, "minecraft:block/stairs", textures);
        this.block(name + "_inner", "minecraft:block/inner_stairs", textures);
        this.block(name + "_outer", "minecraft:block/outer_stairs", textures);
    }

    private void wall(String name, String texture) {
        JsonObject textures = object("wall", BLOCK + texture);
        this.block(name + "_inventory", "minecraft:block/wall_inventory", textures);
        for (String part : List.of("post", "side", "side_tall")) {
            this.block(name + "_" + part, "minecraft:block/template_wall_" + part, textures);
        }
    }

    private void door(String name) {
        JsonObject textures = object("bottom", BLOCK + name + "_bottom", "top", BLOCK + name + "_top");
        for (String part : List.of("bottom_left", "bottom_right", "top_left", "top_right")) {
            this.block(name + "_" + part, "minecraft:block/door_" + part, textures);
            this.block(name + "_" + part + "_open", "minecraft:block/door_" + part + "_open", textures);
        }
    }

    private JsonObject geometry(String template) {
        return this.templates.computeIfAbsent(template, name ->
                JsonParser.parseString(input("models/" + name + ".json")).getAsJsonObject()).deepCopy();
    }

    private void custom(String name, String template, JsonObject textures) {
        JsonObject model = this.geometry(template);
        model.add("textures", textures);
        this.save("models/block/" + name, model);
    }

    private void variants(String template, String... names) {
        for (String name : names) {
            this.custom(name, template, object("0", BLOCK + name, "particle", BLOCK + name));
            if (template.equals("amphora")) {
                this.save("models/item/" + name, object("parent", BLOCK + name, "display", object("gui", object(
                        "rotation", array(30, 45, 0), "translation", array(0, -3, 0), "scale", array(0.575, 0.575, 0.575)))));
            }
        }
    }

    private void gumboPot() {
        JsonObject textures = object(
                "particle", "bygone:block/gumbo_pot_side", "top", "bygone:block/gumbo_pot_top",
                "bottom", "bygone:block/gumbo_pot_bottom", "side", "bygone:block/gumbo_pot_side",
                "inside", "bygone:block/gumbo_pot_inner");
        this.custom("gumbo_pot_empty", "gumbo_pot", textures.deepCopy());
        textures.addProperty("content", BLOCK + "gumbo_pot_content");

        int[] heights = {5, 7, 8, 10, 11, 12, 14, 15};
        for (int i = 0; i < heights.length; i++) {
            JsonObject model = this.geometry("gumbo_pot");
            model.add("textures", textures);
            model.getAsJsonArray("elements").add(object("from", array(2, 4, 2), "to", array(14, heights[i], 14),
                    "faces", object("up", object("texture", "#content", "tintindex", 0))));
            String level = i == heights.length - 1 ? "full" : "level" + (i + 1);
            this.save("models/block/gumbo_pot_" + level, model);
        }
    }

    private void blockItems(String... names) {
        for (String name : names) this.save("models/item/" + name, object("parent", BLOCK + name));
    }

    private void inventoryItems(String... names) {
        for (String name : names) this.save("models/item/" + name, object("parent", BLOCK + name + "_inventory"));
    }

    private void glowingConcrete(String... colors) {
        for (String color : colors) {
            for (String suffix : List.of("concrete", "concrete_powder")) {
                this.save("models/item/" + color + "_glow_" + suffix,
                        object("parent", "minecraft:block/" + color + "_" + suffix));
            }
        }
    }

    private void spawnEggs(String... names) {
        for (String name : names) this.save("models/item/" + name, object("parent", "minecraft:item/template_spawn_egg"));
    }

    private void flatItems(String... names) {
        for (String name : names) this.save("models/item/" + name, item("minecraft:item/generated", name));
    }

    private static JsonObject item(String parent, String texture) {
        return object("parent", parent, "textures", object("layer0", "bygone:item/" + texture));
    }

    private static JsonObject override(String predicate, Number value, String model) {
        return object("predicate", object(predicate, value), "model", "bygone:item/" + model);
    }

    private void clock() {
        JsonObject clock = item("item/generated", "lithometer/0");
        JsonArray overrides = array(override("bygone:haunting_time", 0.0, "haunting_clock"));
        for (int i = 1; i < 16; i++) {
            this.save("models/item/haunting_clock/" + i, item("item/generated", "lithometer/" + i));
            overrides.add(override("bygone:haunting_time", (i - 0.5) / 16, "haunting_clock/" + i));
        }
        overrides.add(override("bygone:haunting_time", 0.96875, "haunting_clock"));
        clock.add("overrides", overrides);
        this.save("models/item/haunting_clock", clock);
    }

    private void instrument(String name) {
        JsonObject base = item("minecraft:item/generated", name);
        base.add("display", object(
                "thirdperson_righthand", object("rotation", array(0, 180, 0), "translation", array(0, 3, 1), "scale", array(0.55, 0.55, 0.55)),
                "thirdperson_lefthand", object("rotation", array(0, 0, 0), "translation", array(0, 3, 1), "scale", array(0.55, 0.55, 0.55)),
                "firstperson_righthand", object(
                    "rotation", array(0, -90, 25), "translation", array(1.13, 3.2, 1.13),
                    "scale", array(0.68, 0.68, 0.68)),
                "firstperson_lefthand", object(
                    "rotation", array(0, 90, -25), "translation", array(1.13, 3.2, 1.13),
                    "scale", array(0.68, 0.68, 0.68))));
        base.add("overrides", array(override("tooting", 1, "tooting_" + name)));
        this.save("models/item/" + name, base);

        JsonObject playing = item("item/generated", name);
        playing.add("display", object(
                "thirdperson_righthand", object("rotation", array(0, -125, 0), "translation", array(-1, 2, 2), "scale", array(0.5, 0.5, 0.5)),
                "thirdperson_lefthand", object("rotation", array(0, 55, 0), "translation", array(-1, 2, 2), "scale", array(0.5, 0.5, 0.5)),
                "firstperson_righthand", object("rotation", array(0, -55, -5), "translation", array(-1, -2.5, -7.5)),
                "firstperson_lefthand", object("rotation", array(0, 115, 5), "translation", array(0, -2.5, -7.5))));
        this.save("models/item/tooting_" + name, playing);
    }
}
