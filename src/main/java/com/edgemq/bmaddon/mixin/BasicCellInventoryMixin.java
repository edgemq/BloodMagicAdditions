package com.edgemq.bmaddon.mixin;

import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.storage.cells.IBasicCellItem;
import appeng.api.storage.cells.StorageCell;
import appeng.me.cells.BasicCellInventory;
import com.edgemq.bmaddon.ae2.LifeEssenceStorage;
import com.edgemq.bmaddon.item.LifeEssenceStorageCellItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/** Makes the dedicated cells preferred storage for Life Essence, as if they were partitioned to it. */
@Mixin(value = BasicCellInventory.class, remap = false)
public abstract class BasicCellInventoryMixin implements StorageCell, LifeEssenceStorage {
    @Shadow
    @Final
    private IBasicCellItem cellType;

    @Override
    public boolean bmaddon$isLifeEssenceCell() {
        return cellType instanceof LifeEssenceStorageCellItem;
    }

    @Override
    public boolean isPreferredStorageFor(AEKey what, IActionSource source) {
        return bmaddon$isLifeEssenceCell() && LifeEssenceStorageCellItem.isLifeEssence(what);
    }
}
