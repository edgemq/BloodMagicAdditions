package com.edgemq.bmaddon.item;

import appeng.api.stacks.AEItemKey;
import com.edgemq.bmaddon.registry.BMAddonItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TooltipDisplay;

import javax.annotation.Nullable;
import java.util.function.Consumer;

/**
 * Internal item that cannot be obtained in game.
 * <p>
 * The assembler adds it as an extra pattern input when it cannot run the recipe itself
 * (altar tier too low, recipe blocked by the filter). AE2 lists it under "Missing" in the
 * crafting plan, so the player sees the reason instead of a plain "cannot craft".
 * The reason, tier and output item are stored in {@link DataComponents#CUSTOM_DATA}.
 */
public class CraftRequirementItem extends Item {
    private static final String TAG_REASON = "Reason";
    private static final String TAG_TIER = "Tier";
    private static final String TAG_OUTPUT = "Output";

    public CraftRequirementItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    public enum Reason {
        ALTAR_TIER("altar_tier"),
        RECIPE_FORBIDDEN("recipe_forbidden");

        private final String serializedName;

        Reason(String serializedName) {
            this.serializedName = serializedName;
        }

        public String getSerializedName() {
            return serializedName;
        }

        @Nullable
        static Reason byName(String name) {
            for (Reason reason : values()) {
                if (reason.serializedName.equals(name)) {
                    return reason;
                }
            }

            return null;
        }
    }

    /**
     * @param output the item the assembler cannot craft (its ID is stored so the crafting plan can name it)
     */
    public static ItemStack create(Reason reason, int requiredAltarTier, ItemStack output) {
        ItemStack stack = new ItemStack(BMAddonItems.CRAFT_REQUIREMENT.get());
        CompoundTag tag = new CompoundTag();

        tag.putString(TAG_REASON, reason.getSerializedName());

        if (reason == Reason.ALTAR_TIER) {
            tag.putInt(TAG_TIER, requiredAltarTier);
        }

        if (!output.isEmpty()) {
            tag.putString(TAG_OUTPUT, BuiltInRegistries.ITEM.getKey(output.getItem()).toString());
        }

        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        return stack;
    }

    @Nullable
    public static AEItemKey createKey(Reason reason, int requiredAltarTier, ItemStack output) {
        return AEItemKey.of(create(reason, requiredAltarTier, output));
    }

    private static CompoundTag getData(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }

    @Nullable
    public static Reason getReason(ItemStack stack) {
        return Reason.byName(getData(stack).getStringOr(TAG_REASON, ""));
    }

    public static int getTier(ItemStack stack) {
        return getData(stack).getIntOr(TAG_TIER, 0);
    }

    public static ItemStack getOutput(ItemStack stack) {
        Identifier id = Identifier.tryParse(getData(stack).getStringOr(TAG_OUTPUT, ""));

        if (id == null) {
            return ItemStack.EMPTY;
        }

        Item item = BuiltInRegistries.ITEM.getValue(id);

        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
    }

    /** Higher is more severe: a blocked recipe beats any tier, among tiers the higher one wins. */
    public static int getSeverity(ItemStack stack) {
        Reason reason = getReason(stack);

        if (reason == null) {
            return -1;
        }

        return reason == Reason.RECIPE_FORBIDDEN ? Integer.MAX_VALUE : getTier(stack);
    }

    /** Short message for the crafting plan status line: "Item: reason". */
    public static Component describeForCraftingPlan(ItemStack stack) {
        ItemStack output = getOutput(stack);
        Component outputName = output.isEmpty()
                ? Component.translatable("gui.bmaddon.craft_plan.unknown_item")
                : output.getHoverName();

        return getReason(stack) == Reason.RECIPE_FORBIDDEN
                ? Component.translatable("gui.bmaddon.craft_plan.recipe_forbidden", outputName)
                : Component.translatable("gui.bmaddon.craft_plan.altar_tier", outputName, toRoman(getTier(stack)));
    }

    @Override
    public Component getName(ItemStack stack) {
        Reason reason = getReason(stack);

        if (reason == null) {
            return super.getName(stack);
        }

        return switch (reason) {
            case ALTAR_TIER -> Component.translatable(
                    "item.bmaddon.craft_requirement.altar_tier",
                    toRoman(getTier(stack))
            ).withStyle(ChatFormatting.RED);
            case RECIPE_FORBIDDEN -> Component.translatable("item.bmaddon.craft_requirement.recipe_forbidden")
                    .withStyle(ChatFormatting.RED);
        };
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            TooltipDisplay tooltipDisplay,
            Consumer<Component> tooltip,
            TooltipFlag flag
    ) {
        Reason reason = getReason(stack);

        if (reason == null) {
            return;
        }

        switch (reason) {
            case ALTAR_TIER -> tooltip.accept(Component.translatable(
                    "tooltip.bmaddon.craft_requirement.altar_tier",
                    toRoman(getTier(stack))
            ).withStyle(ChatFormatting.GRAY));
            case RECIPE_FORBIDDEN -> tooltip.accept(Component.translatable(
                    "tooltip.bmaddon.craft_requirement.recipe_forbidden"
            ).withStyle(ChatFormatting.GRAY));
        }

        ItemStack output = getOutput(stack);

        if (!output.isEmpty()) {
            tooltip.accept(Component.translatable("tooltip.bmaddon.craft_requirement.for", output.getHoverName())
                    .withStyle(ChatFormatting.GRAY));
        }
    }

    private static String toRoman(int tier) {
        return switch (tier) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            case 6 -> "VI";
            default -> Integer.toString(tier);
        };
    }
}
