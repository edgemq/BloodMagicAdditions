package com.edgemq.bmaddon.registry;

import com.edgemq.bmaddon.BMAddon;
import com.edgemq.bmaddon.item.LifeEssenceCellComponentItem;
import com.edgemq.bmaddon.item.LifeEssenceStorageCellItem;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Essentia Vitae cells 1M-2048M and their components.
 * Registered into {@link BMAddonItems#ITEMS}.
 */
public final class BMAddonCells {
    public enum Tier {
        M1(1, 3.0D),
        M4(4, 3.5D),
        M16(16, 4.0D),
        M64(64, 4.5D),
        M128(128, 5.0D),
        M256(256, 5.5D),
        M1024(1024, 6.5D),
        M2048(2048, 7.5D);

        private final int megabytes;
        private final double idleDrain;

        Tier(int megabytes, double idleDrain) {
            this.megabytes = megabytes;
            this.idleDrain = idleDrain;
        }

        public int megabytes() {
            return megabytes;
        }

        /** Item ID suffix: {@code 1m}, {@code 2048m}. */
        public String suffix() {
            return megabytes + "m";
        }
    }

    public record CellEntry(
            Tier tier,
            DeferredHolder<Item, Item> component,
            DeferredHolder<Item, Item> cell
    ) {
        public Identifier driveModel() {
            return Identifier.fromNamespaceAndPath(BMAddon.MODID, "block/drive/cells/life_essence_cell_" + tier.suffix());
        }
    }

    private static final List<CellEntry> ENTRIES = new ArrayList<>();

    static {
        for (Tier tier : Tier.values()) {
            DeferredHolder<Item, Item> component = BMAddonItems.ITEMS.register(
                    "life_essence_cell_component_" + tier.suffix(),
                    () -> new LifeEssenceCellComponentItem(
                            BMAddonItems.itemProperties("life_essence_cell_component_" + tier.suffix()),
                            tier.megabytes()
                    )
            );

            DeferredHolder<Item, Item> cell = BMAddonItems.ITEMS.register(
                    "life_essence_storage_cell_" + tier.suffix(),
                    () -> new LifeEssenceStorageCellItem(
                            BMAddonItems.itemProperties("life_essence_storage_cell_" + tier.suffix()),
                            tier.megabytes(),
                            tier.idleDrain
                    )
            );

            ENTRIES.add(new CellEntry(tier, component, cell));
        }
    }

    public static List<CellEntry> entries() {
        return Collections.unmodifiableList(ENTRIES);
    }

    /** Called from {@link BMAddonItems} so the static block runs before registration. */
    static void init() {
    }

    private BMAddonCells() {
    }
}
