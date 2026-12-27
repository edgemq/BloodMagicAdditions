package com.edgemq.bmaddon.mixin;

import appeng.api.storage.MEStorage;
import appeng.me.storage.NetworkStorage;
import com.edgemq.bmaddon.ae2.LifeEssenceStorage;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.NavigableMap;

/**
 * Puts Life Essence cells ahead of other storage with the same priority. Being preferred is not enough:
 * AE2 also prefers any storage that already holds the fluid and then goes by mount order.
 */
@Mixin(value = NetworkStorage.class, remap = false)
public abstract class NetworkStorageMixin {
    @Shadow
    private boolean mountsInUse;

    @Shadow
    @Final
    private NavigableMap<Integer, List<MEStorage>> priorityInventory;

    @Inject(method = "mount", at = @At("TAIL"))
    private void bmaddon$mountLifeEssenceCellsFirst(int priority, MEStorage inventory, CallbackInfo callback) {
        // While the mounts are in use the operation is only queued, AE2 calls mount again later
        if (mountsInUse || !bmaddon$isLifeEssenceCell(inventory)) {
            return;
        }

        List<MEStorage> inventories = priorityInventory.get(priority);
        inventories.remove(inventories.size() - 1);

        int index = 0;

        while (index < inventories.size() && bmaddon$isLifeEssenceCell(inventories.get(index))) {
            index++;
        }

        inventories.add(index, inventory);
    }

    private static boolean bmaddon$isLifeEssenceCell(MEStorage inventory) {
        return inventory instanceof DelegatingMEInventoryAccessor wrapper
                && wrapper.bmaddon$getDelegate() instanceof LifeEssenceStorage cell
                && cell.bmaddon$isLifeEssenceCell();
    }
}
