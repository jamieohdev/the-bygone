package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.data.PackOutput;

import java.util.List;

public class ModBlockStateProvider extends ModDataProvider {
    private static final String BLOCK = "bygone:block/";
    private static final List<String> FACING = List.of("north", "east", "south", "west");

    public ModBlockStateProvider(PackOutput output) {
        super(output, PackOutput.Target.RESOURCE_PACK, "Blockstates");
    }

    @Override
    protected void generate() {
        this.simple("alpha_moss_block", "alpha_moss_carpet", "amber", "amber_bricks", "amber_fossilized", "amber_sand",
                "amber_sandstone", "amberstone", "ancient_hanging_sign", "ancient_leaves", "ancient_planks",
                "ancient_roots", "ancient_sapling", "ancient_sign", "ancient_sprinkler", "arcane_core", "blemish",
                "blemish_catalyst", "breath_pod_plant", "bygone_portal_frame_block", "byslate", "byslate_coal_ore",
                "byslate_copper_ore", "byslate_gold_ore", "byslate_iron_ore", "bystone", "bystone_coal_ore",
                "bystone_copper_ore", "bystone_gold_ore", "bystone_iron_ore", "chiseled_amber_sandstone",
                "chiseled_plasmic_byslate_bricks", "chiseled_polished_byslate", "chiseled_polished_bystone",
                "chiseled_shellstone_bricks", "chiseled_terraclaystone", "claystone_bricks", "cloud", "cobbled_amber",
                "cobbled_amberstone", "cobbled_byslate", "cobbled_bystone", "cobbled_seaglass",
                "cracked_plasmic_byslate_bricks", "cracked_shellstone_bricks", "creosote", "creosote_sprouts", "crinoid",
                "cut_amber_sandstone", "dead_pillar_coral", "dead_pillar_coral_block", "dead_pillar_coral_fan",
                "dead_rugosa_coral", "dead_rugosa_coral_block", "dead_rugosa_coral_fan", "dead_tabulata_coral",
                "dead_tabulata_coral_block", "dead_tabulata_coral_fan", "dead_thamnopora_coral",
                "dead_thamnopora_coral_block", "dead_thamnopora_coral_fan", "eelgrass", "eelgrass_plant",
                "embedded_chiseled_terraclaystone", "embedded_terraclaystone", "embedded_terraclaystone_bricks",
                "glow_gourd_dango", "glow_gravel", "glowing_amber", "glowing_cracked_plasmic_byslate_bricks",
                "glowing_plasmic_byslate_bricks", "gourd_vine", "haunted_ground", "lime_sagaria", "lithine_ore", "litho",
                "lithoplasmic_powder_block", "malachite", "malachite_chiseled", "malachite_tile", "montsechia",
                "moon_blossom", "murkling_egg", "orange_fungal_bricks", "orange_fungi_fan", "orange_fungi_vines",
                "orange_fungi_vines_plant", "orange_mushroom_block", "pillar_coral", "pillar_coral_block",
                "pillar_coral_fan", "pink_fungal_bricks", "pink_fungi_fan", "pink_fungi_vines", "pink_fungi_vines_plant",
                "pink_mushroom_block", "pink_sagaria", "plaga", "plasmic_byslate", "plasmic_byslate_bricks",
                "plasmic_lithine_ore", "polished_byslate", "polished_byslate_bricks", "polished_byslate_shingles",
                "polished_bystone", "polished_bystone_bricks", "polished_bystone_shingles", "potted_chantrelle",
                "potted_lime_sagaria", "potted_montsechia", "potted_moon_blossom", "potted_pink_sagaria",
                "potted_purple_sagaria", "potted_rose", "potted_sagaria", "potted_yellow_sagaria", "primordial_vent",
                "primordial_ventstone", "purple_fungal_bricks", "purple_fungi_fan", "purple_fungi_vines",
                "purple_fungi_vines_plant", "purple_mushroom_block", "purple_sagaria", "rafflesia", "rose",
                "rugosa_coral", "rugosa_coral_block", "rugosa_coral_fan", "sable_branch", "sable_branch_plant",
                "sable_grass", "sable_grass_plant", "sable_hanging_sign", "sable_leaves", "sable_moss_block",
                "sable_moss_carpet", "sable_mossy_byslate", "sable_nut_block", "sable_planks", "sable_sapling",
                "sable_sign", "sablossom", "sagaria", "seaglass_block", "shelf_fungus", "shelf_mold_moss_block",
                "shelf_mold_sprouts", "shelf_roots", "shelf_sprouts", "shellsand", "shellstone", "shellstone_bricks",
                "smooth_amber_sandstone", "tabulata_coral", "tabulata_coral_block", "tabulata_coral_fan",
                "terraclaystone", "terraclaystone_bricks", "thamnopora_coral", "thamnopora_coral_block",
                "thamnopora_coral_fan", "thorny_sable_branch", "thorny_sable_branch_plant", "umbral_grass", "under_grass",
                "verdigris_block", "verdigris_scrap_block", "whirliweed", "wriggling_soil", "yellow_sagaria");
        this.stairs("amber_sandstone_stairs", "ancient_stairs", "claystone_bricks_stairs", "cobbled_byslate_stairs",
                "cobbled_bystone_stairs", "glowing_plasmic_byslate_bricks_stairs", "malachite_stairs",
                "malachite_tile_stairs", "orange_fungal_stairs", "pink_fungal_stairs", "plasmic_byslate_bricks_stairs",
                "plasmic_byslate_stairs", "polished_byslate_bricks_stairs", "polished_byslate_stairs",
                "polished_bystone_bricks_stairs", "polished_bystone_stairs", "purple_fungal_stairs",
                "sable_mossy_byslate_stairs", "sable_stairs", "shellstone_bricks_stairs", "shellstone_stairs",
                "smooth_amber_sandstone_stairs", "terraclaystone_bricks_stairs", "terraclaystone_stairs");
        this.walls("amber_sandstone_wall", "claystone_bricks_wall", "cobbled_byslate_wall", "cobbled_bystone_wall",
                "glowing_plasmic_byslate_bricks_wall", "malachite_tile_wall", "malachite_wall", "orange_fungal_wall",
                "pink_fungal_wall", "plasmic_byslate_bricks_wall", "plasmic_byslate_wall", "polished_byslate_bricks_wall",
                "polished_byslate_wall", "polished_bystone_bricks_wall", "polished_bystone_wall", "purple_fungal_wall",
                "sable_mossy_byslate_wall", "shellstone_bricks_wall", "shellstone_wall", "terraclaystone_bricks_wall",
                "terraclaystone_wall");
        this.horizontal("amphora", "ancient_dogu", "angry_megalith_face", "angry_megalith_lantern", "black_amphora",
                "blue_amphora", "brown_amphora", "cryptic_megalith_face", "cryptic_megalith_lantern", "cyan_amphora",
                "dead_pillar_coral_wall_fan", "dead_rugosa_coral_wall_fan", "dead_tabulata_coral_wall_fan",
                "dead_thamnopora_coral_wall_fan", "gilded_amphora", "gray_amphora", "green_amphora",
                "hollow_megalith_face", "hollow_megalith_lantern", "light_blue_amphora", "light_gray_amphora",
                "lime_amphora", "magenta_amphora", "megalith_face", "megalith_lantern", "megalith_totem",
                "orange_amphora", "painted_dogu", "pillar_coral_wall_fan", "pink_amphora", "pink_fungi_wall_fan",
                "purple_amphora", "purple_fungi_wall_fan", "red_amphora", "rugosa_coral_wall_fan", "shellstone_dogu",
                "tabulata_coral_wall_fan", "thamnopora_coral_wall_fan", "white_amphora", "yellow_amphora");
        this.buttons("ancient_button", "sable_button");
        this.doors("ancient_door", "malachite_door", "sable_door");
        this.gates("ancient_fence_gate", "sable_fence_gate");
        this.trapdoors("ancient_trapdoor", "sable_trapdoor");
        this.otherVariants();
        this.specialBlocks();
    }

