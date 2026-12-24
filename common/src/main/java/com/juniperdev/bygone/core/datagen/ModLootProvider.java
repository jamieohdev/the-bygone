package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonObject;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

public class ModLootProvider extends ModDataProvider {
    public ModLootProvider(PackOutput output) {
        super(output, PackOutput.Target.DATA_PACK, "Loot tables");
    }

    @Override
    protected void generate() {
        this.blockDrops();
        this.otherBlocks();
        this.chests();
        this.archaeology();
        this.entities();
        this.fishing();
        this.otherGameplay();
    }

    private void blockDrops() {
        this.dropSelfWithSequence("alpha_moss_block", "amber_clump", "amphora", "ancient_dogu", "ancient_hanging_sign",
                "ancient_roots", "ancient_sign", "black_amphora", "black_glow_concrete", "black_glow_concrete_powder",
                "blue_amphora", "blue_glow_concrete", "blue_glow_concrete_powder", "brown_amphora", "brown_glow_concrete",
                "brown_glow_concrete_powder", "chiseled_shellstone_bricks", "cobbled_seaglass", "cyan_amphora",
                "cyan_glow_concrete", "cyan_glow_concrete_powder", "gilded_amphora", "glow_gourd_dango", "glow_gravel",
                "gray_amphora", "gray_glow_concrete", "gray_glow_concrete_powder", "green_amphora", "green_glow_concrete",
                "green_glow_concrete_powder", "gumbo_pot", "light_blue_amphora", "light_blue_glow_concrete",
                "light_blue_glow_concrete_powder", "light_gray_amphora", "light_gray_glow_concrete",
                "light_gray_glow_concrete_powder", "lime_amphora", "lime_glow_concrete", "lime_glow_concrete_powder",
                "lithine_lamp", "lithoplasmic_powder", "lithoplasmic_powder_block", "magenta_amphora",
                "magenta_glow_concrete", "magenta_glow_concrete_powder", "orange_amphora", "orange_glow_concrete",
                "orange_glow_concrete_powder", "painted_dogu", "pink_amphora", "pink_glow_concrete",
                "pink_glow_concrete_powder", "plaga", "purple_amphora", "purple_glow_concrete",
                "purple_glow_concrete_powder", "red_amphora", "red_glow_concrete", "red_glow_concrete_powder",
                "sable_hanging_sign", "sable_nut_block", "sable_sign", "seaglass_block", "seaglass_pane", "shelf_fungus",
                "shelf_roots", "shelf_sprouts", "shellstone_dogu", "smooth_seaglass", "whirliweed", "white_amphora",
                "white_glow_concrete", "white_glow_concrete_powder", "yellow_amphora", "yellow_glow_concrete",
                "yellow_glow_concrete_powder");
        this.dropSelf("alpha_moss_carpet", "amber_bricks", "amber_sandstone", "amber_sandstone_slab",
                "amber_sandstone_stairs", "amber_sandstone_wall", "ancient_button", "ancient_fence", "ancient_fence_gate",
                "ancient_log", "ancient_planks", "ancient_pressure_plate", "ancient_sapling", "ancient_sprinkler",
                "ancient_stairs", "ancient_trapdoor", "ancient_wood", "angry_megalith_face", "bale_block",
                "broken_verdigris_cog", "chiseled_amber_sandstone", "chiseled_plasmic_byslate_bricks",
                "chiseled_polished_byslate", "chiseled_polished_bystone", "chiseled_terraclaystone", "claystone",
                "claystone_bricks", "claystone_bricks_slab", "claystone_bricks_stairs", "claystone_bricks_wall", "cloud",
                "coarse_claystone", "cobbled_amber", "cobbled_amberstone", "cobbled_byslate", "cobbled_byslate_slab",
                "cobbled_byslate_stairs", "cobbled_byslate_wall", "cobbled_bystone", "cobbled_bystone_slab",
                "cobbled_bystone_stairs", "cobbled_bystone_wall", "cracked_megalith_block",
                "cracked_plasmic_byslate_bricks", "cryptic_megalith_face", "cut_amber_sandstone",
                "cut_amber_sandstone_slab", "dead_pillar_coral_block", "dead_rugosa_coral_block",
                "dead_tabulata_coral_block", "dead_thamnopora_coral_block", "glowing_amber",
                "glowing_cracked_plasmic_byslate_bricks", "glowing_plasmic_byslate_bricks",
                "glowing_plasmic_byslate_bricks_slab", "glowing_plasmic_byslate_bricks_stairs",
                "glowing_plasmic_byslate_bricks_wall", "hollow_megalith_face", "lime_sagaria", "malachite",
                "malachite_chiseled", "malachite_pillar", "malachite_slab", "malachite_stairs", "malachite_tile",
                "malachite_tile_slab", "malachite_tile_stairs", "malachite_tile_wall", "malachite_wall", "megalith_block",
                "megalith_face", "megalith_totem", "montsechia", "moon_blossom", "murkling_egg", "orange_fungal_bricks",
                "orange_fungal_slab", "orange_fungal_stairs", "orange_fungal_wall", "orange_mushroom_block",
                "pink_fungal_bricks", "pink_fungal_slab", "pink_fungal_stairs", "pink_fungal_wall", "pink_mushroom_block",
                "pink_sagaria", "plasmic_byslate", "plasmic_byslate_bricks", "plasmic_byslate_bricks_slab",
                "plasmic_byslate_bricks_stairs", "plasmic_byslate_bricks_wall", "plasmic_byslate_slab",
                "plasmic_byslate_stairs", "plasmic_byslate_wall", "polished_byslate", "polished_byslate_bricks",
                "polished_byslate_bricks_slab", "polished_byslate_bricks_stairs", "polished_byslate_bricks_wall",
                "polished_byslate_shingles", "polished_byslate_slab", "polished_byslate_stairs", "polished_byslate_wall",
                "polished_bystone", "polished_bystone_bricks", "polished_bystone_bricks_slab",
                "polished_bystone_bricks_stairs", "polished_bystone_bricks_wall", "polished_bystone_shingles",
                "polished_bystone_slab", "polished_bystone_stairs", "polished_bystone_wall", "primordial_urchin",
                "primordial_vent", "primordial_ventstone", "pristine_verdigris_cog", "prototaxite_stem",
                "purple_fungal_bricks", "purple_fungal_slab", "purple_fungal_stairs", "purple_fungal_wall",
                "purple_mushroom_block", "purple_sagaria", "rafflesia", "ramshackled_verdigris_cog", "rose",
                "sable_fence", "sable_fence_gate", "sable_log", "sable_moss_block", "sable_moss_carpet",
                "sable_mossy_byslate", "sable_mossy_byslate_slab", "sable_mossy_byslate_stairs",
                "sable_mossy_byslate_wall", "sable_planks", "sable_pressure_plate", "sable_sapling", "sable_stairs",
                "sable_trapdoor", "sable_wood", "shelf_mold_moss_block", "shellsand", "shellstone", "shellstone_bricks",
                "shellstone_bricks_slab", "shellstone_bricks_stairs", "shellstone_bricks_wall", "shellstone_pillar",
                "shellstone_slab", "shellstone_stairs", "shellstone_wall", "smooth_amber_sandstone",
                "smooth_amber_sandstone_slab", "smooth_amber_sandstone_stairs", "stripped_ancient_log",
                "stripped_ancient_wood", "stripped_sable_log", "stripped_sable_wood", "tarnished_verdigris_cog",
                "terraclaystone", "terraclaystone_bricks", "terraclaystone_bricks_slab", "terraclaystone_bricks_stairs",
                "terraclaystone_bricks_wall", "terraclaystone_slab", "terraclaystone_stairs", "terraclaystone_wall",
                "umbral_soil", "verdigris_block", "verdigris_scrap_block", "yellow_sagaria");
        this.claystone("alpha_mossy_claystone", "alpha_mossy_claystone_path", "mossy_claystone", "mossy_claystone_path");
        this.lowerHalf("ancient_door", "big_whirliweed", "charnia", "malachite_door", "sable_door", "speed_wheat");
        this.slabs("ancient_slab", "sable_slab");
        this.requireShears("ancient_vines", "blue_algae", "creosote", "creosote_sprouts", "crinoid", "eelgrass",
                "gourd_vine", "orange_fungi_vines", "pink_fungi_vines", "purple_fungi_vines");
        this.flowers("belladonna", "coleus");
        this.coalOre("byslate_coal_ore", "bystone_coal_ore");
        this.copperOre("byslate_copper_ore", "bystone_copper_ore");
        this.goldOre("byslate_gold_ore", "bystone_gold_ore");
        this.ironOre("byslate_iron_ore", "bystone_iron_ore");
        this.requireSilkTouch("dead_pillar_coral", "dead_pillar_coral_fan", "dead_rugosa_coral", "dead_rugosa_coral_fan",
                "dead_tabulata_coral", "dead_tabulata_coral_fan", "dead_thamnopora_coral", "dead_thamnopora_coral_fan",
                "pillar_coral", "pillar_coral_fan", "rugosa_coral", "rugosa_coral_fan", "tabulata_coral",
                "tabulata_coral_fan", "thamnopora_coral", "thamnopora_coral_fan");
        this.embeddedBlocks("embedded_terraclaystone", "embedded_terraclaystone_bricks");
        this.gourds("glow_gourd_beige", "glow_gourd_mauve", "glow_gourd_verdant");
        this.branches("sable_branch", "sable_grass", "sablossom", "thorny_sable_branch");
        this.shelfMold("shelf_mold_block", "shelf_mycelium");
    }

