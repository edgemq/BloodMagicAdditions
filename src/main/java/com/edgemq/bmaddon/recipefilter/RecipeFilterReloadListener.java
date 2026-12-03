package com.edgemq.bmaddon.recipefilter;

import com.edgemq.bmaddon.BMAddon;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Reads {@code data/<namespace>/bmaddon_recipe_filters/*.json}:
 * <pre>
 * {
 *   "replace": false,
 *   "deny":  ["bloodmagic:altar/slate", "alchemy_table@bloodmagic:alchemytable/*"],
 *   "allow": []
 * }
 * </pre>
 * Files are applied in alphabetical ID order; {@code "replace": true} drops rules from earlier files.
 */
public final class RecipeFilterReloadListener extends SimpleJsonResourceReloadListener {
    public static final String DIRECTORY = BMAddon.MODID + "_recipe_filters";

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Gson GSON = new Gson();

    public RecipeFilterReloadListener() {
        super(GSON, DIRECTORY);
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager resourceManager, ProfilerFiller profiler) {
        List<RecipeFilter.Rule> deny = new ArrayList<>();
        List<RecipeFilter.Rule> allow = new ArrayList<>();

        for (Map.Entry<ResourceLocation, JsonElement> entry : new TreeMap<>(files).entrySet()) {
            try {
                JsonObject json = GsonHelper.convertToJsonObject(entry.getValue(), "recipe filter");

                if (GsonHelper.getAsBoolean(json, "replace", false)) {
                    deny.clear();
                    allow.clear();
                }

                deny.addAll(readRules(entry.getKey(), json, "deny"));
                allow.addAll(readRules(entry.getKey(), json, "allow"));
            } catch (RuntimeException exception) {
                LOGGER.error("Failed to load bmaddon recipe filter {}: {}", entry.getKey(), exception.getMessage());
            }
        }

        RecipeFilter.setDatapackRules(deny, allow);
        LOGGER.info("Loaded bmaddon recipe filters: {} deny, {} allow rule(s)", deny.size(), allow.size());
    }

    private static List<RecipeFilter.Rule> readRules(ResourceLocation fileId, JsonObject json, String key) {
        List<RecipeFilter.Rule> rules = new ArrayList<>();

        if (!json.has(key)) {
            return rules;
        }

        JsonArray array = GsonHelper.getAsJsonArray(json, key);

        for (JsonElement element : array) {
            String raw = GsonHelper.convertToString(element, key);
            RecipeFilter.Rule rule = RecipeFilter.Rule.parse(raw);

            if (rule == null) {
                LOGGER.warn("Invalid rule '{}' in bmaddon recipe filter {}", raw, fileId);
                continue;
            }

            rules.add(rule);
        }

        return rules;
    }
}