    private void otherVariants() {
        this.rotated("alpha_mossy_claystone_path", "bygone:block/alpha_mossy_claystone_path");
        this.slab("amber_sandstone_slab", "bygone:block/amber_sandstone");
        this.pillar("ancient_log", "bygone:block/ancient_log_horizontal", "bygone:block/ancient_log");
        this.slab("ancient_slab", "bygone:block/ancient_planks");
        this.variant("ancient_wall_hanging_sign", "bygone:block/ancient_hanging_sign");
        this.variant("ancient_wall_sign", "bygone:block/ancient_sign");
        this.pillar("ancient_wood", "bygone:block/ancient_wood", "bygone:block/ancient_wood");
        this.pillar("bale_block", "bygone:block/bale_block_horizontal", "bygone:block/bale_block");
        this.variant("black_glow_concrete", "minecraft:block/black_concrete");
        this.rotated("black_glow_concrete_powder", "minecraft:block/black_concrete_powder");
        this.rotated("blue_algae", "bygone:block/blue_algae");
        this.variant("blue_glow_concrete", "minecraft:block/blue_concrete");
        this.rotated("blue_glow_concrete_powder", "minecraft:block/blue_concrete_powder");
        this.variant("brown_glow_concrete", "minecraft:block/brown_concrete");
        this.rotated("brown_glow_concrete_powder", "minecraft:block/brown_concrete_powder");
        this.rotated("claystone", "bygone:block/claystone");
        this.slab("claystone_bricks_slab", "bygone:block/claystone_bricks");
        this.rotated("coarse_claystone", "bygone:block/coarse_claystone");
        this.slab("cobbled_byslate_slab", "bygone:block/cobbled_byslate");
        this.slab("cobbled_bystone_slab", "bygone:block/cobbled_bystone");
        this.pillar("cracked_megalith_block", "bygone:block/cracked_megalith_block_horizontal",
            "bygone:block/cracked_megalith_block");
        this.slab("cut_amber_sandstone_slab", "bygone:block/cut_amber_sandstone");
        this.variant("cyan_glow_concrete", "minecraft:block/cyan_concrete");
        this.rotated("cyan_glow_concrete_powder", "minecraft:block/cyan_concrete_powder");
        this.slab("glowing_plasmic_byslate_bricks_slab", "bygone:block/glowing_plasmic_byslate_bricks");
        this.variant("gray_glow_concrete", "minecraft:block/gray_concrete");
        this.rotated("gray_glow_concrete_powder", "minecraft:block/gray_concrete_powder");
        this.variant("green_glow_concrete", "minecraft:block/green_concrete");
        this.rotated("green_glow_concrete_powder", "minecraft:block/green_concrete_powder");
        this.variant("light_blue_glow_concrete", "minecraft:block/light_blue_concrete");
        this.rotated("light_blue_glow_concrete_powder", "minecraft:block/light_blue_concrete_powder");
        this.variant("light_gray_glow_concrete", "minecraft:block/light_gray_concrete");
        this.rotated("light_gray_glow_concrete_powder", "minecraft:block/light_gray_concrete_powder");
        this.variant("lime_glow_concrete", "minecraft:block/lime_concrete");
        this.rotated("lime_glow_concrete_powder", "minecraft:block/lime_concrete_powder");
        this.pillar("lit_cracked_megalith_block", "bygone:block/lit_cracked_megalith_block_horizontal",
            "bygone:block/lit_cracked_megalith_block");
        this.variant("magenta_glow_concrete", "minecraft:block/magenta_concrete");
        this.rotated("magenta_glow_concrete_powder", "minecraft:block/magenta_concrete_powder");
        this.pillar("malachite_pillar", "bygone:block/malachite_pillar_horizontal", "bygone:block/malachite_pillar");
        this.slab("malachite_slab", "bygone:block/malachite");
        this.slab("malachite_tile_slab", "bygone:block/malachite_tile");
        this.pillar("megalith_block", "bygone:block/megalith_block_horizontal", "bygone:block/megalith_block");
        this.rotated("mossy_claystone_path", "bygone:block/mossy_claystone_path");
        this.slab("orange_fungal_slab", "bygone:block/orange_fungal_bricks");
        this.variant("orange_glow_concrete", "minecraft:block/orange_concrete");
        this.rotated("orange_glow_concrete_powder", "minecraft:block/orange_concrete_powder");
        this.slab("pink_fungal_slab", "bygone:block/pink_fungal_bricks");
        this.variant("pink_glow_concrete", "minecraft:block/pink_concrete");
        this.rotated("pink_glow_concrete_powder", "minecraft:block/pink_concrete_powder");
        this.slab("plasmic_byslate_bricks_slab", "bygone:block/plasmic_byslate_bricks");
        this.slab("plasmic_byslate_slab", "bygone:block/plasmic_byslate");
        this.slab("polished_byslate_bricks_slab", "bygone:block/polished_byslate_bricks");
        this.slab("polished_byslate_slab", "bygone:block/polished_byslate");
        this.slab("polished_bystone_bricks_slab", "bygone:block/polished_bystone_bricks");
        this.slab("polished_bystone_slab", "bygone:block/polished_bystone");
        this.pillar("prototaxite_stem", "bygone:block/prototaxite_stem_horizontal", "bygone:block/prototaxite_stem");
        this.slab("purple_fungal_slab", "bygone:block/purple_fungal_bricks");
        this.variant("purple_glow_concrete", "minecraft:block/purple_concrete");
        this.rotated("purple_glow_concrete_powder", "minecraft:block/purple_concrete_powder");
        this.variant("red_glow_concrete", "minecraft:block/red_concrete");
        this.rotated("red_glow_concrete_powder", "minecraft:block/red_concrete_powder");
        this.pillar("sable_log", "bygone:block/sable_log_horizontal", "bygone:block/sable_log");
        this.slab("sable_mossy_byslate_slab", "bygone:block/sable_mossy_byslate");
        this.slab("sable_slab", "bygone:block/sable_planks");
        this.variant("sable_wall_hanging_sign", "bygone:block/sable_hanging_sign");
        this.variant("sable_wall_sign", "bygone:block/sable_sign");
        this.pillar("sable_wood", "bygone:block/sable_wood", "bygone:block/sable_wood");
        this.slab("shellstone_bricks_slab", "bygone:block/shellstone_bricks");
        this.pillar("shellstone_pillar", "bygone:block/shellstone_pillar_horizontal", "bygone:block/shellstone_pillar");
        this.slab("shellstone_slab", "bygone:block/shellstone");
        this.slab("smooth_amber_sandstone_slab", "bygone:block/smooth_amber_sandstone");
        this.pillar("stripped_ancient_log", "bygone:block/stripped_ancient_log_horizontal",
            "bygone:block/stripped_ancient_log");
        this.pillar("stripped_ancient_wood", "bygone:block/stripped_ancient_wood",
            "bygone:block/stripped_ancient_wood");
        this.pillar("stripped_sable_log", "bygone:block/stripped_sable_log_horizontal",
            "bygone:block/stripped_sable_log");
        this.pillar("stripped_sable_wood", "bygone:block/stripped_sable_wood", "bygone:block/stripped_sable_wood");
        this.slab("terraclaystone_bricks_slab", "bygone:block/terraclaystone_bricks");
        this.slab("terraclaystone_slab", "bygone:block/terraclaystone");
        this.variant("white_glow_concrete", "minecraft:block/white_concrete");
        this.rotated("white_glow_concrete_powder", "minecraft:block/white_concrete_powder");
        this.variant("yellow_glow_concrete", "minecraft:block/yellow_concrete");
        this.rotated("yellow_glow_concrete_powder", "minecraft:block/yellow_concrete_powder");
    }

