package com.edgemq.bmaddon.config;

import com.edgemq.bmaddon.recipefilter.RecipeFilter;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public final class BMAddonCommonConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_ENERGY_CAPACITY;
    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_MAX_ENERGY_INPUT;
    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_LIFE_TANK_CAPACITY;
    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_ENERGY_PER_OPERATION;
    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_LIFE_ESSENCE_PER_OPERATION;
    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_WORK_INTERVAL_TICKS;
    public static final ForgeConfigSpec.BooleanValue BLOOD_GENERATOR_AUTO_OUTPUT;
    public static final ForgeConfigSpec.IntValue BLOOD_GENERATOR_MAX_FLUID_OUTPUT_PER_TICK;

    public static final ForgeConfigSpec.IntValue BLOOD_ALTAR_ASSEMBLER_BASE_CRAFT_TIME_TICKS;
    public static final ForgeConfigSpec.IntValue BLOOD_ALTAR_ASSEMBLER_MIN_CRAFT_TIME_TICKS;
    public static final ForgeConfigSpec.DoubleValue BLOOD_ALTAR_ASSEMBLER_AE_PER_TICK_BASE;
    public static final ForgeConfigSpec.DoubleValue BLOOD_ALTAR_ASSEMBLER_AE_PER_TICK_PER_ACCELERATION_CARD;
    public static final ForgeConfigSpec.DoubleValue BLOOD_ALTAR_ASSEMBLER_LIFE_ESSENCE_MULTIPLIER;
    public static final ForgeConfigSpec.IntValue BLOOD_ALTAR_ASSEMBLER_BASE_PARALLEL_CRAFTS;
    public static final ForgeConfigSpec.IntValue BLOOD_ALTAR_ASSEMBLER_PARALLEL_CRAFTS_PER_CARD;
    public static final ForgeConfigSpec.IntValue BLOOD_ALTAR_ASSEMBLER_MAX_PARALLEL_CRAFTS;

    public static final ForgeConfigSpec.BooleanValue RECIPE_FILTER_ENABLE_BLOOD_ALTAR;
    public static final ForgeConfigSpec.BooleanValue RECIPE_FILTER_ENABLE_ALCHEMY_TABLE;
    public static final ForgeConfigSpec.ConfigValue<String> RECIPE_FILTER_MODE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> RECIPE_FILTER_RECIPES;
    public static final ForgeConfigSpec.BooleanValue SHOW_REQUIREMENTS_IN_CRAFTING_PLAN;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("blood_generator");

        BLOOD_GENERATOR_ENERGY_CAPACITY = builder
                .comment("Maximum Forge Energy stored by the Blood Generator.")
                .defineInRange("energyCapacity", 100_000, 1, Integer.MAX_VALUE);

        BLOOD_GENERATOR_MAX_ENERGY_INPUT = builder
                .comment("Maximum Forge Energy accepted per insertion.")
                .defineInRange("maxEnergyInput", 2_000, 1, Integer.MAX_VALUE);

        BLOOD_GENERATOR_LIFE_TANK_CAPACITY = builder
                .comment("Maximum Life Essence stored by the Blood Generator, in mB.")
                .defineInRange("lifeTankCapacity", 16_000, 1, Integer.MAX_VALUE);

        BLOOD_GENERATOR_ENERGY_PER_OPERATION = builder
                .comment("Forge Energy consumed per generation operation.")
                .defineInRange("energyPerOperation", 1_000, 1, Integer.MAX_VALUE);

        BLOOD_GENERATOR_LIFE_ESSENCE_PER_OPERATION = builder
                .comment("Life Essence generated per operation, in mB.")
                .defineInRange("lifeEssencePerOperation", 10, 1, Integer.MAX_VALUE);

        BLOOD_GENERATOR_WORK_INTERVAL_TICKS = builder
                .comment("How often the generator runs. 1 = every tick, 20 = once per second.")
                .defineInRange("workIntervalTicks", 1, 1, 20 * 60);

        BLOOD_GENERATOR_AUTO_OUTPUT = builder
                .comment("If true, the Blood Generator will push Life Essence into adjacent fluid handlers.")
                .define("autoOutput", true);

        BLOOD_GENERATOR_MAX_FLUID_OUTPUT_PER_TICK = builder
                .comment("Maximum Life Essence pushed to adjacent fluid handlers per tick, in mB.")
                .defineInRange("maxFluidOutputPerTick", 100, 1, Integer.MAX_VALUE);

        builder.pop();

        builder.push("blood_altar_assembler");

        BLOOD_ALTAR_ASSEMBLER_BASE_CRAFT_TIME_TICKS = builder
                .comment("Base craft time for Blood Altar Assembler, in ticks.")
                .defineInRange("baseCraftTimeTicks", 200, 1, 20 * 60 * 60);

        BLOOD_ALTAR_ASSEMBLER_MIN_CRAFT_TIME_TICKS = builder
                .comment("Minimum craft time after acceleration cards, in ticks.")
                .defineInRange("minCraftTimeTicks", 20, 1, 20 * 60 * 60);

        BLOOD_ALTAR_ASSEMBLER_AE_PER_TICK_BASE = builder
                .comment("Base AE energy consumed per active craft each tick.")
                .defineInRange("aePerTickBase", 8.0D, 0.0D, Double.MAX_VALUE);

        BLOOD_ALTAR_ASSEMBLER_AE_PER_TICK_PER_ACCELERATION_CARD = builder
                .comment("Additional AE energy consumed per active craft each tick per acceleration card.")
                .defineInRange("aePerTickPerAccelerationCard", 12.0D, 0.0D, Double.MAX_VALUE);

        BLOOD_ALTAR_ASSEMBLER_LIFE_ESSENCE_MULTIPLIER = builder
                .comment("Multiplier for Life Essence required by Blood Altar recipes.")
                .defineInRange("lifeEssenceMultiplier", 1.0D, 0.0D, Double.MAX_VALUE);

        BLOOD_ALTAR_ASSEMBLER_BASE_PARALLEL_CRAFTS = builder
                .comment("How many crafts the Blood Altar Assembler can run without parallel cards.")
                .defineInRange("baseParallelCrafts", 1, 1, 64);

        BLOOD_ALTAR_ASSEMBLER_PARALLEL_CRAFTS_PER_CARD = builder
                .comment("How many active crafts each Blood Altar Parallel Card allows.")
                .defineInRange("parallelCraftsPerCard", 2, 0, 64);

        BLOOD_ALTAR_ASSEMBLER_MAX_PARALLEL_CRAFTS = builder
                .comment("Hard cap for active crafts in one Blood Altar Assembler.")
                .defineInRange("maxParallelCrafts", 8, 1, 64);

        builder.pop();

        builder.comment(
                "Which Blood Magic recipes the Blood Altar Assembler may craft.",
                "Rule format: [kind@]namespace:path, '*' matches anything. kind = blood_altar | alchemy_table.",
                "Examples: \"bloodmagic:altar/slate\", \"bloodmagic:alchemytable/*\", \"alchemy_table@*\".",
                "Rules can also come from datapacks (and KubeJS): data/<namespace>/bmaddon_recipe_filters/<name>.json",
                "with {\"deny\": [...], \"allow\": [...], \"replace\": false}. Deny always wins over allow."
        ).push("recipe_filter");

        RECIPE_FILTER_ENABLE_BLOOD_ALTAR = builder
                .comment("If false, no Blood Altar recipes can be crafted by the assembler.")
                .define("enableBloodAltarRecipes", true);

        RECIPE_FILTER_ENABLE_ALCHEMY_TABLE = builder
                .comment("If false, no Alchemy Table recipes can be crafted by the assembler.")
                .define("enableAlchemyTableRecipes", true);

        RECIPE_FILTER_MODE = builder
                .comment("blacklist: listed recipes are forbidden. whitelist: only listed recipes are allowed (empty list = nothing allowed).")
                .define("mode", "blacklist", value -> value instanceof String string
                        && (string.equalsIgnoreCase("blacklist") || string.equalsIgnoreCase("whitelist")));

        RECIPE_FILTER_RECIPES = builder
                .comment("Recipe rules used by 'mode'.")
                .defineListAllowEmpty("recipes", List.of(), RecipeFilter::isValidRule);

        SHOW_REQUIREMENTS_IN_CRAFTING_PLAN = builder
                .comment(
                        "If true, patterns the assembler cannot run (altar tier too low, recipe forbidden) still appear in AE2,",
                        "and the crafting plan shows a missing 'requirement' explaining why. If false, such patterns are hidden."
                )
                .define("showRequirementsInCraftingPlan", true);

        builder.pop();

        SPEC = builder.build();
    }

    private BMAddonCommonConfig() {
    }
}
