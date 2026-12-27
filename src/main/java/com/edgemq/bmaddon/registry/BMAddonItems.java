package com.edgemq.bmaddon.registry;

import com.edgemq.bmaddon.BMAddon;
import com.edgemq.bmaddon.item.BMAddonBlockItem;
import com.edgemq.bmaddon.item.BloodAltarParallelCardItem;
import com.edgemq.bmaddon.item.BloodAltarPatternItem;
import com.edgemq.bmaddon.item.BloodAltarTierCardItem;
import com.edgemq.bmaddon.item.BloodMagicSpeedCardItem;
import com.edgemq.bmaddon.item.CraftRequirementItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class BMAddonItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, BMAddon.MODID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BMAddon.MODID);

    public static final DeferredHolder<Item, Item> BLOOD_GENERATOR = ITEMS.register(
            "blood_generator",
            () -> new BMAddonBlockItem(
                    BMAddonBlocks.BLOOD_GENERATOR.get(),
                    itemProperties("blood_generator"),
                    "tooltip.bmaddon.blood_generator.description"
            )
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_ASSEMBLER = ITEMS.register(
            "blood_altar_assembler",
            () -> new BMAddonBlockItem(
                    BMAddonBlocks.BLOOD_ALTAR_ASSEMBLER.get(),
                    itemProperties("blood_altar_assembler"),
                    "tooltip.bmaddon.blood_altar_assembler.description"
            )
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_PATTERN = ITEMS.register(
            "blood_altar_pattern",
            () -> new BloodAltarPatternItem(itemProperties("blood_altar_pattern"))
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_TIER_CARD_2 = ITEMS.register(
            "blood_altar_tier_card_2",
            () -> new BloodAltarTierCardItem(2, itemProperties("blood_altar_tier_card_2"))
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_TIER_CARD_3 = ITEMS.register(
            "blood_altar_tier_card_3",
            () -> new BloodAltarTierCardItem(3, itemProperties("blood_altar_tier_card_3"))
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_TIER_CARD_4 = ITEMS.register(
            "blood_altar_tier_card_4",
            () -> new BloodAltarTierCardItem(4, itemProperties("blood_altar_tier_card_4"))
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_TIER_CARD_5 = ITEMS.register(
            "blood_altar_tier_card_5",
            () -> new BloodAltarTierCardItem(5, itemProperties("blood_altar_tier_card_5"))
    );

    public static final DeferredHolder<Item, Item> BLOOD_ALTAR_PARALLEL_CARD = ITEMS.register(
            "blood_altar_parallel_card",
            () -> new BloodAltarParallelCardItem(itemProperties("blood_altar_parallel_card"))
    );

    public static final DeferredHolder<Item, Item> BLOOD_MAGIC_SPEED_CARD = ITEMS.register(
            "blood_magic_speed_card",
            () -> new BloodMagicSpeedCardItem(itemProperties("blood_magic_speed_card"))
    );

    /** Internal marker for the AE2 crafting plan, not shown in the creative tab. */
    public static final DeferredHolder<Item, Item> CRAFT_REQUIREMENT = ITEMS.register(
            "craft_requirement",
            () -> new CraftRequirementItem(itemProperties("craft_requirement"))
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register(
            "main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.bmaddon.main"))
                    .icon(() -> new ItemStack(BLOOD_GENERATOR.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(BLOOD_GENERATOR.get());
                        output.accept(BLOOD_ALTAR_ASSEMBLER.get());
                        output.accept(BLOOD_ALTAR_PATTERN.get());
                        output.accept(BLOOD_ALTAR_TIER_CARD_2.get());
                        output.accept(BLOOD_ALTAR_TIER_CARD_3.get());
                        output.accept(BLOOD_ALTAR_TIER_CARD_4.get());
                        output.accept(BLOOD_ALTAR_TIER_CARD_5.get());
                        output.accept(BLOOD_ALTAR_PARALLEL_CARD.get());
                        output.accept(BLOOD_MAGIC_SPEED_CARD.get());

                        for (BMAddonCells.CellEntry entry : BMAddonCells.entries()) {
                            output.accept(entry.component().get());
                        }

                        for (BMAddonCells.CellEntry entry : BMAddonCells.entries()) {
                            output.accept(entry.cell().get());
                        }
                    })
                    .build()
    );

    public static boolean isBloodAltarTierCard(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof BloodAltarTierCardItem;
    }

    public static int getBloodAltarTierFromCard(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }

        if (stack.getItem() instanceof BloodAltarTierCardItem tierCardItem) {
            return tierCardItem.getTier();
        }

        return 0;
    }

    public static boolean isBloodAltarParallelCard(ItemStack stack) {
        return !stack.isEmpty() && stack.is(BLOOD_ALTAR_PARALLEL_CARD.get());
    }

    public static boolean isBloodMagicSpeedCard(ItemStack stack) {
        return !stack.isEmpty() && stack.is(BLOOD_MAGIC_SPEED_CARD.get());
    }

    static Item.Properties itemProperties(String name) {
        return new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BMAddon.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        BMAddonCells.init();
        ITEMS.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);
    }

    private BMAddonItems() {
    }
}