    private void specialBlocks() {
        for (String name : List.of("alpha_mossy_claystone", "grassy_claystone", "mossy_claystone", "shelf_mold_block")) {
            this.save("blockstates/" + name,
                object(
                    "variants", object(
                        "snowy=false", array(
                            model(BLOCK + name), model(BLOCK + name, 0, 90, false),
                            model(BLOCK + name, 0, 180, false), model(BLOCK + name, 0, 270, false)),
                        "snowy=true", model(BLOCK + name))));
        }
        this.save("blockstates/amaranth_crop",
            object(
                "variants", object(
                    "age=0", model("bygone:block/amaranth_crop_stage0"),
                    "age=1", model("bygone:block/amaranth_crop_stage1"),
                    "age=2", model("bygone:block/amaranth_crop_stage2"),
                    "age=3", model("bygone:block/amaranth_crop_stage3"),
                    "age=4", model("bygone:block/amaranth_crop_stage4"),
                    "age=5", model("bygone:block/amaranth_crop_stage5"),
                    "age=6", model("bygone:block/amaranth_crop_stage6"),
                    "age=7", model("bygone:block/amaranth_crop_stage7"))));
        for (String name : List.of("amber_clump", "blemish_vein")) {
            this.save("blockstates/" + name,
                object(
                    "multipart", array(
                        object("apply", model(BLOCK + name), "when", object("north", "true")),
                        object(
                            "apply", model(BLOCK + name),
                            "when", object(
                                "down", "false", "east", "false", "north", "false", "south", "false", "up", "false",
                                "west", "false")),
                        object("apply", model(BLOCK + name, 0, 90, true), "when", object("east", "true")),
                        object(
                            "apply", model(BLOCK + name, 0, 90, true),
                            "when", object(
                                "down", "false", "east", "false", "north", "false", "south", "false", "up", "false",
                                "west", "false")),
                        object("apply", model(BLOCK + name, 0, 180, true), "when", object("south", "true")),
                        object(
                            "apply", model(BLOCK + name, 0, 180, true),
                            "when", object(
                                "down", "false", "east", "false", "north", "false", "south", "false", "up", "false",
                                "west", "false")),
                        object("apply", model(BLOCK + name, 0, 270, true), "when", object("west", "true")),
                        object(
                            "apply", model(BLOCK + name, 0, 270, true),
                            "when", object(
                                "down", "false", "east", "false", "north", "false", "south", "false", "up", "false",
                                "west", "false")),
                        object("apply", model(BLOCK + name, 270, 0, true), "when", object("up", "true")),
                        object(
                            "apply", model(BLOCK + name, 270, 0, true),
                            "when", object(
                                "down", "false", "east", "false", "north", "false", "south", "false", "up", "false",
                                "west", "false")),
                        object("apply", model(BLOCK + name, 90, 0, true), "when", object("down", "true")),
                        object(
                            "apply", model(BLOCK + name, 90, 0, true),
                            "when", object(
                                "down", "false", "east", "false", "north", "false", "south", "false", "up", "false",
                                "west", "false")))));
        }
        for (String name : List.of("ancient_fence", "sable_fence")) {
            this.save("blockstates/" + name,
                object(
                    "multipart", array(
                        object("apply", model(BLOCK + name + "_post")),
                        object("apply", model(BLOCK + name + "_side", 0, 0, true), "when", object("north", "true")),
                        object("apply", model(BLOCK + name + "_side", 0, 90, true), "when", object("east", "true")),
                        object("apply", model(BLOCK + name + "_side", 0, 180, true), "when", object("south", "true")),
                        object("apply", model(BLOCK + name + "_side", 0, 270, true), "when", object("west", "true")))));
        }
        for (String name : List.of("ancient_pressure_plate", "sable_pressure_plate")) {
            this.save("blockstates/" + name,
                object(
                    "variants", object("powered=false", model(BLOCK + name), "powered=true", model(BLOCK + name + "_down"))));
        }
        for (String name : List.of("ancient_vines", "broken_verdigris_cog", "orange_fungi_wall_fan",
                "pristine_verdigris_cog", "ramshackled_verdigris_cog", "tarnished_verdigris_cog")) {
            this.save("blockstates/" + name,
                object(
                    "multipart", array(
                        object("apply", model(BLOCK + name), "when", object("north", "true")),
                        object(
                            "apply", model(BLOCK + name),
                            "when", object(
                                "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                        object("apply", model(BLOCK + name, 0, 90, true), "when", object("east", "true")),
                        object(
                            "apply", model(BLOCK + name, 0, 90, true),
                            "when", object(
                                "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                        object("apply", model(BLOCK + name, 0, 180, true), "when", object("south", "true")),
                        object(
                            "apply", model(BLOCK + name, 0, 180, true),
                            "when", object(
                                "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                        object("apply", model(BLOCK + name, 0, 270, true), "when", object("west", "true")),
                        object(
                            "apply", model(BLOCK + name, 0, 270, true),
                            "when", object(
                                "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                        object("apply", model(BLOCK + name, 270, 0, true), "when", object("up", "true")),
                        object(
                            "apply", model(BLOCK + name, 270, 0, true),
                            "when", object(
                                "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")))));
        }
        for (String name : List.of("belladonna", "coleus")) {
            this.save("blockstates/" + name,
                object(
                    "multipart", array(
                        object(
                            "apply", model(BLOCK + name + "_1"),
                            "when", object("facing", "north", "flower_amount", "1|2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_1", 0, 90, false),
                            "when", object("facing", "east", "flower_amount", "1|2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_1", 0, 180, false),
                            "when", object("facing", "south", "flower_amount", "1|2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_1", 0, 270, false),
                            "when", object("facing", "west", "flower_amount", "1|2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_2"),
                            "when", object("facing", "north", "flower_amount", "2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_2", 0, 90, false),
                            "when", object("facing", "east", "flower_amount", "2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_2", 0, 180, false),
                            "when", object("facing", "south", "flower_amount", "2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_2", 0, 270, false),
                            "when", object("facing", "west", "flower_amount", "2|3|4")),
                        object(
                            "apply", model(BLOCK + name + "_3"),
                            "when", object("facing", "north", "flower_amount", "3|4")),
                        object(
                            "apply", model(BLOCK + name + "_3", 0, 90, false),
                            "when", object("facing", "east", "flower_amount", "3|4")),
                        object(
                            "apply", model(BLOCK + name + "_3", 0, 180, false),
                            "when", object("facing", "south", "flower_amount", "3|4")),
                        object(
                            "apply", model(BLOCK + name + "_3", 0, 270, false),
                            "when", object("facing", "west", "flower_amount", "3|4")),
                        object(
                            "apply", model(BLOCK + name + "_4"),
                            "when", object("facing", "north", "flower_amount", "4")),
                        object(
                            "apply", model(BLOCK + name + "_4", 0, 90, false),
                            "when", object("facing", "east", "flower_amount", "4")),
                        object(
                            "apply", model(BLOCK + name + "_4", 0, 180, false),
                            "when", object("facing", "south", "flower_amount", "4")),
                        object(
                            "apply", model(BLOCK + name + "_4", 0, 270, false),
                            "when", object("facing", "west", "flower_amount", "4")))));
        }
        this.save("blockstates/big_beak_egg",
            object(
                "variants", object(
                    "hatch=0", model("bygone:block/big_beak_egg_not_cracked"),
                    "hatch=1", model("bygone:block/big_beak_egg_slightly_cracked"),
                    "hatch=2", model("bygone:block/big_beak_egg_very_cracked"))));
        for (String name : List.of("big_whirliweed", "charnia", "shelf_mold", "speed_wheat", "tall_grass",
                "tall_umbral_grass")) {
            this.save("blockstates/" + name,
                object(
                    "variants", object("half=lower", model(BLOCK + name + "_bottom"), "half=upper", model(BLOCK + name + "_top"))));
        }
        this.save("blockstates/bygone_portal_frame",
            object(
                "variants", object(
                    "eye=false,facing=east", model("bygone:block/bygone_portal_frame", 0, 270, false),
                    "eye=false,facing=north", model("bygone:block/bygone_portal_frame", 0, 180, false),
                    "eye=false,facing=south", model("bygone:block/bygone_portal_frame"),
                    "eye=false,facing=west", model("bygone:block/bygone_portal_frame", 0, 90, false),
                    "eye=true,facing=east", model("bygone:block/bygone_portal_frame_filled", 0, 270, false),
                    "eye=true,facing=north", model("bygone:block/bygone_portal_frame_filled", 0, 180, false),
                    "eye=true,facing=south", model("bygone:block/bygone_portal_frame_filled"),
                    "eye=true,facing=west", model("bygone:block/bygone_portal_frame_filled", 0, 90, false))));
        this.save("blockstates/bygone_portal_frame_placeable",
            object(
                "variants", object(
                    "facing=east", model("bygone:block/bygone_portal_frame_placeable", 0, 270, false),
                    "facing=north", model("bygone:block/bygone_portal_frame_placeable", 0, 180, false),
                    "facing=south", model("bygone:block/bygone_portal_frame_placeable"),
                    "facing=west", model("bygone:block/bygone_portal_frame_placeable", 0, 90, false))));
        for (String name : List.of("cave_vines", "cave_vines_plant")) {
            this.save("blockstates/" + name,
                object(
                    "variants", object("berries=false", model(BLOCK + name), "berries=true", model(BLOCK + name + "_lit"))));
        }
        this.save("blockstates/chantrelle",
            object(
                "variants", object(
                    "age=0", model("bygone:block/chantrelle_stage0"),
                    "age=1", model("bygone:block/chantrelle_stage1"),
                    "age=2", model("bygone:block/chantrelle_stage2"),
                    "age=3", model("bygone:block/chantrelle_stage3"))));
        this.save("blockstates/claystone_farmland",
            object(
                "variants", object(
                    "moisture=0", model("bygone:block/claystone_farmland"),
                    "moisture=1", model("bygone:block/claystone_farmland"),
                    "moisture=2", model("bygone:block/claystone_farmland"),
                    "moisture=3", model("bygone:block/claystone_farmland"),
                    "moisture=4", model("bygone:block/claystone_farmland"),
                    "moisture=5", model("bygone:block/claystone_farmland"),
                    "moisture=6", model("bygone:block/claystone_farmland"),
                    "moisture=7", model("bygone:block/claystone_farmland_moist"))));
        for (String name : List.of("glow_gourd_beige", "glow_gourd_mauve", "glow_gourd_verdant")) {
            this.save("blockstates/" + name,
                object(
                    "variants", object(
                        "age=0,hanging=false", model(BLOCK + name + "_stage_0"),
                        "age=0,hanging=true", model(BLOCK + name + "_stage_0"),
                        "age=1,hanging=false", model(BLOCK + name + "_stage_1"),
                        "age=1,hanging=true", model(BLOCK + name + "_stage_1"),
                        "age=2,hanging=false", model(BLOCK + name + "_stage_2"),
                        "age=2,hanging=true", model(BLOCK + name + "_stage_2"))));
        }
        this.save("blockstates/glow_gourd_dango_wall",
            object(
                "variants", object(
                    "facing=east", model("bygone:block/glow_gourd_dango_wall"),
                    "facing=north", model("bygone:block/glow_gourd_dango_wall", 0, 270, false),
                    "facing=south", model("bygone:block/glow_gourd_dango_wall", 0, 90, false),
                    "facing=west", model("bygone:block/glow_gourd_dango_wall", 0, 180, false))));
        this.save("blockstates/gumbo_pot",
            object(
                "variants", object(
                    "level=0", model("bygone:block/gumbo_pot_empty"),
                    "level=1", model("bygone:block/gumbo_pot_level1"),
                    "level=2", model("bygone:block/gumbo_pot_level2"),
                    "level=3", model("bygone:block/gumbo_pot_level3"),
                    "level=4", model("bygone:block/gumbo_pot_level4"),
                    "level=5", model("bygone:block/gumbo_pot_level5"),
                    "level=6", model("bygone:block/gumbo_pot_level6"),
                    "level=7", model("bygone:block/gumbo_pot_level7"),
                    "level=8", model("bygone:block/gumbo_pot_full"))));
        this.save("blockstates/ice_bouquet",
            object(
                "multipart", array(
                    object(
                        "apply", array(model("bygone:block/ice_bouquet_floor0"), model("bygone:block/ice_bouquet_floor1"))),
                    object(
                        "apply", array(
                            model("bygone:block/ice_bouquet_side0"), model("bygone:block/ice_bouquet_side1"),
                            model("bygone:block/ice_bouquet_side_alt0"), model("bygone:block/ice_bouquet_side_alt1"))),
                    object(
                        "apply", array(
                            model("bygone:block/ice_bouquet_side0", 0, 90, false),
                            model("bygone:block/ice_bouquet_side1", 0, 90, false),
                            model("bygone:block/ice_bouquet_side_alt0", 0, 90, false),
                            model("bygone:block/ice_bouquet_side_alt1", 0, 90, false))),
                    object(
                        "apply", array(
                            model("bygone:block/ice_bouquet_side0", 0, 180, false),
                            model("bygone:block/ice_bouquet_side1", 0, 180, false),
                            model("bygone:block/ice_bouquet_side_alt0", 0, 180, false),
                            model("bygone:block/ice_bouquet_side_alt1", 0, 180, false))),
                    object(
                        "apply", array(
                            model("bygone:block/ice_bouquet_side0", 0, 270, false),
                            model("bygone:block/ice_bouquet_side1", 0, 270, false),
                            model("bygone:block/ice_bouquet_side_alt0", 0, 270, false),
                            model("bygone:block/ice_bouquet_side_alt1", 0, 270, false))))));
        this.save("blockstates/lithine_lamp",
            object(
                "variants", object(
                    "power=0", model("bygone:block/lithine_lamp"), "power=1", model("bygone:block/lithine_lamp"),
                    "power=2", model("bygone:block/lithine_lamp_1"), "power=3", model("bygone:block/lithine_lamp_1"),
                    "power=4", model("bygone:block/lithine_lamp_2"), "power=5", model("bygone:block/lithine_lamp_2"),
                    "power=6", model("bygone:block/lithine_lamp_3"), "power=7", model("bygone:block/lithine_lamp_3"),
                    "power=8", model("bygone:block/lithine_lamp_4"), "power=9", model("bygone:block/lithine_lamp_4"),
                    "power=10", model("bygone:block/lithine_lamp_5"),
                    "power=11", model("bygone:block/lithine_lamp_5"),
                    "power=12", model("bygone:block/lithine_lamp_6"),
                    "power=13", model("bygone:block/lithine_lamp_6"),
                    "power=14", model("bygone:block/lithine_lamp_7"),
                    "power=15", model("bygone:block/lithine_lamp_7"))));
        this.save("blockstates/lithoplasmic_powder",
            object(
                "multipart", array(
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_dot"),
                        "when", object(
                            "OR", array(
                                object("east", "none", "north", "none", "south", "none", "west", "none"),
                                object("east", "side|up", "north", "side|up"),
                                object("east", "side|up", "south", "side|up"),
                                object("south", "side|up", "west", "side|up"),
                                object("north", "side|up", "west", "side|up")))),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_side0"), "when", object("north", "side|up")),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_side_alt0"),
                        "when", object("south", "side|up")),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_side_alt1", 0, 270, false),
                        "when", object("east", "side|up")),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_side1", 0, 270, false),
                        "when", object("west", "side|up")),
                    object("apply", model("bygone:block/lithoplasmic_powder_up"), "when", object("north", "up")),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_up", 0, 90, false),
                        "when", object("east", "up")),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_up", 0, 180, false),
                        "when", object("south", "up")),
                    object(
                        "apply", model("bygone:block/lithoplasmic_powder_up", 0, 270, false),
                        "when", object("west", "up")))));
        this.save("blockstates/plaga_crop",
            object(
                "variants", object(
                    "age=0", model("bygone:block/plaga_crop_stage0"),
                    "age=1", model("bygone:block/plaga_crop_stage1"),
                    "age=2", model("bygone:block/plaga_crop_stage2"),
                    "age=3", model("bygone:block/plaga_crop_stage3"),
                    "age=4", model("bygone:block/plaga_crop_stage4"),
                    "age=5", model("bygone:block/plaga_crop_stage4"),
                    "age=6", model("bygone:block/plaga_crop_stage5"),
                    "age=7", model("bygone:block/plaga_crop_stage6"))));
        this.save("blockstates/plaga_wall",
            object(
                "variants", object(
                    "facing=east", model("bygone:block/plaga_side", 0, 90, false),
                    "facing=north", model("bygone:block/plaga_side"),
                    "facing=south", model("bygone:block/plaga_side", 0, 180, false),
                    "facing=west", model("bygone:block/plaga_side", 0, 270, false))));
        this.save("blockstates/pointed_amber",
            object(
                "variants", object(
                    "thickness=base,vertical_direction=down", model("bygone:block/pointed_amber_down_base"),
                    "thickness=base,vertical_direction=up", model("bygone:block/pointed_amber_up_base"),
                    "thickness=frustum,vertical_direction=down", model("bygone:block/pointed_amber_down_frustum"),
                    "thickness=frustum,vertical_direction=up", model("bygone:block/pointed_amber_up_frustum"),
                    "thickness=middle,vertical_direction=down", model("bygone:block/pointed_amber_down_middle"),
                    "thickness=middle,vertical_direction=up", model("bygone:block/pointed_amber_up_middle"),
                    "thickness=tip,vertical_direction=down", model("bygone:block/pointed_amber_down_tip"),
                    "thickness=tip,vertical_direction=up", model("bygone:block/pointed_amber_up_tip"),
                    "thickness=tip_merge,vertical_direction=down", model("bygone:block/pointed_amber_down_tip_merge"),
                    "thickness=tip_merge,vertical_direction=up", model("bygone:block/pointed_amber_up_tip_merge"))));
        this.save("blockstates/primordial_urchin",
            object(
                "variants", object(
                    "inverted=false", model("bygone:block/primordial_urchin"),
                    "inverted=true", model("bygone:block/primordial_urchin_active"))));
        this.save("blockstates/sable_nut",
            object(
                "variants", object(
                    "age=0", model("bygone:block/sable_nut_0"), "age=1", model("bygone:block/sable_nut_1"),
                    "age=2", model("bygone:block/sable_nut_2"), "age=3", model("bygone:block/sable_nut_3"))));
        this.save("blockstates/seaglass_pane",
            object(
                "multipart", array(
                    object("apply", model("bygone:block/seaglass_pane_post")),
                    object("apply", model("bygone:block/seaglass_pane_side"), "when", object("north", "true")),
                    object(
                        "apply", model("bygone:block/seaglass_pane_side", 0, 90, false),
                        "when", object("east", "true")),
                    object("apply", model("bygone:block/seaglass_pane_side_alt"), "when", object("south", "true")),
                    object(
                        "apply", model("bygone:block/seaglass_pane_side_alt", 0, 90, false),
                        "when", object("west", "true")),
                    object("apply", model("bygone:block/seaglass_pane_noside"), "when", object("north", "false")),
                    object("apply", model("bygone:block/seaglass_pane_noside_alt"), "when", object("east", "false")),
                    object(
                        "apply", model("bygone:block/seaglass_pane_noside_alt", 0, 90, false),
                        "when", object("south", "false")),
                    object(
                        "apply", model("bygone:block/seaglass_pane_noside", 0, 270, false),
                        "when", object("west", "false")))));
        this.save("blockstates/shelf_mycelium",
            object(
                "variants", object(
                    "snowy=false", array(model("bygone:block/shelf_mycelium")),
                    "snowy=true", model("bygone:block/shelf_mycelium"))));
        this.save("blockstates/smooth_seaglass",
            object(
                "multipart", array(
                    object("apply", model("bygone:block/smooth_seaglass_all")),
                    object(
                        "when", object("OR", array(object("up", "other"), object("up", "water"))),
                        "apply", object("model", "bygone:block/smooth_seaglass_up", "uvlock", false)),
                    object(
                        "when", object("OR", array(object("down", "other"), object("down", "water"))),
                        "apply", object("model", "bygone:block/smooth_seaglass_down", "uvlock", false)),
                    object(
                        "when", object("OR", array(object("east", "other"), object("east", "water"))),
                        "apply", object("model", "bygone:block/smooth_seaglass_right", "y", 0, "uvlock", false)),
                    object(
                        "when", object("OR", array(object("west", "other"), object("west", "water"))),
                        "apply", object("model", "bygone:block/smooth_seaglass_left", "y", 0, "uvlock", false)),
                    object(
                        "when", object("OR", array(object("north", "other"), object("north", "water"))),
                        "apply", object("model", "bygone:block/smooth_seaglass_left", "y", 90, "uvlock", false)),
                    object(
                        "when", object("OR", array(object("south", "other"), object("south", "water"))),
                        "apply", object("model", "bygone:block/smooth_seaglass_right", "y", 90, "uvlock", false)))));
        for (String name : List.of("suspicious_claystone", "suspicious_shellsand")) {
            this.save("blockstates/" + name,
                object(
                    "variants", object(
                        "dusted=0", model(BLOCK + name + "_0"), "dusted=1", model(BLOCK + name + "_1"),
                        "dusted=2", model(BLOCK + name + "_2"), "dusted=3", model(BLOCK + name + "_3"))));
        }
        this.save("blockstates/suspicious_umber",
            object(
                "variants", object(
                    "dusted=0", model("bygone:block/suspicious_amber_sand_0"),
                    "dusted=1", model("bygone:block/suspicious_amber_sand_1"),
                    "dusted=2", model("bygone:block/suspicious_amber_sand_2"),
                    "dusted=3", model("bygone:block/suspicious_amber_sand_3"))));
        this.save("blockstates/test_fungi_wall_fan",
            object(
                "multipart", array(
                    object("apply", model("bygone:block/orange_fungi_wall_fan"), "when", object("north", "true")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan"),
                        "when", object("east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 0, 90, true),
                        "when", object("east", "true")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 0, 90, true),
                        "when", object("east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 0, 180, true),
                        "when", object("south", "true")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 0, 180, true),
                        "when", object("east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 0, 270, true),
                        "when", object("west", "true")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 0, 270, true),
                        "when", object("east", "false", "north", "false", "south", "false", "up", "false", "west", "false")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 270, 0, true),
                        "when", object("up", "true")),
                    object(
                        "apply", model("bygone:block/orange_fungi_wall_fan", 270, 0, true),
                        "when", object("east", "false", "north", "false", "south", "false", "up", "false", "west", "false")))));
        this.save("blockstates/umbral_soil",
            object(
                "variants", object(
                    "snowy=false", array(
                        model("bygone:block/umbral_soil"), model("bygone:block/umbral_soil", 0, 90, false),
                        model("bygone:block/umbral_soil", 0, 180, false),
                        model("bygone:block/umbral_soil", 0, 270, false)),
                    "snowy=true", model("bygone:block/umbral_soil_mossy"))));
    }

