package com.edgemq.bmaddon.recipefilter;

import com.edgemq.bmaddon.BMAddon;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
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
public final class RecipeFilterReloadListener extends SimplePreparableReloadListener<Map<Identifier, JsonElement>> {
    public static final String DIRECTORY = BMAddon.MODID + "_recipe_filters";

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final FileToIdConverter FILES = FileToIdConverter.json(DIRECTORY);

    /** Raw JSON is read here; the 26.1 codec-based JSON listener is not needed for this small format. */
    @Override
    protected Map<Identifier, JsonElement> prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
        Map<Identifier, JsonElement> files = new HashMap<>();

        for (Map.Entry<Identifier, Resource> entry : FILES.listMatchingResources(resourceManager).entrySet()) {
            Identifier id = FILES.fileToId(entry.getKey());

            try (Reader reader = entry.getValue().openAsReader()) {
                files.put(id, JsonParser.parseReader(reader));
            } catch (Exception exception) {
                LOGGER.error("Failed to read bmaddon recipe filter {}: {}", id, exception.getMessage());
            }
        }

        return files;
    }

    @Override
    protected void apply(Map<Identifier, JsonElement> files, ResourceManager resourceManager, ProfilerFiller profiler) {
        List<RecipeFilter.Rule> deny = new ArrayList<>();
        List<RecipeFilter.Rule> allow = new ArrayList<>();

        for (Map.Entry<Identifier, JsonElement> entry : new TreeMap<>(files).entrySet()) {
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

    private static List<RecipeFilter.Rule> readRules(Identifier fileId, JsonObject json, String key) {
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
