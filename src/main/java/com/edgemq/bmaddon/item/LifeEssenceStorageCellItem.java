package com.edgemq.bmaddon.item;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.items.storage.BasicStorageCell;
import com.edgemq.bmaddon.util.BloodMagicFluidHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import javax.annotation.Nullable;
import java.util.function.Consumer;

/**
 * AE2 storage cell that accepts only Essentia Vitae.
 * Disassembly into housing + component is handled by an {@code ae2:storage_cell_disassembly} recipe.
 * <p>
 * Capacity is set in bytes directly (1M = 1,000,000 bytes) rather than in kilobytes like
 * {@link BasicStorageCell}, so 2048M (2,048,000,000 bytes) fits the {@code int} of the AE2 API.
 * One byte of an AE2 fluid cell holds 8 buckets, so a 1M cell stores 8,000,000 buckets.
 */
public class LifeEssenceStorageCellItem extends BasicStorageCell {
    public static final int BYTES_PER_MEGABYTE = 1_000_000;

    private final int megabytes;
    private final int bytes;

    public LifeEssenceStorageCellItem(Properties properties, int megabytes, double idleDrain) {
        super(
                properties.stacksTo(1),
                idleDrain,
                0,
                bytesPerType(megabytes),
                1,
                AEKeyType.fluids()
        );

        this.megabytes = megabytes;
        this.bytes = megabytes * BYTES_PER_MEGABYTE;
    }

    /** Like vanilla cells: 1/128 of the total capacity is spent on the type header. */
    private static int bytesPerType(int megabytes) {
        return megabytes * (BYTES_PER_MEGABYTE / 128);
    }

    public int getMegabytes() {
        return megabytes;
    }

    @Override
    public int getBytes(ItemStack cellItem) {
        return bytes;
    }

    @Override
    public boolean isBlackListed(ItemStack cellItem, AEKey requestedAddition) {
        return !isLifeEssence(requestedAddition);
    }

    public static boolean isLifeEssence(@Nullable AEKey key) {
        return key instanceof AEFluidKey fluidKey
                && fluidKey.getFluid().isSame(BloodMagicFluidHelper.lifeEssenceFluid());
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            TooltipDisplay tooltipDisplay,
            Consumer<Component> lines,
            TooltipFlag advancedTooltips
    ) {
        lines.accept(Component.translatable("tooltip.bmaddon.life_essence_storage_cell.only")
                .withStyle(ChatFormatting.DARK_RED));
        super.appendHoverText(stack, context, tooltipDisplay, lines, advancedTooltips);
    }
}