    private static JsonObject model(String name) {
        return object("model", name);
    }

    private static JsonObject model(String name, int x, int y, boolean lock) {
        JsonObject model = model(name);
        if (x != 0) model.addProperty("x", x);
        if (y % 360 != 0) model.addProperty("y", Math.floorMod(y, 360));
        if (lock) model.addProperty("uvlock", true);
        return model;
    }

    private void variants(String name, JsonObject variants) {
        this.save("blockstates/" + name, object("variants", variants));
    }

    private void simple(String... names) {
        for (String name : names) this.variant(name, BLOCK + name);
    }

    private void variant(String name, String model) {
        this.variants(name, object("", model(model)));
    }

    private void rotated(String name, String model) {
        JsonArray variants = new JsonArray();
        for (int y = 0; y < 360; y += 90) variants.add(model(model, 0, y, false));
        this.variants(name, object("", variants));
    }

    private void horizontal(String... names) {
        for (String name : names) {
            JsonObject variants = new JsonObject();
            for (int i = 0; i < FACING.size(); i++) {
                variants.add("facing=" + FACING.get(i), model(BLOCK + name, 0, i * 90, false));
            }
            this.variants(name, variants);
        }
    }

    private void pillar(String name, String horizontal, String vertical) {
        this.variants(name, object("axis=x", model(horizontal, 90, 90, false), "axis=y", model(vertical),
                "axis=z", model(horizontal, 90, 0, false)));
    }

