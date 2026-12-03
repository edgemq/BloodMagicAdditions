package com.edgemq.bmaddon.item;

import appeng.api.stacks.AEItemKey;
import com.edgemq.bmaddon.registry.BMAddonItems;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

/**
 * Internal item that cannot be obtained in game.
 * <p>
 * The assembler adds it as an extra pattern input when it cannot run the recipe itself
 * (altar tier too low, recipe blocked by the filter). AE2 lists it under "Missing" in the
 * crafting plan, so the player sees the reason instead of a plain "cannot craft".
 */
public class CraftRequirementItem extends Item {
    private static final String TAG_REASON = "Reason";
    private static final String TAG_TIER = "Tier";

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

    private static final String TAG_OUTPUT = "Output";

    /**
     * @param output the item the assembler cannot craft (stored in NBT so the crafting plan can name it)
     */
    public static ItemStack create(Reason reason, int requiredAltarTier, ItemStack output) {
        ItemStack stack = new ItemStack(BMAddonItems.CRAFT_REQUIREMENT.get());
        CompoundTag tag = stack.getOrCreateTag();

        tag.putString(TAG_REASON, reason.getSerializedName());

        if (reason == Reason.ALTAR_TIER) {
            tag.putInt(TAG_TIER, requiredAltarTier);
        }

        if (!output.isEmpty()) {
            ItemStack single = output.copy();
            single.setCount(1);
            tag.put(TAG_OUTPUT, single.save(new CompoundTag()));
        }

        return stack;
    }

    @Nullable
    public static AEItemKey createKey(Reason reason, int requiredAltarTier, ItemStack output) {
        return AEItemKey.of(create(reason, requiredAltarTier, output));
    }

    @Nullable
    public static Reason getReason(ItemStack stack) {
        CompoundTag tag = stack.getTag();

        return tag == null ? null : Reason.byName(tag.getString(TAG_REASON));
    }

    public static int getTier(ItemStack stack) {
        CompoundTag tag = stack.getTag();

        return tag == null ? 0 : tag.getInt(TAG_TIER);
    }

    public static ItemStack getOutput(ItemStack stack) {
        CompoundTag tag = stack.getTag();

        if (tag == null || !tag.contains(TAG_OUTPUT)) {
            return ItemStack.EMPTY;
        }

        return ItemStack.of(tag.getCompound(TAG_OUTPUT));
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
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        Reason reason = getReason(stack);

        if (reason == null) {
            return;
        }

        switch (reason) {
            case ALTAR_TIER -> tooltip.add(Component.translatable(
                    "tooltip.bmaddon.craft_requirement.altar_tier",
                    toRoman(getTier(stack))
            ).withStyle(ChatFormatting.GRAY));
            case RECIPE_FORBIDDEN -> tooltip.add(Component.translatable(
                    "tooltip.bmaddon.craft_requirement.recipe_forbidden"
            ).withStyle(ChatFormatting.GRAY));
        }

        ItemStack output = getOutput(stack);

        if (!output.isEmpty()) {
            tooltip.add(Component.translatable("tooltip.bmaddon.craft_requirement.for", output.getHoverName())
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