    private void dropSelfWithSequence(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block", "pools", array(when(survivesExplosion(), item(block))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void dropSelf(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object("type", "minecraft:block", "pools", array(when(survivesExplosion(), item(block)))));
        }
    }

    private void claystone(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                conditional("bygone:claystone", survivesExplosion())))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void lowerHalf(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(when(survivesExplosion(), conditional(block, state(block, "half", "lower")))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void slabs(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            withFunctions(block,
                                object(
                                    "add", false, "conditions", array(state(block, "type", "double")), "count", 2.0,
                                    "function", "minecraft:set_count"), explosionDecay())))));
        }
    }

    private void requireShears(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block", "pools", array(when(shears(), item(block))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void flowers(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            withFunctions(block,
                                object(
                                    "add", false, "conditions", array(state(block, "flower_amount", "1")),
                                    "count", 1.0, "function", "minecraft:set_count"),
                                object(
                                    "add", false, "conditions", array(state(block, "flower_amount", "2")),
                                    "count", 2.0, "function", "minecraft:set_count"),
                                object(
                                    "add", false, "conditions", array(state(block, "flower_amount", "3")),
                                    "count", 3.0, "function", "minecraft:set_count"),
                                object(
                                    "add", false, "conditions", array(state(block, "flower_amount", "4")),
                                    "count", 4.0, "function", "minecraft:set_count"), explosionDecay()))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void coalOre(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                withFunctions("minecraft:coal",
                                    object(
                                        "enchantment", "minecraft:fortune", "formula", "minecraft:ore_drops",
                                        "function", "minecraft:apply_bonus"), explosionDecay())))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void copperOre(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                withFunctions("minecraft:raw_copper", count(2.0, 5.0),
                                    object(
                                        "enchantment", "minecraft:fortune", "formula", "minecraft:ore_drops",
                                        "function", "minecraft:apply_bonus"), explosionDecay())))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void goldOre(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                withFunctions("minecraft:raw_gold",
                                    object(
                                        "enchantment", "minecraft:fortune", "formula", "minecraft:ore_drops",
                                        "function", "minecraft:apply_bonus"), explosionDecay())))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void ironOre(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                withFunctions("minecraft:raw_iron",
                                    object(
                                        "enchantment", "minecraft:fortune", "formula", "minecraft:ore_drops",
                                        "function", "minecraft:apply_bonus"), explosionDecay())))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void requireSilkTouch(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block", "pools", array(when(silkTouch(), item(block))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void embeddedBlocks(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                object(
                                    "type", "minecraft:alternatives",
                                    "children", array(
                                        object(
                                            "type", "minecraft:item",
                                            "conditions", array(
                                                object(
                                                    "chances", array(0.1, 0.14285715, 0.25, 1.0),
                                                    "condition", "minecraft:table_bonus",
                                                    "enchantment", "minecraft:fortune")),
                                            "functions", array(count(2.0, 5.0)), "name", "bygone:copper_nugget"),
                                        item(block)), "conditions", array(survivesExplosion()))))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void gourds(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block", "functions", array(explosionDecay()),
                    "pools", array(
                        pool(1,
                            alternatives(
                                object(
                                    "type", "minecraft:item", "conditions", array(state(block, "age", "2")),
                                    "functions", array(
                                        count(3.0, 7.0),
                                        object(
                                            "enchantment", "minecraft:fortune",
                                            "formula", "minecraft:uniform_bonus_count",
                                            "function", "minecraft:apply_bonus",
                                            "parameters", object("bonusMultiplier", 1)),
                                        object("function", "minecraft:limit_count", "limit", object("max", 9.0)),
                                        explosionDecay()), "name", block + "_slice"))),
                        when(state(block, "age", "2"))), "random_sequence", block));
        }
    }

    private void branches(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(
                                conditional(block,
                                    object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                                conditional(block,
                                    object(
                                        "chances", array(0.33, 0.55, 0.77, 1.0),
                                        "condition", "minecraft:table_bonus", "enchantment", "minecraft:fortune"))))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void shelfMold(String... names) {
        for (String name : names) {
            String block = "bygone:" + name;
            this.save("loot_table/blocks/" + name,
                object(
                    "type", "minecraft:block",
                    "pools", array(
                        pool(1.0,
                            alternatives(conditional(block, silkTouch()),
                                conditional("bygone:bystone", survivesExplosion())))),
                    "random_sequence", "bygone:blocks/" + name));
        }
    }

    private void otherBlocks() {
        this.save("loot_table/blocks/amaranth_crop",
            object(
                "type", "minecraft:block", "functions", array(explosionDecay()),
                "pools", array(
                    pool(1.0,
                        alternatives(
                            conditional("bygone:amaranth_grain", state("bygone:amaranth_crop", "age", "7")),
                            item("bygone:amaranth_seeds"))),
                    when(state("bygone:amaranth_crop", "age", "7"),
                        withFunctions("bygone:amaranth_seeds",
                            object(
                                "enchantment", "minecraft:fortune", "formula", "minecraft:binomial_with_bonus_count",
                                "function", "minecraft:apply_bonus",
                                "parameters", object("extra", 3, "probability", 0.5714286))))),
                "random_sequence", "bygone:blocks/amaranth_crop"));
        this.save("loot_table/blocks/amber",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:amber", silkTouch()),
                            conditional("bygone:cobbled_amber", survivesExplosion())))),
                "random_sequence", "bygone:blocks/amber"));
        this.save("loot_table/blocks/amber_sand",
            object(
                "type", "minecraft:block",
                "pools", array(pool(1.0, alternatives(conditional("bygone:amber_sand", survivesExplosion())))),
                "random_sequence", "bygone:blocks/amber_sand"));
        this.save("loot_table/blocks/amberstone",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:amberstone", silkTouch()),
                            conditional("bygone:cobbled_amberstone", survivesExplosion())))),
                "random_sequence", "bygone:blocks/amberstone"));
        this.save("loot_table/blocks/ancient_leaves",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(
                            conditional("bygone:ancient_leaves",
                                object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                            conditional("bygone:ancient_sapling", survivesExplosion(),
                                object(
                                    "chances", array(0.05, 0.0625, 0.083333336, 0.1),
                                    "condition", "minecraft:table_bonus", "enchantment", "minecraft:fortune")))),
                    when(
                        object(
                            "condition", "minecraft:inverted",
                            "term", object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                        object(
                            "type", "minecraft:item",
                            "conditions", array(
                                object(
                                    "chances", array(0.02, 0.022222223, 0.025, 0.033333335, 0.1),
                                    "condition", "minecraft:table_bonus", "enchantment", "minecraft:fortune")),
                            "functions", array(count(1.0, 2.0), explosionDecay()), "name", "minecraft:stick"))),
                "random_sequence", "bygone:blocks/ancient_leaves"));
        this.save("loot_table/blocks/angry_megalith_lantern",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:angry_megalith_lantern", silkTouch()),
                            conditional("bygone:angry_megalith_face", survivesExplosion())))),
                "random_sequence", "bygone:blocks/angry_megalith_lantern"));
        this.save("loot_table/blocks/big_beak_egg",
            object(
                "type", "minecraft:block",
                "pools", array(
                    object(
                        "rolls", 1, "conditions", array(survivesExplosion()),
                        "entries", array(
                            withFunctions("bygone:big_beak_egg",
                                object(
                                    "function", "minecraft:copy_state", "block", "bygone:big_beak_egg",
                                    "properties", array("variant"))))))));
        this.save("loot_table/blocks/breath_pod_plant",
            object(
                "type", "minecraft:block", "pools", array(when(survivesExplosion(), item("bygone:breath_pod"))),
                "random_sequence", "bygone:blocks/breath_pod"));
        this.save("loot_table/blocks/byslate",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:byslate", silkTouch()),
                            conditional("bygone:cobbled_byslate", survivesExplosion())))),
                "random_sequence", "bygone:blocks/byslate"));
        this.save("loot_table/blocks/bystone",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:bystone", silkTouch()),
                            conditional("bygone:cobbled_bystone", survivesExplosion())))),
                "random_sequence", "bygone:blocks/bystone"));
        this.save("loot_table/blocks/chantrelle",
            object(
                "type", "minecraft:block", "functions", array(explosionDecay()),
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:chantrelle", state("bygone:chantrelle", "age", "3")),
                            item("bygone:chantrelle_spores")))), "random_sequence", "bygone:blocks/chantrelle"));
        this.save("loot_table/blocks/claystone_farmland",
            object(
                "type", "minecraft:block", "pools", array(when(survivesExplosion(), item("bygone:claystone"))),
                "random_sequence", "bygone:blocks/claystone_farmland"));
        this.save("loot_table/blocks/cryptic_megalith_lantern",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:cryptic_megalith_lantern", silkTouch()),
                            conditional("bygone:cryptic_megalith_face", survivesExplosion())))),
                "random_sequence", "bygone:blocks/cryptic_megalith_lantern"));
        this.save("loot_table/blocks/embedded_chiseled_terraclaystone",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:embedded_chiseled_terraclaystone", silkTouch()),
                            object(
                                "type", "minecraft:alternatives",
                                "children", array(
                                    object(
                                        "type", "minecraft:item",
                                        "conditions", array(
                                            object(
                                                "chances", array(0.1, 0.14285715, 0.25, 1.0),
                                                "condition", "minecraft:table_bonus",
                                                "enchantment", "minecraft:fortune")),
                                        "functions", array(count(2.0, 5.0)), "name", "bygone:copper_nugget"),
                                    item("bygone:embedded_terraclaystone")),
                                "conditions", array(survivesExplosion()))))),
                "random_sequence", "bygone:blocks/embedded_chiseled_terraclaystone"));
        this.save("loot_table/blocks/glow_gourd_dango_wall",
            object(
                "type", "minecraft:block",
                "pools", array(when(survivesExplosion(), item("bygone:glow_gourd_dango"))),
                "random_sequence", "bygone:blocks/glow_gourd_dango_wall"));
        this.save("loot_table/blocks/hollow_megalith_lantern",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:hollow_megalith_lantern", silkTouch()),
                            conditional("bygone:hollow_megalith_face", survivesExplosion())))),
                "random_sequence", "bygone:blocks/hollow_megalith_lantern"));
        this.save("loot_table/blocks/lit_cracked_megalith_block",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:lit_cracked_megalith_block", silkTouch()),
                            conditional("bygone:cracked_megalith_block", survivesExplosion())))),
                "random_sequence", "bygone:blocks/lit_cracked_megalith_block"));
        this.save("loot_table/blocks/lithine_ore",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:lithine_ore", silkTouch()),
                            withFunctions("bygone:lithoplasm", count(4.0, 5.0),
                                object(
                                    "enchantment", "minecraft:fortune", "formula", "minecraft:uniform_bonus_count",
                                    "function", "minecraft:apply_bonus", "parameters", object("bonusMultiplier", 1)),
                                explosionDecay())))), "random_sequence", "bygone:blocks/lithine_ore"));
        this.save("loot_table/blocks/megalith_lantern",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:megalith_lantern", silkTouch()),
                            conditional("bygone:megalith_face", survivesExplosion())))),
                "random_sequence", "bygone:blocks/megalith_lantern"));
        this.save("loot_table/blocks/pillar_coral_block",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:pillar_coral_block", silkTouch()),
                            conditional("bygone:dead_pillar_coral_block", survivesExplosion())))),
                "random_sequence", "bygone:blocks/pillar_coral_block"));
        this.save("loot_table/blocks/plaga_crop",
            object(
                "type", "minecraft:block", "functions", array(explosionDecay()),
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:plaga", state("bygone:plaga_crop", "age", "7")),
                            item("bygone:plaga_seeds")))), "random_sequence", "bygone:blocks/plaga_crop"));
        this.save("loot_table/blocks/plaga_wall",
            object(
                "type", "minecraft:block", "pools", array(when(survivesExplosion(), item("bygone:plaga"))),
                "random_sequence", "bygone:blocks/plaga_wall"));
        this.save("loot_table/blocks/plasmic_lithine_ore",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:plasmic_lithine_ore", silkTouch()),
                            withFunctions("bygone:lithoplasm", count(3.0, 6.0),
                                object(
                                    "enchantment", "minecraft:fortune", "formula", "minecraft:uniform_bonus_count",
                                    "function", "minecraft:apply_bonus", "parameters", object("bonusMultiplier", 1)),
                                explosionDecay())))), "random_sequence", "bygone:blocks/plasmic_lithine_ore"));
        this.save("loot_table/blocks/potted_chantrelle",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:chantrelle_spores"))),
                "random_sequence", "bygone:blocks/potted_chantrelle"));
        this.save("loot_table/blocks/potted_lime_sagaria",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:lime_sagaria"))),
                "random_sequence", "bygone:blocks/lime_sagaria"));
        this.save("loot_table/blocks/potted_montsechia",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:montsechia"))),
                "random_sequence", "bygone:blocks/potted_montsechia"));
        this.save("loot_table/blocks/potted_moon_blossom",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:moon_blossom"))),
                "random_sequence", "bygone:blocks/potted_moon_blossom"));
        this.save("loot_table/blocks/potted_pink_sagaria",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:pink_sagaria"))),
                "random_sequence", "bygone:blocks/pink_sagaria"));
        this.save("loot_table/blocks/potted_purple_sagaria",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:purple_sagaria"))),
                "random_sequence", "bygone:blocks/purple_sagaria"));
        this.save("loot_table/blocks/potted_rose",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:rose"))), "random_sequence", "bygone:blocks/rose"));
        this.save("loot_table/blocks/potted_yellow_sagaria",
            object(
                "type", "minecraft:block",
                "pools", array(
                    when(survivesExplosion(), item("minecraft:flower_pot")),
                    when(survivesExplosion(), item("bygone:yellow_sagaria"))),
                "random_sequence", "bygone:blocks/yellow_sagaria"));
        this.save("loot_table/blocks/rugosa_coral_block",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:rugosa_coral_block", silkTouch()),
                            conditional("bygone:dead_rugosa_coral_block", survivesExplosion())))),
                "random_sequence", "bygone:blocks/rugosa_coral_block"));
        this.save("loot_table/blocks/sable_branch_plant",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(
                            conditional("bygone:sable_branch",
                                object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                            conditional("bygone:sable_branch",
                                object(
                                    "chances", array(0.33, 0.55, 0.77, 1.0), "condition", "minecraft:table_bonus",
                                    "enchantment", "minecraft:fortune"))))),
                "random_sequence", "bygone:blocks/sable_branch_plant"));
        this.save("loot_table/blocks/sable_grass_plant",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(
                            conditional("bygone:sable_grass",
                                object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                            conditional("bygone:sable_grass",
                                object(
                                    "chances", array(0.33, 0.55, 0.77, 1.0), "condition", "minecraft:table_bonus",
                                    "enchantment", "minecraft:fortune"))))),
                "random_sequence", "bygone:blocks/sable_grass_plant"));
        this.save("loot_table/blocks/sable_leaves",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(
                            conditional("bygone:sable_leaves",
                                object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                            conditional("bygone:sable_sapling", survivesExplosion(),
                                object(
                                    "chances", array(0.05, 0.0625, 0.083333336, 0.1),
                                    "condition", "minecraft:table_bonus", "enchantment", "minecraft:fortune")))),
                    when(
                        object(
                            "condition", "minecraft:inverted",
                            "term", object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                        object(
                            "type", "minecraft:item",
                            "conditions", array(
                                object(
                                    "chances", array(0.02, 0.022222223, 0.025, 0.033333335, 0.1),
                                    "condition", "minecraft:table_bonus", "enchantment", "minecraft:fortune")),
                            "functions", array(count(1.0, 2.0), explosionDecay()), "name", "minecraft:stick"))),
                "random_sequence", "bygone:blocks/sable_leaves"));
        this.save("loot_table/blocks/sable_nut",
            object(
                "type", "minecraft:block", "functions", array(explosionDecay()),
                "pools", array(
                    pool(1,
                        alternatives(
                            object(
                                "type", "minecraft:item", "conditions", array(state("bygone:sable_nut", "age", "3")),
                                "functions", array(
                                    count(1.0, 3.0),
                                    object(
                                        "enchantment", "minecraft:fortune",
                                        "formula", "minecraft:uniform_bonus_count",
                                        "function", "minecraft:apply_bonus",
                                        "parameters", object("bonusMultiplier", 1)),
                                    object("function", "minecraft:limit_count", "limit", object("max", 9.0)),
                                    explosionDecay()), "name", "bygone:sable_nut"))),
                    when(state("bygone:sable_nut", "age", "3"))), "random_sequence", "bygone:blocks/sable_nut"));
        this.save("loot_table/blocks/shelf_mold",
            object(
                "type", "minecraft:block",
                "pools", array(
                    object(
                        "bonus_rolls", 0.0,
                        "conditions", array(
                            state("bygone:shelf_mold", "half", "lower"),
                            object(
                                "condition", "minecraft:location_check", "offsetY", 1,
                                "predicate", object(
                                    "block", object("blocks", "bygone:shelf_mold", "state", object("half", "upper"))))),
                        "entries", array(
                            alternatives(
                                object(
                                    "type", "minecraft:item", "conditions", array(shears()),
                                    "functions", array(count(2.0)), "name", "bygone:shelf_mold"),
                                conditional("minecraft:wheat_seeds", survivesExplosion(),
                                    object("chance", 0.125, "condition", "minecraft:random_chance")))), "rolls", 1.0),
                    object(
                        "bonus_rolls", 0.0,
                        "conditions", array(
                            state("bygone:shelf_mold", "half", "upper"),
                            object(
                                "condition", "minecraft:location_check", "offsetY", -1,
                                "predicate", object(
                                    "block", object("blocks", "bygone:shelf_mold", "state", object("half", "lower"))))),
                        "entries", array(
                            alternatives(
                                object(
                                    "type", "minecraft:item", "conditions", array(shears()),
                                    "functions", array(count(2.0)), "name", "bygone:shelf_mold"))), "rolls", 1.0)),
                "random_sequence", "bygone:blocks/shelf_mold"));
        this.save("loot_table/blocks/suspicious_umber",
            object("type", "minecraft:block", "random_sequence", "bygone:blocks/suspicious_amber_sand"));
        this.save("loot_table/blocks/tabulata_coral_block",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:tabulata_coral_block", silkTouch()),
                            conditional("bygone:dead_tabulata_coral_block", survivesExplosion())))),
                "random_sequence", "bygone:blocks/tabulata_coral_block"));
        this.save("loot_table/blocks/tall_umbral_grass",
            object(
                "type", "minecraft:block",
                "pools", array(
                    object(
                        "bonus_rolls", 0.0,
                        "conditions", array(
                            state("bygone:tall_umbral_grass", "half", "lower"),
                            object(
                                "condition", "minecraft:location_check", "offsetY", 1,
                                "predicate", object(
                                    "block", object("blocks", "bygone:tall_umbral_grass", "state", object("half", "upper"))))),
                        "entries", array(
                            alternatives(
                                object(
                                    "type", "minecraft:item", "conditions", array(shears()),
                                    "functions", array(count(2.0)), "name", "bygone:umbral_grass"),
                                conditional("minecraft:wheat_seeds", survivesExplosion(),
                                    object("chance", 0.125, "condition", "minecraft:random_chance")))), "rolls", 1.0),
                    object(
                        "bonus_rolls", 0.0,
                        "conditions", array(
                            state("bygone:tall_umbral_grass", "half", "upper"),
                            object(
                                "condition", "minecraft:location_check", "offsetY", -1,
                                "predicate", object(
                                    "block", object("blocks", "bygone:tall_umbral_grass", "state", object("half", "lower"))))),
                        "entries", array(
                            alternatives(
                                object(
                                    "type", "minecraft:item", "conditions", array(shears()),
                                    "functions", array(count(2.0)), "name", "bygone:umbral_grass"),
                                conditional("minecraft:wheat_seeds", survivesExplosion(),
                                    object("chance", 0.125, "condition", "minecraft:random_chance")))), "rolls", 1.0)),
                "random_sequence", "bygone:blocks/tall_umbral_grass"));
        this.save("loot_table/blocks/thamnopora_coral_block",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:thamnopora_coral_block", silkTouch()),
                            conditional("bygone:dead_thamnopora_coral_block", survivesExplosion())))),
                "random_sequence", "bygone:blocks/thamnopora_coral_block"));
        this.save("loot_table/blocks/thorny_sable_branch_plant",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(
                            conditional("bygone:thorny_sable_branch",
                                object("condition", "minecraft:any_of", "terms", array(shears(), silkTouch()))),
                            conditional("bygone:thorny_sable_branch",
                                object(
                                    "chances", array(0.33, 0.55, 0.77, 1.0), "condition", "minecraft:table_bonus",
                                    "enchantment", "minecraft:fortune"))))),
                "random_sequence", "bygone:blocks/thorny_sable_branch_plant"));
        this.save("loot_table/blocks/umbral_grass",
            object(
                "type", "minecraft:block",
                "pools", array(
                    pool(1.0,
                        alternatives(conditional("bygone:umbral_grass", shears()),
                            object(
                                "type", "minecraft:item",
                                "conditions", array(object("chance", 0.125, "condition", "minecraft:random_chance")),
                                "functions", array(
                                    object(
                                        "enchantment", "minecraft:fortune",
                                        "formula", "minecraft:uniform_bonus_count",
                                        "function", "minecraft:apply_bonus",
                                        "parameters", object("bonusMultiplier", 2)), explosionDecay()),
                                "name", "bygone:amaranth_seeds")))), "random_sequence", "bygone:blocks/umbral_grass"));
        this.save("loot_table/blocks/wriggling_soil",
            object("type", "minecraft:block", "pools", array(when(survivesExplosion(), item("bygone:umbral_soil")))));
    }

    private void archaeology() {
        this.sequenced("archaeology/amber_ruins_rare", "archaeology",
            pool(1.0, item("minecraft:burn_pottery_sherd"), item("minecraft:danger_pottery_sherd"),
                item("minecraft:friend_pottery_sherd"), item("minecraft:heart_pottery_sherd"),
                item("minecraft:heartbreak_pottery_sherd"), item("minecraft:howl_pottery_sherd"),
                item("minecraft:sheaf_pottery_sherd"), item("minecraft:wayfinder_armor_trim_smithing_template"),
                item("minecraft:raiser_armor_trim_smithing_template"),
                item("minecraft:shaper_armor_trim_smithing_template"),
                item("minecraft:host_armor_trim_smithing_template"), item("minecraft:music_disc_relic")));
        this.sequenced("archaeology/sunken_ruins", "archaeology",
            pool(1.0, item("minecraft:raw_copper", 2), item("minecraft:raw_gold", 2),
                item("minecraft:raw_iron", 2), item("minecraft:raw_iron", 2), item("minecraft:coal"),
                item("minecraft:charcoal"), item("bygone:shellstone_bricks"), item("bygone:murky_pottery_sherd"),
                item("bygone:shellstone_dogu"), item("minecraft:lead")));
        this.sequenced("archaeology/village_underhang", "archaeology",
            pool(1.0, item("minecraft:raw_copper", 2), item("minecraft:raw_gold", 2),
                item("minecraft:raw_iron", 2), item("minecraft:raw_iron", 2), item("bygone:amaranth_seeds"),
                item("bygone:ancient_hanging_sign"), item("minecraft:coal"), item("minecraft:charcoal"),
                item("bygone:claystone_bricks"), item("bygone:beak_pottery_sherd"), item("bygone:ancient_dogu"),
                item("bygone:painted_dogu"), item("minecraft:lead"), item("bygone:music_disc_shuffle")));
        this.vanilla("archaeology/desert_pyramid", "archaeology",
            pool(1.0, item("minecraft:archer_pottery_sherd"), item("minecraft:miner_pottery_sherd"),
                item("minecraft:prize_pottery_sherd"), item("minecraft:skull_pottery_sherd"),
                item("minecraft:diamond"), item("minecraft:tnt"), item("minecraft:gunpowder"),
                item("minecraft:emerald"), item("bygone:arcane_core")));
        this.vanilla("archaeology/desert_well", "archaeology",
            pool(1.0, item("minecraft:arms_up_pottery_sherd", 2), item("minecraft:brewer_pottery_sherd", 2),
                item("minecraft:brick"), item("minecraft:emerald"), item("minecraft:stick"),
                item("bygone:arcane_core"),
                withFunctions("minecraft:suspicious_stew",
                    object(
                        "effects", array(
                            object("type", "minecraft:night_vision", "duration", uniform(7.0, 10.0)),
                            object("type", "minecraft:jump_boost", "duration", uniform(7.0, 10.0)),
                            object("type", "minecraft:weakness", "duration", uniform(6.0, 8.0)),
                            object("type", "minecraft:blindness", "duration", uniform(5.0, 7.0)),
                            object("type", "minecraft:poison", "duration", uniform(10.0, 20.0)),
                            object("type", "minecraft:saturation", "duration", uniform(7.0, 10.0))),
                        "function", "minecraft:set_stew_effect"))));
        this.vanilla("archaeology/ocean_ruin_cold", "archaeology",
            pool(1.0, item("minecraft:blade_pottery_sherd"), item("minecraft:explorer_pottery_sherd"),
                item("minecraft:mourner_pottery_sherd"), item("minecraft:plenty_pottery_sherd"),
                item("minecraft:iron_axe"), item("minecraft:emerald", 2), item("minecraft:wheat", 2),
                item("minecraft:wooden_hoe", 2), item("minecraft:coal", 2), item("minecraft:gold_nugget", 2),
                item("bygone:arcane_core")));
        this.vanilla("archaeology/ocean_ruin_warm", "archaeology",
            pool(1.0, item("minecraft:angler_pottery_sherd"), item("minecraft:shelter_pottery_sherd"),
                item("minecraft:snort_pottery_sherd"), item("minecraft:sniffer_egg"), item("minecraft:iron_axe"),
                item("minecraft:emerald", 2), item("minecraft:wheat", 2), item("minecraft:wooden_hoe", 2),
                item("minecraft:coal", 2), item("minecraft:gold_nugget", 2), item("bygone:arcane_core")));
        this.vanilla("archaeology/trail_ruins_rare", "archaeology",
            pool(1.0, item("minecraft:burn_pottery_sherd"), item("minecraft:danger_pottery_sherd"),
                item("minecraft:friend_pottery_sherd"), item("minecraft:heart_pottery_sherd"),
                item("minecraft:heartbreak_pottery_sherd"), item("minecraft:howl_pottery_sherd"),
                item("minecraft:sheaf_pottery_sherd"), item("minecraft:wayfinder_armor_trim_smithing_template"),
                item("minecraft:raiser_armor_trim_smithing_template"),
                item("minecraft:shaper_armor_trim_smithing_template"),
                item("minecraft:host_armor_trim_smithing_template"), item("minecraft:music_disc_relic"),
                item("bygone:gear_bag"), item("bygone:ancient_hook"), item("bygone:arcane_core")));
    }

    private void chests() {
        this.sequenced("chests/abandoned_farm_shelfhollow", "chest",
            pool(uniform(3.0, 8.0), withFunctions("minecraft:coal", 20, count(1.0, 3.0)),
                item("bygone:shelf_roots", 5), item("bygone:shelf_sprouts", 5), item("bygone:gear_bag", 1),
                withFunctions("minecraft:mushroom_stew", 10, count(1.0, 2.0)),
                withFunctions("bygone:amaranth_seeds", 10, count(1.0, 5.0)),
                withFunctions("bygone:plaga", 10, count(1.0, 2.0)),
                withFunctions("bygone:plaga_seeds", 10, count(1.0, 3.0)),
                withFunctions("minecraft:red_mushroom", 2, count(1.0, 2.0)),
                withFunctions("minecraft:brown_mushroom", 2, count(1.0, 2.0)),
                withFunctions("bygone:shelf_mycelium", count(1.0, 2.0)), item("minecraft:bucket"),
                item("bygone:ancient_sprinkler"), item("bygone:ancient_hook")));
        this.sequenced("chests/abandoned_farm_underhang", "chest",
            pool(uniform(3.0, 8.0), withFunctions("minecraft:iron_nugget", count(1.0, 3.0)),
                item("minecraft:short_grass", 5), item("minecraft:tall_grass", 5), item("bygone:gear_bag", 1),
                withFunctions("bygone:amaranth_loaf", 10, count(1.0, 4.0)),
                withFunctions("bygone:amaranth_seeds", 10, count(1.0, 5.0)),
                withFunctions("bygone:plaga", 10, count(1.0, 2.0)),
                withFunctions("bygone:plaga_seeds", 10, count(1.0, 3.0)),
                withFunctions("bygone:verdigris_scrap", 2, count(1.0, 2.0)),
                withFunctions("bygone:exotic_plumage", 10, count(1.0, 2.0)), item("minecraft:saddle"),
                withFunctions("bygone:glow_gourd_dango", count(1.0, 2.0)), item("minecraft:bucket"),
                item("bygone:ancient_sprinkler"), item("bygone:ancient_hook"), item("bygone:whirliweed_bundle")));
        this.sequenced("chests/abandoned_mineshaft", "chest",
            pool(1.0, item("minecraft:golden_apple", 20),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse"))),
                item("minecraft:enchanted_golden_apple"), item("bygone:verdigris_scrap"), item("bygone:gear_bag"),
                item("bygone:ancient_hook"), item("minecraft:name_tag", 30),
                withFunctions("minecraft:book", 10,
                    object("function", "minecraft:enchant_randomly", "options", "#minecraft:on_random_loot")),
                item("minecraft:iron_pickaxe", 5), object("type", "minecraft:empty", "weight", 5)),
            pool(uniform(2.0, 4.0), withFunctions("minecraft:iron_ingot", 10, count(1.0, 5.0)),
                withFunctions("minecraft:copper_ingot", 5, count(1.0, 3.0)),
                withFunctions("minecraft:coal", 10, count(3.0, 8.0)),
                withFunctions("bygone:glow_gourd_soup", 15, count(0.0, 1.0)),
                withFunctions("bygone:glow_gourd_beige_slice", 15, count(3.0, 6.0)),
                withFunctions("bygone:glow_gourd_mauve_slice", 10, count(2.0, 4.0)),
                withFunctions("bygone:glow_gourd_verdant_slice", 10, count(2.0, 4.0))),
            pool(3.0, withFunctions("minecraft:rail", 20, count(4.0, 8.0)),
                withFunctions("minecraft:powered_rail", 5, count(1.0, 4.0)),
                withFunctions("minecraft:detector_rail", 5, count(1.0, 4.0)),
                withFunctions("minecraft:activator_rail", 5, count(1.0, 4.0)),
                withFunctions("bygone:amaranth_seeds", 15, count(4.0, 16.0)),
                withFunctions("bygone:glow_gourd_dango", 10, count(1.0, 16.0))));
        this.sequenced("chests/abandoned_site_underhang/common", "chest",
            pool(uniform(4, 6), withFunctions("minecraft:iron_nugget", 1, count(9, 27)),
                withFunctions("minecraft:stick", 1, count(2, 8)), item("bygone:bale_block", 1),
                withFunctions("bygone:amaranth_grain", 1, count(3, 9)),
                withFunctions("bygone:amaranth_loaf", 1, count(2, 8)),
                withFunctions("bygone:ancient_sapling", 1, count(1, 3)), item("minecraft:saddle", 1),
                withFunctions("bygone:glow_gourd_dango", 1, count(1, 2)), item("bygone:glow_gourd_soup", 1),
                withFunctions("bygone:glow_gourd_beige_slice", 1, count(1, 4)), item("bygone:gear_bag", 1),
                withFunctions("bygone:glow_gourd_mauve_slice", 1, count(1, 4)),
                withFunctions("bygone:glow_gourd_verdant_slice", 1, count(1, 4)), item("bygone:ancient_sign", 1),
                withFunctions("bygone:ancient_log", 1, count(1, 12)),
                withFunctions("bygone:claystone", 1, count(1, 16)),
                withFunctions("bygone:claystone_bricks", 1, count(1, 8))),
            pool(1, table("bygone:chests/abandoned_site_underhang/rare", 5)));
        this.sequenced("chests/abandoned_site_underhang/rare", "chest",
            pool(uniform(3, 5), withFunctions("bygone:verdigris_block", 1, count(binomial(4, 0.25))),
                item("bygone:pristine_verdigris_cog"),
                withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.5))),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(36, 0.9))),
                withFunctions("minecraft:iron_block", 1, count(binomial(6, 0.5))),
                withFunctions("bygone:exotic_arrow", 1, count(1, 48)),
                withFunctions("bygone:ancient_log", 2, count(binomial(64, 0.95))), item("bygone:ancient_hook", 2),
                item("bygone:verdigris_blade", 2), item("bygone:verdigris_bow", 2),
                item("bygone:iron_beak_armor", 1), item("bygone:gold_beak_armor", 1),
                item("bygone:diamond_beak_armor", 1), item("bygone:music_disc_shuffle", 1),
                item("bygone:whirliweed_bundle", 1), item("bygone:malicious_war_horn", 1),
                item("bygone:gear_bag", 1),
                withFunctions("minecraft:book", 1,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse")))));
        this.sequenced("chests/amber_pyramid", "chest",
            pool(uniform(2.0, 4.0), item("bygone:verdigris_scrap"), item("bygone:ancient_hook"),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse"))),
                withFunctions("minecraft:iron_ingot", 15, count(1.0, 5.0)),
                withFunctions("minecraft:gold_ingot", 15, count(2.0, 7.0)),
                withFunctions("minecraft:copper_ingot", 15, count(1.0, 3.0)),
                withFunctions("minecraft:bone", 25, count(4.0, 6.0)),
                withFunctions("minecraft:spider_eye", 25, count(1.0, 3.0)),
                withFunctions("minecraft:rotten_flesh", 25, count(3.0, 7.0)), item("minecraft:saddle", 20),
                item("bygone:gold_beak_armor", 10), item("bygone:iron_beak_armor", 15),
                item("bygone:diamond_beak_armor", 5),
                withFunctions("minecraft:book", 20,
                    object("function", "minecraft:enchant_randomly", "options", "#minecraft:on_random_loot")),
                item("minecraft:golden_apple", 20), item("minecraft:enchanted_golden_apple", 2),
                object("type", "minecraft:empty", "weight", 15)),
            pool(4.0, withFunctions("minecraft:bone", 10, count(1.0, 8.0)),
                withFunctions("minecraft:gunpowder", 10, count(1.0, 8.0)),
                withFunctions("minecraft:rotten_flesh", 10, count(1.0, 8.0)),
                withFunctions("minecraft:string", 10, count(1.0, 8.0)),
                withFunctions("bygone:amber_sand", 10, count(1.0, 8.0))),
            pool(1.0, object("type", "minecraft:empty", "weight", 6),
                withFunctions("minecraft:dune_armor_trim_smithing_template", count(2.0))));
        this.sequenced("chests/blemished_tower_overworld", "chest",
            object(
                "bonus_rolls", 1,
                "entries", array(
                    item("bygone:amaranth_loaf", 1), item("bygone:amaranth_grain", 2),
                    withFunctions("minecraft:book", 2,
                        object(
                            "function", "minecraft:enchant_randomly",
                            "options", array(
                                "bygone:famine_curse", "bygone:leeching", "bygone:siphoning",
                                "bygone:suffocating_curse"))),
                    withFunctions("bygone:amaranth_seeds", 10, count(1, 7)),
                    withFunctions("minecraft:paper", 10, count(1, 5)), item("minecraft:book"),
                    item("bygone:gear_bag"), item("minecraft:feather"),
                    withFunctions("minecraft:emerald", 2, count(1, 4)),
                    withFunctions("minecraft:cracked_stone_bricks", 5, count(1, 2)),
                    withFunctions("minecraft:rotten_flesh", 5, count(5, 24)),
                    withFunctions("minecraft:moss_block", 7, count(1, 4)),
                    withFunctions("minecraft:bone", 6, count(5, 24)),
                    withFunctions("minecraft:stone_axe", 2, count(1),
                        object("add", false, "damage", uniform(0.15, 0.8), "function", "minecraft:set_damage")),
                    withFunctions("minecraft:stone_pickaxe", 2, count(1),
                        object("add", false, "damage", uniform(0.15, 0.8), "function", "minecraft:set_damage")),
                    withFunctions("minecraft:stone_shovel", 2, count(1),
                        object("add", false, "damage", uniform(0.15, 0.8), "function", "minecraft:set_damage")),
                    withFunctions("minecraft:stone_hoe", 2, count(1),
                        object("add", false, "damage", uniform(0.15, 0.8), "function", "minecraft:set_damage")),
                    withFunctions("minecraft:stone_sword", 2, count(1),
                        object("add", false, "damage", uniform(0.15, 0.8), "function", "minecraft:set_damage")),
                    item("bygone:ancient_sprinkler"), item("bygone:verdigris_scrap"), item("bygone:ancient_hook")),
                "rolls", uniform(4, 10)));
        this.sequenced("chests/great_trail_ruins/common", "chest",
            pool(uniform(4, 6), withFunctions("minecraft:iron_nugget", 1, count(9, 27)),
                withFunctions("minecraft:stick", 1, count(2, 8)), item("bygone:bale_block", 1),
                withFunctions("bygone:amaranth_grain", 1, count(3, 9)),
                withFunctions("bygone:amaranth_loaf", 1, count(2, 8)),
                withFunctions("bygone:ancient_sapling", 1, count(1, 3)), item("minecraft:saddle", 1),
                withFunctions("bygone:glow_gourd_dango", 1, count(1, 2)), item("bygone:glow_gourd_soup", 1),
                withFunctions("bygone:glow_gourd_beige_slice", 1, count(1, 4)), item("bygone:gear_bag", 1),
                withFunctions("bygone:glow_gourd_mauve_slice", 1, count(1, 4)),
                withFunctions("bygone:glow_gourd_verdant_slice", 1, count(1, 4)), item("bygone:ancient_sign", 1),
                withFunctions("bygone:ancient_log", 1, count(1, 12)),
                withFunctions("bygone:claystone", 1, count(1, 16)),
                withFunctions("bygone:claystone_bricks", 1, count(1, 8))),
            pool(1, table("bygone:chests/great_trail_ruins/rare", 5)));
        this.sequenced("chests/great_trail_ruins/rare", "chest",
            pool(uniform(3, 5), withFunctions("bygone:verdigris_block", 1, count(binomial(4, 0.25))),
                item("bygone:pristine_verdigris_cog"),
                withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.5))),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(36, 0.9))),
                withFunctions("minecraft:iron_block", 1, count(binomial(6, 0.5))),
                withFunctions("bygone:exotic_arrow", 1, count(1, 48)),
                withFunctions("bygone:ancient_log", 2, count(binomial(64, 0.95))), item("bygone:ancient_hook", 2),
                item("bygone:verdigris_blade", 2), item("bygone:verdigris_bow", 2),
                item("bygone:iron_beak_armor", 1), item("bygone:gold_beak_armor", 1),
                item("bygone:diamond_beak_armor", 1), item("bygone:music_disc_shuffle", 1),
                item("bygone:whirliweed_bundle", 1), item("bygone:malicious_war_horn", 1),
                item("bygone:gear_bag", 1),
                withFunctions("minecraft:book", 1,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse")))));
        this.loot("chests/sewer_amphora", "chest",
            pool(uniform(1, 6), withFunctions("bygone:amphora", 8, count(1, 8)),
                withFunctions("bygone:black_amphora", 8, count(1, 8)),
                withFunctions("bygone:blue_amphora", 8, count(1, 8)),
                withFunctions("bygone:cyan_amphora", 8, count(1, 8)),
                withFunctions("bygone:gray_amphora", 8, count(1, 8)),
                withFunctions("bygone:green_amphora", 8, count(1, 8)),
                withFunctions("bygone:light_blue_amphora", 8, count(1, 8)),
                withFunctions("bygone:light_gray_amphora", 8, count(1, 8)),
                withFunctions("bygone:lime_amphora", 8, count(1, 8)),
                withFunctions("bygone:magenta_amphora", 8, count(1, 8)),
                withFunctions("bygone:orange_amphora", 8, count(1, 8)),
                withFunctions("bygone:pink_amphora", 8, count(1, 8)),
                withFunctions("bygone:purple_amphora", 8, count(1, 8)),
                withFunctions("bygone:red_amphora", 8, count(1, 8)),
                withFunctions("bygone:white_amphora", 8, count(1, 8)),
                withFunctions("bygone:yellow_amphora", 8, count(1, 8))));
        this.loot("chests/sewer_common", "chest",
            pool(uniform(3, 6), withFunctions("bygone:ancient_vines", 8, count(1, 8)),
                withFunctions("minecraft:moss_block", 7, count(4, 16)),
                withFunctions("minecraft:honeycomb", 7, count(1, 16)),
                withFunctions("minecraft:waxed_oxidized_cut_copper", 6, count(1, 8)),
                withFunctions("minecraft:stone_axe", 2, count(1),
                    object("add", false, "damage", uniform(0.25, 0.8), "function", "minecraft:set_damage")),
                withFunctions("minecraft:iron_axe", count(1),
                    object("add", false, "damage", uniform(0.4, 0.9), "function", "minecraft:set_damage"),
                    object("function", "minecraft:enchant_randomly", "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:copper_ingot", 5, count(1, 4)), item("bygone:gold_beak_armor", 10),
                item("bygone:iron_beak_armor", 15), item("bygone:diamond_beak_armor", 5), item("bygone:gear_bag"),
                item("bygone:verdigris_scrap"), item("bygone:verdigris_bow"), item("bygone:verdigris_blade"),
                item("bygone:ancient_hook"), item("bygone:ancient_sprinkler"), item("bygone:echo_gong"),
                item("bygone:pristine_verdigris_cog"),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse"))),
                withFunctions("bygone:blue_amphora", 1, count(1, 2)),
                withFunctions("bygone:cyan_amphora", 1, count(1, 2)),
                withFunctions("bygone:green_amphora", 1, count(1, 2)),
                withFunctions("bygone:light_blue_amphora", 1, count(1, 2)),
                withFunctions("bygone:lime_amphora", 1, count(1, 2))));
        this.sequenced("chests/sunken_ruins/common", "chest",
            pool(uniform(2, 8), withFunctions("minecraft:coal", 10, count(1, 4)),
                withFunctions("bygone:amoeba_gel", 12, count(2, 4)),
                withFunctions("bygone:glow_chitin", 8, count(1, 3)),
                withFunctions("minecraft:iron_nugget", 10, count(1, 3)), item("bygone:coelacanth"),
                item("bygone:primordial_fish"), withFunctions("bygone:amaranth_grain", 10, count(2, 3))),
            pool(1, item("minecraft:nautilus_shell"),
                withFunctions("minecraft:book", 5,
                    object("function", "minecraft:enchant_randomly", "options", "#minecraft:on_random_loot")),
                item("minecraft:name_tag"), item("minecraft:saddle"),
                withFunctions("minecraft:fishing_rod", 5,
                    object("function", "minecraft:enchant_randomly", "options", "#minecraft:on_random_loot"))),
            pool(1, table("bygone:chests/sunken_ruins/rare", 5)));
        this.sequenced("chests/sunken_ruins/rare", "chest",
            pool(uniform(1, 2), withFunctions("bygone:verdigris_block", 1, count(binomial(4, 0.25))),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse"))),
                withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.5))),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(36, 0.9))),
                withFunctions("minecraft:iron_block", 1, count(binomial(6, 0.5))), item("bygone:ancient_hook", 2),
                item("bygone:verdigris_blade", 2), item("bygone:verdigris_bow", 2), item("bygone:gear_bag", 1),
                item("bygone:iron_beak_armor", 1), item("bygone:gold_beak_armor", 1),
                item("bygone:diamond_beak_armor", 1), item("bygone:bucket_o_baitworms", 1),
                item("bygone:carapace_greaves", 1), item("bygone:music_disc_under", 1),
                item("bygone:breath_pod", 1)));
        this.sequenced("chests/underground_house/common", "chest",
            pool(uniform(2, 8), withFunctions("bygone:ancient_log", 2, count(1, 8)),
                withFunctions("bygone:sable_log", 2, count(1, 8)),
                withFunctions("minecraft:coal", 10, count(1, 4)),
                withFunctions("bygone:amaranth_loaf", 2, count(7, 21)),
                withFunctions("bygone:glow_gourd_soup", 2, count(1, 3)),
                withFunctions("bygone:glow_gourd_dango", 2, count(1, 8)),
                withFunctions("minecraft:iron_nugget", 10, count(1, 3)),
                withFunctions("bygone:amaranth_grain", 10, count(2, 3))),
            pool(1, item("minecraft:name_tag"), item("minecraft:saddle")),
            pool(1, table("bygone:chests/underground_house/rare", 5)));
        this.sequenced("chests/underground_house/rare", "chest",
            pool(uniform(1, 2), withFunctions("bygone:verdigris_block", 1, count(binomial(4, 0.25))),
                item("bygone:pristine_verdigris_cog"),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse"))),
                withFunctions("bygone:exotic_arrow", 1, count(32, 48)),
                withFunctions("bygone:lithoplasm", 1, count(binomial(16, 0.75))),
                withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.5))),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(36, 0.9))),
                withFunctions("minecraft:iron_block", 1, count(binomial(6, 0.5))), item("bygone:ancient_hook", 1),
                item("bygone:verdigris_blade", 1), item("bygone:verdigris_bow", 1), item("bygone:gear_bag", 1),
                item("bygone:iron_beak_armor", 1), item("bygone:gold_beak_armor", 1),
                item("bygone:diamond_beak_armor", 1), item("bygone:music_disc_under", 1),
                item("bygone:whirliweed_bundle", 1), item("bygone:malicious_war_horn", 1)));
        this.loot("chests/village_sable/amphora", "chest",
            pool(uniform(1, 3), withFunctions("bygone:amphora", 8, count(1, 8)),
                withFunctions("bygone:black_amphora", 8, count(1, 8)),
                withFunctions("bygone:blue_amphora", 8, count(1, 8)),
                withFunctions("bygone:cyan_amphora", 8, count(1, 8)),
                withFunctions("bygone:gray_amphora", 8, count(1, 8)),
                withFunctions("bygone:green_amphora", 8, count(1, 8)),
                withFunctions("bygone:light_blue_amphora", 8, count(1, 8)),
                withFunctions("bygone:light_gray_amphora", 8, count(1, 8)),
                withFunctions("bygone:lime_amphora", 8, count(1, 8)),
                withFunctions("bygone:magenta_amphora", 8, count(1, 8)),
                withFunctions("bygone:orange_amphora", 8, count(1, 8)),
                withFunctions("bygone:pink_amphora", 8, count(1, 8)),
                withFunctions("bygone:purple_amphora", 8, count(1, 8)),
                withFunctions("bygone:red_amphora", 8, count(1, 8)),
                withFunctions("bygone:white_amphora", 8, count(1, 8)),
                withFunctions("bygone:yellow_amphora", 8, count(1, 8))));
        this.sequenced("chests/village_sable/center", "chest",
            pool(uniform(2, 4), withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.333))),
                withFunctions("bygone:verdigris_scrap", 1, count(binomial(8, 0.666))),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(27, 0.8))),
                withFunctions("minecraft:iron_block", 1, count(binomial(3, 0.75))),
                withFunctions("bygone:sable_nut_block", 1, count(2, 6)),
                withFunctions("bygone:amaranth_loaf", 2, count(7, 21)),
                withFunctions("bygone:glow_gourd_dango", 2, count(2, 3)),
                withFunctions("bygone:glow_gourd_soup", 2, count(2, 3)),
                withFunctions("bygone:roasted_sable_nut", 1, count(9, 27)),
                withFunctions("bygone:roasted_sable_nut", 1, count(9, 27)),
                withFunctions("bygone:roasted_sable_nut", 1, count(9, 27)),
                withFunctions("bygone:sable_log", 2, count(16, 32)),
                withFunctions("bygone:plasmic_byslate_bricks", 2, count(8, 24)), item("bygone:gear_bag", 1),
                withFunctions("bygone:umbral_soil", 2, count(1, 16)), item("bygone:ancient_hook", 1),
                item("bygone:verdigris_blade", 1), item("bygone:verdigris_bow", 1),
                item("bygone:music_disc_under", 1), item("bygone:malicious_war_horn", 1),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse")))));
        this.sequenced("chests/village_sable/hut", "chest",
            pool(uniform(4, 6), withFunctions("minecraft:iron_nugget", 1, count(9, 27)),
                withFunctions("minecraft:stick", 1, count(2, 8)), item("bygone:sable_nut_block", 1),
                withFunctions("bygone:amaranth_grain", 1, count(2, 9)),
                withFunctions("bygone:amaranth_loaf", 1, count(1, 4)),
                withFunctions("bygone:amaranth_seeds", 1, count(1, 5)),
                withFunctions("bygone:chantrelle", 1, count(1, 4)),
                withFunctions("bygone:sable_sapling", 1, count(1, 3)), item("minecraft:saddle", 1),
                withFunctions("bygone:glow_gourd_dango", 1, count(1, 2)), item("bygone:glow_gourd_soup", 1),
                withFunctions("bygone:roasted_sable_nut", 1, count(1, 4)), item("bygone:gear_bag", 1),
                withFunctions("bygone:roasted_sable_nut", 1, count(1, 4)),
                withFunctions("bygone:roasted_sable_nut", 1, count(1, 4)), item("bygone:sable_sign", 1),
                withFunctions("bygone:sable_log", 1, count(1, 5)),
                withFunctions("bygone:claystone", 1, count(8, 16)), item("bygone:pristine_verdigris_cog"),
                withFunctions("bygone:plasmic_byslate_bricks", 1, count(4, 12))));
        this.sequenced("chests/village_sable/treasure", "chest",
            pool(uniform(3, 5), withFunctions("bygone:verdigris_block", 1, count(binomial(4, 0.25))),
                withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.5))),
                item("bygone:pristine_verdigris_cog"),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(36, 0.9))),
                withFunctions("minecraft:iron_block", 1, count(binomial(6, 0.5))),
                withFunctions("bygone:exotic_arrow", 1, count(32, 48)),
                withFunctions("bygone:lithoplasm", 1, count(binomial(16, 0.75))),
                withFunctions("bygone:sable_log", 2, count(binomial(64, 0.95))), item("bygone:ancient_hook", 2),
                item("bygone:verdigris_blade", 2), item("bygone:verdigris_bow", 2),
                item("bygone:iron_beak_armor", 1), item("bygone:gold_beak_armor", 1),
                item("bygone:diamond_beak_armor", 1), item("bygone:music_disc_under", 1),
                item("bygone:malicious_war_horn", 1), item("bygone:gear_bag", 1),
                withFunctions("minecraft:book", 1,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse")))));
        this.loot("chests/village_underhang/amphora", "chest",
            pool(uniform(1, 3), withFunctions("bygone:amphora", 8, count(1, 8)),
                withFunctions("bygone:black_amphora", 8, count(1, 8)),
                withFunctions("bygone:blue_amphora", 8, count(1, 8)),
                withFunctions("bygone:cyan_amphora", 8, count(1, 8)),
                withFunctions("bygone:gray_amphora", 8, count(1, 8)),
                withFunctions("bygone:green_amphora", 8, count(1, 8)),
                withFunctions("bygone:light_blue_amphora", 8, count(1, 8)),
                withFunctions("bygone:light_gray_amphora", 8, count(1, 8)),
                withFunctions("bygone:lime_amphora", 8, count(1, 8)),
                withFunctions("bygone:magenta_amphora", 8, count(1, 8)),
                withFunctions("bygone:orange_amphora", 8, count(1, 8)),
                withFunctions("bygone:pink_amphora", 8, count(1, 8)),
                withFunctions("bygone:purple_amphora", 8, count(1, 8)),
                withFunctions("bygone:red_amphora", 8, count(1, 8)),
                withFunctions("bygone:white_amphora", 8, count(1, 8)),
                withFunctions("bygone:yellow_amphora", 8, count(1, 8))));
        this.sequenced("chests/village_underhang/center", "chest",
            pool(uniform(2, 4), withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.333))),
                withFunctions("bygone:verdigris_scrap", 1, count(binomial(8, 0.666))),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(27, 0.8))),
                withFunctions("minecraft:iron_block", 1, count(binomial(3, 0.75))),
                withFunctions("bygone:bale_block", 1, count(2, 6)),
                withFunctions("bygone:amaranth_loaf", 2, count(7, 21)),
                withFunctions("bygone:glow_gourd_dango", 2, count(2, 3)),
                withFunctions("bygone:glow_gourd_soup", 2, count(2, 3)),
                withFunctions("bygone:glow_gourd_beige_slice", 1, count(9, 27)),
                withFunctions("bygone:glow_gourd_mauve_slice", 1, count(9, 27)),
                withFunctions("bygone:glow_gourd_verdant_slice", 1, count(9, 27)),
                withFunctions("bygone:ancient_log", 2, count(16, 32)),
                withFunctions("bygone:claystone_bricks", 2, count(8, 24)), item("bygone:gear_bag", 1),
                withFunctions("bygone:claystone", 2, count(16, 32)), item("bygone:ancient_hook", 1),
                item("bygone:verdigris_blade", 1), item("bygone:verdigris_bow", 1),
                item("bygone:music_disc_shuffle", 1), item("bygone:gumbo_pot", 1),
                item("bygone:whirliweed_bundle", 1), item("bygone:malicious_war_horn", 1),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse")))));
        this.sequenced("chests/village_underhang/hut", "chest",
            pool(uniform(4, 6), withFunctions("minecraft:iron_nugget", 1, count(9, 27)),
                withFunctions("minecraft:stick", 1, count(2, 8)), item("bygone:bale_block", 1),
                withFunctions("bygone:amaranth_grain", 1, count(2, 9)),
                withFunctions("bygone:amaranth_loaf", 1, count(1, 4)),
                withFunctions("bygone:amaranth_seeds", 1, count(1, 5)), item("bygone:pristine_verdigris_cog"),
                withFunctions("bygone:chantrelle", 1, count(1, 4)),
                withFunctions("bygone:ancient_sapling", 1, count(1, 3)), item("minecraft:saddle", 1),
                withFunctions("bygone:glow_gourd_dango", 1, count(1, 2)), item("bygone:glow_gourd_soup", 1),
                withFunctions("bygone:glow_gourd_beige_slice", 1, count(1, 4)), item("bygone:gear_bag", 1),
                withFunctions("bygone:glow_gourd_beige_seeds", 1, count(1, 5)),
                withFunctions("bygone:glow_gourd_mauve_slice", 1, count(1, 4)),
                withFunctions("bygone:glow_gourd_mauve_seeds", 1, count(1, 5)),
                withFunctions("bygone:glow_gourd_verdant_slice", 1, count(1, 4)),
                withFunctions("bygone:glow_gourd_verdant_seeds", 1, count(1, 5)), item("bygone:ancient_sign", 1),
                withFunctions("bygone:ancient_log", 1, count(1, 5)),
                withFunctions("bygone:claystone", 1, count(8, 16)),
                withFunctions("bygone:claystone_bricks", 1, count(4, 12))));
        this.sequenced("chests/village_underhang/treasure", "chest",
            pool(uniform(3, 5), withFunctions("bygone:verdigris_block", 1, count(binomial(4, 0.25))),
                withFunctions("bygone:verdigris_ingot", 1, count(binomial(4, 0.5))),
                item("bygone:pristine_verdigris_cog"),
                withFunctions("minecraft:iron_ingot", 1, count(binomial(36, 0.9))),
                withFunctions("minecraft:iron_block", 1, count(binomial(6, 0.5))),
                withFunctions("bygone:exotic_arrow", 1, count(32, 48)),
                withFunctions("bygone:lithoplasm", 1, count(binomial(16, 0.75))),
                withFunctions("bygone:ancient_log", 2, count(binomial(64, 0.95))), item("bygone:ancient_hook", 2),
                item("bygone:verdigris_blade", 2), item("bygone:verdigris_bow", 2),
                item("bygone:iron_beak_armor", 1), item("bygone:gold_beak_armor", 1),
                item("bygone:diamond_beak_armor", 1), item("bygone:music_disc_shuffle", 1),
                item("bygone:whirliweed_bundle", 1), item("bygone:malicious_war_horn", 1),
                item("bygone:gear_bag", 1),
                withFunctions("minecraft:book", 1,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "bygone:famine_curse", "bygone:leeching", "bygone:siphoning", "bygone:suffocating_curse")))));
        this.vanilla("chests/trial_chambers/reward", "chest",
            pool(1.0, table("minecraft:chests/trial_chambers/reward_rare", 8),
                table("minecraft:chests/trial_chambers/reward_common", 2)),
            pool(uniform(1.0, 3.0),
                object("type", "minecraft:loot_table", "value", "minecraft:chests/trial_chambers/reward_common")),
            when(object("chance", 0.25, "condition", "minecraft:random_chance"),
                object("type", "minecraft:loot_table", "value", "minecraft:chests/trial_chambers/reward_unique")));
        this.vanilla("chests/trial_chambers/reward_common", "chest",
            pool(1.0, withFunctions("minecraft:arrow", 4, count(2.0, 8.0)),
                withFunctions("minecraft:tipped_arrow", 4, count(2.0, 8.0),
                    object("function", "minecraft:set_potion", "id", "minecraft:poison")),
                withFunctions("minecraft:emerald", 4, count(2.0, 4.0)),
                withFunctions("minecraft:wind_charge", 3, count(1.0, 3.0)),
                withFunctions("minecraft:iron_ingot", 3, count(1.0, 4.0)),
                withFunctions("minecraft:honey_bottle", 3, count(1.0, 2.0)),
                withFunctions("minecraft:ominous_bottle", 2, count(1.0),
                    object("amplifier", uniform(0.0, 1.0), "function", "minecraft:set_ominous_bottle_amplifier")),
                withFunctions("minecraft:wind_charge", count(4.0, 12.0)),
                withFunctions("minecraft:diamond", count(1.0, 2.0))));
        this.vanilla("chests/trial_chambers/reward_ominous", "chest",
            pool(1.0, table("minecraft:chests/trial_chambers/reward_ominous_rare", 8),
                table("minecraft:chests/trial_chambers/reward_ominous_common", 2)),
            pool(uniform(1.0, 3.0),
                object(
                    "type", "minecraft:loot_table", "value", "minecraft:chests/trial_chambers/reward_ominous_common")),
            when(object("chance", 0.75, "condition", "minecraft:random_chance"),
                object(
                    "type", "minecraft:loot_table", "value", "minecraft:chests/trial_chambers/reward_ominous_unique")));
        this.vanilla("chests/trial_chambers/reward_ominous_common", "chest",
            pool(1.0, withFunctions("minecraft:emerald", 5, count(4.0, 10.0)),
                withFunctions("minecraft:wind_charge", 4, count(8.0, 12.0)),
                withFunctions("minecraft:tipped_arrow", 3, count(4.0, 12.0),
                    object("function", "minecraft:set_potion", "id", "minecraft:strong_slowness")),
                withFunctions("minecraft:diamond", 2, count(2.0, 3.0)),
                withFunctions("minecraft:ominous_bottle", count(1.0),
                    object("amplifier", uniform(2.0, 4.0), "function", "minecraft:set_ominous_bottle_amplifier"))));
        this.vanilla("chests/trial_chambers/reward_ominous_rare", "chest",
            pool(1.0, item("minecraft:emerald_block", 5), item("minecraft:iron_block", 4),
                withFunctions("minecraft:crossbow", 4,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(5.0, 20.0),
                        "options", "#minecraft:on_random_loot")), item("minecraft:golden_apple", 3),
                withFunctions("minecraft:diamond_axe", 3,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(10.0, 20.0),
                        "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:diamond_chestplate", 3,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(10.0, 20.0),
                        "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "minecraft:knockback", "minecraft:punch", "minecraft:smite", "minecraft:looting",
                            "minecraft:multishot"))),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array("minecraft:breach", "minecraft:density"))),
                withFunctions("minecraft:book", 2,
                    object(
                        "add", false, "enchantments", object("minecraft:wind_burst", 1.0),
                        "function", "minecraft:set_enchantments")), item("minecraft:diamond_block")));
        this.vanilla("chests/trial_chambers/reward_ominous_unique", "chest",
            pool(1.0, item("minecraft:enchanted_golden_apple", 3),
                item("minecraft:flow_armor_trim_smithing_template", 3), item("minecraft:flow_banner_pattern", 2),
                item("minecraft:music_disc_creator"), item("minecraft:heavy_core"), item("bygone:arcane_core")));
        this.vanilla("chests/trial_chambers/reward_rare", "chest",
            pool(1.0, withFunctions("minecraft:emerald", 3, count(2.0, 4.0)),
                withFunctions("minecraft:shield", 3,
                    object("add", false, "damage", uniform(0.5, 1.0), "function", "minecraft:set_damage")),
                withFunctions("minecraft:bow", 3,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(5.0, 15.0),
                        "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:crossbow", 2,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(5.0, 20.0),
                        "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:iron_axe", 2,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(0.0, 10.0),
                        "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:iron_chestplate", 2,
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(0.0, 10.0),
                        "options", "#minecraft:on_random_loot")),
                withFunctions("minecraft:golden_carrot", 2, count(1.0, 2.0)),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "minecraft:sharpness", "minecraft:bane_of_arthropods", "minecraft:efficiency",
                            "minecraft:fortune", "minecraft:silk_touch", "minecraft:feather_falling"))),
                withFunctions("minecraft:book", 2,
                    object(
                        "function", "minecraft:enchant_randomly",
                        "options", array(
                            "minecraft:riptide", "minecraft:loyalty", "minecraft:channeling", "minecraft:impaling",
                            "minecraft:mending"))),
                withFunctions("minecraft:diamond_chestplate",
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(5.0, 15.0),
                        "options", "#minecraft:on_random_loot")), item("bygone:arcane_core"),
                withFunctions("minecraft:diamond_axe",
                    object(
                        "function", "minecraft:enchant_with_levels", "levels", uniform(5.0, 15.0),
                        "options", "#minecraft:on_random_loot"))));
        this.vanilla("chests/trial_chambers/reward_unique", "chest",
            pool(1.0, item("minecraft:golden_apple", 4), item("minecraft:bolt_armor_trim_smithing_template", 3),
                item("minecraft:guster_banner_pattern", 2), item("minecraft:music_disc_precipice", 2),
                item("minecraft:trident"), item("bygone:arcane_core")));
    }

    private void entities() {
        this.sequenced("entities/amoeba", "entity",
            pool(1.0,
                withFunctions("bygone:amoeba_gel", count(0.0, 2.0),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))));
        this.sequenced("entities/big_beak", "entity",
            pool(1.0,
                withFunctions("bygone:exotic_plumage", count(1.0, 4.0),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))),
            pool(1.0,
                withFunctions("bygone:poultry",
                    object(
                        "conditions", array(
                            object(
                                "condition", "minecraft:any_of",
                                "terms", array(
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "this",
                                        "predicate", object("flags", object("is_on_fire", true))),
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "direct_attacker",
                                        "predicate", object(
                                            "equipment", object(
                                                "mainhand", object(
                                                    "predicates", object(
                                                        "minecraft:enchantments", array(object("enchantments", "#minecraft:smelts_loot")))))))))),
                        "function", "minecraft:furnace_smelt"),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))));
        this.sequenced("entities/coelacanth", "entity",
            pool(1.0,
                withFunctions("bygone:coelacanth",
                    object(
                        "conditions", array(
                            object(
                                "condition", "minecraft:any_of",
                                "terms", array(
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "this",
                                        "predicate", object("flags", object("is_on_fire", true))),
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "direct_attacker",
                                        "predicate", object(
                                            "equipment", object(
                                                "mainhand", object(
                                                    "predicates", object(
                                                        "minecraft:enchantments", array(object("enchantments", "#minecraft:smelts_loot")))))))))),
                        "function", "minecraft:furnace_smelt"))),
            when(object("chance", 0.05, "condition", "minecraft:random_chance"), item("minecraft:bone_meal")));
        this.sequenced("entities/nectaur", "entity",
            pool(1.0,
                withFunctions("minecraft:feather", count(0.0, 2.0),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))),
            pool(1.0,
                withFunctions("bygone:poultry",
                    object(
                        "conditions", array(
                            object(
                                "condition", "minecraft:any_of",
                                "terms", array(
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "this",
                                        "predicate", object("flags", object("is_on_fire", true))),
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "direct_attacker",
                                        "predicate", object(
                                            "equipment", object(
                                                "mainhand", object(
                                                    "predicates", object(
                                                        "minecraft:enchantments", array(object("enchantments", "#minecraft:smelts_loot")))))))))),
                        "function", "minecraft:furnace_smelt"),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))));
        this.sequenced("entities/primordial_fish", "entity",
            pool(1,
                withFunctions("bygone:primordial_fish",
                    object(
                        "conditions", array(
                            object(
                                "condition", "minecraft:any_of",
                                "terms", array(
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "this",
                                        "predicate", object("flags", object("is_on_fire", true))),
                                    object(
                                        "condition", "minecraft:entity_properties", "entity", "direct_attacker",
                                        "predicate", object(
                                            "equipment", object(
                                                "mainhand", object(
                                                    "predicates", object(
                                                        "minecraft:enchantments", array(object("enchantments", "#minecraft:smelts_loot")))))))))),
                        "function", "minecraft:furnace_smelt"))),
            when(object("chance", 0.05, "condition", "minecraft:random_chance"), item("minecraft:bone_meal")));
        this.sequenced("entities/scuttle", "entity",
            pool(1.0,
                withFunctions("bygone:scuttle_spike", count(0.0, 2.0),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))));
        this.sequenced("entities/skipper", "entity");
        this.sequenced("entities/trilobite", "entity",
            pool(1.0,
                withFunctions("bygone:glow_chitin", count(0.0, 2.0),
                    object(
                        "count", uniform(0.0, 1.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))));
        this.sequenced("entities/wraith", "entity",
            when(object("condition", "minecraft:killed_by_player"),
                withFunctions("bygone:ice_bouquet", count(1.0, 2.0),
                    object(
                        "count", uniform(1.0, 3.0), "enchantment", "minecraft:looting",
                        "function", "minecraft:enchanted_count_increase"))));
    }

    private void fishing() {
        this.loot("gameplay/fishing/alphahang", "fishing",
            pool(1, item("bygone:coelacanth", 60), item("minecraft:glow_berries", 30),
                table("bygone:gameplay/fishing/alphahang_junk", 10),
                table("bygone:gameplay/fishing/alphahang_treasure", 5)));
        this.loot("gameplay/fishing/alphahang_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(item("minecraft:stick"), item("bygone:alpha_moss_block"), item("minecraft:vine"))));
        this.loot("gameplay/fishing/alphahang_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/alphahang_treasure", 15)));
        this.loot("gameplay/fishing/alphahang_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(withFunctions("minecraft:enchanted_book", object("function", "minecraft:enchant_randomly")))));
        this.loot("gameplay/fishing/amber_desert", "fishing",
            pool(1, item("bygone:coelacanth", 60), item("minecraft:cactus", 30),
                table("bygone:gameplay/fishing/amber_desert_junk", 15),
                table("bygone:gameplay/fishing/amber_desert_treasure", 5)));
        this.loot("gameplay/fishing/amber_desert_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("minecraft:stick"), item("bygone:amber_sand"), item("minecraft:dead_bush"),
                    item("bygone:amber"))));
        this.loot("gameplay/fishing/amber_desert_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/amber_desert_treasure", 15)));
        this.loot("gameplay/fishing/amber_desert_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(item("bygone:amber"), item("bygone:glowing_amber"), item("minecraft:golden_apple"))));
        this.loot("gameplay/fishing/ancient_forest", "fishing",
            pool(1, item("bygone:coelacanth", 60), item("bygone:ancient_vines", 30),
                item("minecraft:lily_pad", 20), table("bygone:gameplay/fishing/ancient_forest_junk", 10),
                table("bygone:gameplay/fishing/ancient_forest_treasure", 5)));
        this.loot("gameplay/fishing/ancient_forest_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("minecraft:stick"), item("bygone:ancient_log"), item("minecraft:leather"),
                    item("bygone:ancient_roots"))));
        this.loot("gameplay/fishing/ancient_forest_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/ancient_forest_treasure", 15)));
        this.loot("gameplay/fishing/ancient_forest_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(item("bygone:ancient_sapling"), item("minecraft:name_tag"), item("minecraft:saddle"))));
        this.sequenced("gameplay/fishing/fish", "fishing", pool(1.0, item("bygone:coelacanth", 60)));
        this.loot("gameplay/fishing/megalith_field", "fishing",
            pool(1, item("bygone:coelacanth", 70), table("bygone:gameplay/fishing/megalith_field_junk", 10),
                table("bygone:gameplay/fishing/megalith_field_treasure", 5)));
        this.loot("gameplay/fishing/megalith_field_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(item("minecraft:stick"), item("bygone:claystone"), item("minecraft:gravel"))));
        this.loot("gameplay/fishing/megalith_field_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/megalith_field_treasure", 15)));
        this.loot("gameplay/fishing/megalith_field_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(item("bygone:megalith_totem"), item("bygone:lithine_ore"), item("minecraft:echo_shard"))));
        this.loot("gameplay/fishing/primordial_ocean", "fishing",
            pool(1, item("bygone:coelacanth", 85), item("bygone:primordial_fish", 60), item("minecraft:kelp", 25),
                item("bygone:glow_chitin"), item("bygone:breath_pod"),
                table("bygone:gameplay/fishing/primordial_ocean_junk", 10),
                table("bygone:gameplay/fishing/primordial_ocean_treasure", 5)));
        this.loot("gameplay/fishing/primordial_ocean_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("minecraft:stick"), item("bygone:malachite"), item("bygone:shellsand"),
                    item("minecraft:bone"), item("bygone:charnia"))));
        this.loot("gameplay/fishing/primordial_ocean_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/primordial_ocean_treasure", 15)));
        this.loot("gameplay/fishing/primordial_ocean_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("bygone:rugosa_coral"), item("bygone:tabulata_coral"), item("bygone:pillar_coral"),
                    item("bygone:breath_pod"), item("bygone:lithine_ore"), item("minecraft:nautilus_shell"))));
        this.loot("gameplay/fishing/primordial_shores", "fishing",
            pool(1, item("bygone:coelacanth", 80), item("bygone:primordial_fish", 40), item("minecraft:kelp", 15),
                item("bygone:glow_chitin"), item("bygone:breath_pod"),
                table("bygone:gameplay/fishing/primordial_shores_junk", 10),
                table("bygone:gameplay/fishing/primordial_shores_treasure", 5)));
        this.loot("gameplay/fishing/primordial_shores_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("minecraft:stick"), item("bygone:malachite"), item("bygone:shellsand"),
                    item("bygone:crinoid"), item("minecraft:seagrass"))));
        this.loot("gameplay/fishing/primordial_shores_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85),
                table("bygone:gameplay/fishing/primordial_shores_treasure", 15)));
        this.loot("gameplay/fishing/primordial_shores_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("bygone:rugosa_coral"), item("bygone:tabulata_coral"), item("bygone:pillar_coral"),
                    item("bygone:breath_pod"), item("minecraft:heart_of_the_sea"))));
        this.loot("gameplay/fishing/sable_forest", "fishing",
            pool(1, item("bygone:coelacanth", 70), table("bygone:gameplay/fishing/sable_forest_junk", 10),
                table("bygone:gameplay/fishing/sable_forest_treasure", 5)));
        this.loot("gameplay/fishing/sable_forest_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(item("minecraft:stick"), item("bygone:claystone"), item("minecraft:gravel"))));
        this.loot("gameplay/fishing/sable_forest_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/sable_forest_treasure", 15)));
        this.loot("gameplay/fishing/sable_forest_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(item("bygone:megalith_totem"), item("bygone:lithine_ore"), item("minecraft:echo_shard"))));
        this.loot("gameplay/fishing/shelfhollow", "fishing",
            pool(1, item("bygone:coelacanth", 50), item("minecraft:brown_mushroom", 40),
                item("minecraft:red_mushroom", 40), table("bygone:gameplay/fishing/shelfhollow_junk", 10),
                table("bygone:gameplay/fishing/shelfhollow_treasure", 5)));
        this.loot("gameplay/fishing/shelfhollow_junk", "generic",
            object(
                "rolls", 1,
                "entries", array(item("minecraft:stick"), item("bygone:shelf_mold"), item("minecraft:rotten_flesh"))));
        this.loot("gameplay/fishing/shelfhollow_rare", "fishing",
            pool(1, item("bygone:coelacanth", 85), table("bygone:gameplay/fishing/shelfhollow_treasure", 15)));
        this.loot("gameplay/fishing/shelfhollow_treasure", "generic",
            object(
                "rolls", 1,
                "entries", array(
                    item("bygone:orange_mushroom_block"), item("bygone:pink_mushroom_block"),
                    item("bygone:purple_mushroom_block"))));
        this.save(ResourceLocation.withDefaultNamespace("loot_table/gameplay/fishing"),
            object(
                "type", "minecraft:fishing",
                "pools", array(
                    pool(1.0,
                        object(
                            "type", "minecraft:loot_table", "quality", -2,
                            "value", "minecraft:gameplay/fishing/junk", "weight", 10),
                        object(
                            "type", "minecraft:loot_table",
                            "conditions", array(
                                object(
                                    "condition", "minecraft:entity_properties", "entity", "this",
                                    "predicate", object(
                                        "type_specific", object("type", "minecraft:fishing_hook", "in_open_water", true)))),
                            "quality", 2, "value", "minecraft:gameplay/fishing/treasure", "weight", 5),
                        object(
                            "type", "minecraft:loot_table",
                            "conditions", array(
                                object(
                                    "condition", "minecraft:location_check",
                                    "predicate", object("biomes", array("bygone:primordial_ocean", "bygone:primordial_shores")))),
                            "quality", -1, "value", "bygone:gameplay/fishing/fish", "weight", 85),
                        object(
                            "type", "minecraft:loot_table", "quality", -1,
                            "value", "minecraft:gameplay/fishing/fish", "weight", 85))),
                "random_sequence", "minecraft:gameplay/fishing"));
    }

    private void otherGameplay() {
        this.sequenced("gameplay/lithy_trip", "gift", pool(1.0, item("bygone:lithoplasm", 1)),
            pool(1.0, item("bygone:byslate", 1), item("bygone:alpha_moss_block", 1),
                item("bygone:sable_moss_block", 1)));
    }

    private void loot(String name, String type, JsonObject... pools) {
        this.save("loot_table/" + name, object("type", "minecraft:" + type, "pools", array(pools)));
    }

    private void sequenced(String name, String type, JsonObject... pools) {
        this.save("loot_table/" + name, object("type", "minecraft:" + type, "pools", array(pools),
                "random_sequence", "bygone:" + name));
    }

    private void vanilla(String name, String type, JsonObject... pools) {
        this.save(ResourceLocation.withDefaultNamespace("loot_table/" + name),
                object("type", "minecraft:" + type, "pools", array(pools),
                        "random_sequence", "minecraft:" + name, "replace", false));
    }

    private static JsonObject survivesExplosion() {
        return object("condition", "minecraft:survives_explosion");
    }

    private static JsonObject explosionDecay() {
        return object("function", "minecraft:explosion_decay");
    }

    private static JsonObject silkTouch() {
        return object("condition", "minecraft:match_tool", "predicate", object("predicates", object(
                "minecraft:enchantments", array(object("enchantments", "minecraft:silk_touch", "levels", object("min", 1))))));
    }

    private static JsonObject shears() {
        return object("condition", "minecraft:match_tool", "predicate", object("items", "minecraft:shears"));
    }

    private static JsonObject state(String block, String property, String value) {
        return object("condition", "minecraft:block_state_property", "block", block, "properties", object(property, value));
    }

    private static JsonObject item(String name) {
        return object("type", "minecraft:item", "name", name);
    }

    private static JsonObject item(String name, int weight) {
        JsonObject item = item(name);
        item.addProperty("weight", weight);
        return item;
    }

    private static JsonObject table(String name, int weight) {
        return object("type", "minecraft:loot_table", "value", name, "weight", weight);
    }

    private static JsonObject conditional(String name, JsonObject... conditions) {
        JsonObject item = item(name);
        item.add("conditions", array(conditions));
        return item;
    }

    private static JsonObject withFunctions(String name, JsonObject... functions) {
        JsonObject item = item(name);
        item.add("functions", array(functions));
        return item;
    }

    private static JsonObject withFunctions(String name, int weight, JsonObject... functions) {
        JsonObject item = withFunctions(name, functions);
        item.addProperty("weight", weight);
        return item;
    }

    private static JsonObject alternatives(JsonObject... children) {
        return object("type", "minecraft:alternatives", "children", array(children));
    }

    private static JsonObject uniform(Number min, Number max) {
        return object("type", "minecraft:uniform", "min", min, "max", max);
    }

    private static JsonObject binomial(int n, double p) {
        return object("type", "minecraft:binomial", "n", n, "p", p);
    }

    private static JsonObject count(Number min, Number max) {
        return count(uniform(min, max));
    }

    private static JsonObject count(Object count) {
        return object("function", "minecraft:set_count", "count", count, "add", false);
    }

    private static JsonObject pool(Object rolls, JsonObject... entries) {
        return object("bonus_rolls", 0, "rolls", rolls, "entries", array(entries));
    }

    private static JsonObject when(JsonObject condition, JsonObject... entries) {
        JsonObject pool = pool(1, entries);
        pool.add("conditions", array(condition));
        return pool;
    }
}