    private void slab(String name, String fullBlock) {
        this.variants(name, object("type=bottom", model(BLOCK + name), "type=top", model(BLOCK + name + "_top"),
                "type=double", model(fullBlock)));
    }

    private void stairs(String... names) {
        for (String name : names) {
            JsonObject variants = new JsonObject();
            for (int i = 0; i < FACING.size(); i++) {
                for (String half : List.of("bottom", "top")) {
                    boolean top = half.equals("top");
                    for (String shape : List.of("straight", "inner_left", "inner_right", "outer_left", "outer_right")) {
                        int y = (i + 3) * 90;
                        if (shape.endsWith("left") && !top) y -= 90;
                        if (shape.endsWith("right") && top) y += 90;
                        String suffix = shape.equals("straight") ? "" : "_" + shape.split("_")[0];
                        String key = "facing=" + FACING.get(i) + ",half=" + half + ",shape=" + shape;
                        variants.add(key, model(BLOCK + name + suffix, top ? 180 : 0, y, top || y % 360 != 0));
                    }
                }
            }
            this.variants(name, variants);
        }
    }

    private void walls(String... names) {
        for (String name : names) {
            JsonArray parts = array(object("apply", model(BLOCK + name + "_post"), "when", object("up", "true")));
            for (String height : List.of("low", "tall")) {
                String side = BLOCK + name + (height.equals("low") ? "_side" : "_side_tall");
                for (int i = 0; i < FACING.size(); i++) {
                    parts.add(object("apply", model(side, 0, i * 90, true), "when", object(FACING.get(i), height)));
                }
            }
            this.save("blockstates/" + name, object("multipart", parts));
        }
    }

