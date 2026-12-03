package com.edgemq.bmaddon.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.text.NumberFormat;
import java.util.List;

/** Life Essence cell component: the core a cell of the matching size is assembled from. */
public class LifeEssenceCellComponentItem extends Item {
    private final int megabytes;

    public LifeEssenceCellComponentItem(Properties properties, int megabytes) {
        super(properties);
        this.megabytes = megabytes;
    }

    public int getMegabytes() {
        return megabytes;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        long bytes = (long) megabytes * LifeEssenceStorageCellItem.BYTES_PER_MEGABYTE;

        tooltip.add(Component.translatable(
                "tooltip.bmaddon.life_essence_cell_component.bytes",
                NumberFormat.getInstance().format(bytes)
        ).withStyle(ChatFormatting.GRAY));
    }
}
