package com.edgemq.bmaddon.mixin.client;

import appeng.api.stacks.AEItemKey;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.me.crafting.CraftConfirmScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.Text;
import appeng.menu.me.crafting.CraftConfirmMenu;
import appeng.menu.me.crafting.CraftingPlanSummary;
import appeng.menu.me.crafting.CraftingPlanSummaryEntry;
import com.edgemq.bmaddon.item.CraftRequirementItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


/**
 * AE2 craft confirm screen: when the plan is missing a {@link CraftRequirementItem} marker,
 * the plain "Partial plan" line is replaced with the most severe reason, e.g. "⚠ Reinforced Slate: needs Blood Altar Tier III".
 * <p>
 * Runs entirely on the client: the marker arrives with the plan, including its NBT.
 * The mixin extends {@link AEBaseScreen} to call its protected {@code setTextContent}.
 */
@Mixin(value = CraftConfirmScreen.class, remap = false)
public abstract class CraftConfirmScreenMixin extends AEBaseScreen<CraftConfirmMenu> {
    private static final String CPU_STATUS_TEXT_ID = "cpu_status";
    /**
     * AE2 centers cpu_status at x=109 (not the middle of the 238 px window), so the width
     * is limited by the left side: 2 * (109 - 9 px of border and padding).
     */
    private static final int MAX_STATUS_WIDTH = 200;
    private static final float MIN_STATUS_SCALE = 0.5F;

    private CraftConfirmScreenMixin(CraftConfirmMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
    }

    @Inject(method = "updateBeforeRender", at = @At("TAIL"))
    private void bmaddon$showAssemblerRequirements(CallbackInfo callback) {
        CraftingPlanSummary plan = this.menu.getPlan();

        if (plan == null || !plan.isSimulation()) {
            bmaddon$setStatusScale(1.0F);
            return;
        }

        ItemStack worst = ItemStack.EMPTY;

        for (CraftingPlanSummaryEntry entry : plan.getEntries()) {
            if (entry.getMissingAmount() <= 0 || !(entry.getWhat() instanceof AEItemKey itemKey)) {
                continue;
            }

            if (!(itemKey.getItem() instanceof CraftRequirementItem)) {
                continue;
            }

            ItemStack marker = itemKey.toStack();

            if (worst.isEmpty() || CraftRequirementItem.getSeverity(marker) > CraftRequirementItem.getSeverity(worst)) {
                worst = marker;
            }
        }

        if (worst.isEmpty()) {
            bmaddon$setStatusScale(1.0F);
            return;
        }

        MutableComponent message = Component.literal("⚠ ").append(CraftRequirementItem.describeForCraftingPlan(worst));

        message.withStyle(ChatFormatting.DARK_RED);

        // Long item names do not fit the window: shrink the line until it does.
        int width = this.font.width(message);
        float scale = width > MAX_STATUS_WIDTH ? (float) MAX_STATUS_WIDTH / width : 1.0F;
        bmaddon$setStatusScale(Math.max(MIN_STATUS_SCALE, scale));

        setTextContent(CPU_STATUS_TEXT_ID, message);
    }

    /**
     * AE2 caches the screen style and reuses it between openings,
     * so the scale is set explicitly every frame and reset to 1 for regular messages.
     */
    private void bmaddon$setStatusScale(float scale) {
        Text text = this.style.getText().get(CPU_STATUS_TEXT_ID);

        if (text != null && text.getScale() != scale) {
            text.setScale(scale);
        }
    }
}