    private void doors(String... names) {
        for (String name : names) {
            JsonObject variants = new JsonObject();
            for (int i = 0; i < FACING.size(); i++) {
                for (String half : List.of("lower", "upper")) {
                    for (String hinge : List.of("left", "right")) {
                        String key = "facing=" + FACING.get(i) + ",half=" + half + ",hinge=" + hinge;
                        String base = BLOCK + name + (half.equals("lower") ? "_bottom_" : "_top_") + hinge;
                        int y = (i + 3) * 90;
                        variants.add(key + ",open=false", model(base, 0, y, false));
                        variants.add(key + ",open=true", model(base + "_open", 0, y + (hinge.equals("left") ? 90 : -90), false));
                    }
                }
            }
            this.variants(name, variants);
        }
    }

    private void trapdoors(String... names) {
        for (String name : names) {
            JsonObject variants = new JsonObject();
            for (int i = 0; i < FACING.size(); i++) {
                for (String half : List.of("bottom", "top")) {
                    String key = "facing=" + FACING.get(i) + ",half=" + half;
                    variants.add(key + ",open=false", model(BLOCK + name + "_" + half));
                    variants.add(key + ",open=true", model(BLOCK + name + "_open", 0, i * 90, false));
                }
            }
            this.variants(name, variants);
        }
    }

    private void gates(String... names) {
        for (String name : names) {
            JsonObject variants = new JsonObject();
            for (int i = 0; i < FACING.size(); i++) {
                for (boolean wall : List.of(false, true)) {
                    String key = "facing=" + FACING.get(i) + ",in_wall=" + wall;
                    String base = BLOCK + name + (wall ? "_wall" : "");
                    variants.add(key + ",open=false", model(base, 0, i * 90 + 180, true));
                    variants.add(key + ",open=true", model(base + "_open", 0, i * 90 + 180, true));
                }
            }
            this.variants(name, variants);
        }
    }

    private void buttons(String... names) {
        for (String name : names) {
            JsonObject variants = new JsonObject();
            for (String face : List.of("ceiling", "floor", "wall")) {
                int x = face.equals("ceiling") ? 180 : face.equals("wall") ? 90 : 0;
                for (int i = 0; i < FACING.size(); i++) {
                    String key = "face=" + face + ",facing=" + FACING.get(i);
                    int y = i * 90 + (face.equals("ceiling") ? 180 : 0);
                    variants.add(key + ",powered=false", model(BLOCK + name, x, y, x == 90));
                    variants.add(key + ",powered=true", model(BLOCK + name + "_pressed", x, y, x == 90));
                }
            }
            this.variants(name, variants);
        }
    }
}
