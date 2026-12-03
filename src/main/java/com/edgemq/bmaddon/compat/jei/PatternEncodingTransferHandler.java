package com.edgemq.bmaddon.compat.jei;

import appeng.api.stacks.GenericStack;
import appeng.integration.modules.itemlists.EncodingHelper;
import appeng.menu.me.items.PatternEncodingTermMenu;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * JEI "+" button for Ara Vitae / Tabula Vitae recipes in the AE2 Pattern Encoding Terminal.
 * <p>
 * AE2 for 26.1 has no JEI integration, so with JEI there is no transfer into the terminal.
 * This handler fills the processing pattern slots the same way AE2's EMI/REI handlers do on 1.21.1
 * ({@link EncodingHelper#encodeProcessingRecipe}); pressing "Encode" with a blank Blood Pattern
 * then turns it into a Blood Pattern (see {@code PatternEncodingTermMenuMixin}).
 * Catalyst slots (the blood orb of Tabula Vitae) are not inputs and are skipped.
 */
public final class PatternEncodingTransferHandler<R> implements IRecipeTransferHandler<PatternEncodingTermMenu, R> {
    private final IRecipeType<R> recipeType;

    public PatternEncodingTransferHandler(IRecipeType<R> recipeType) {
        this.recipeType = recipeType;
    }

    @Override
    public Class<? extends PatternEncodingTermMenu> getContainerClass() {
        return PatternEncodingTermMenu.class;
    }

    /** Empty: works for every menu built on {@link PatternEncodingTermMenu} (terminal part, wireless terminals). */
    @Override
    public Optional<MenuType<PatternEncodingTermMenu>> getMenuType() {
        return Optional.empty();
    }

    @Override
    public IRecipeType<R> getRecipeType() {
        return recipeType;
    }

    @Override
    @Nullable
    public IRecipeTransferError transferRecipe(
            PatternEncodingTermMenu menu,
            R recipe,
            IRecipeSlotsView recipeSlots,
            Player player,
            boolean maxTransfer,
            boolean doTransfer
    ) {
        if (!doTransfer) {
            return null;
        }

        List<List<GenericStack>> inputs = new ArrayList<>();

        for (IRecipeSlotView slot : recipeSlots.getSlotViews(RecipeIngredientRole.INPUT)) {
            List<GenericStack> options = slot.getIngredients(VanillaTypes.ITEM_STACK)
                    .filter(stack -> !stack.isEmpty())
                    .map(GenericStack::fromItemStack)
                    .toList();

            if (!options.isEmpty()) {
                inputs.add(options);
            }
        }

        List<GenericStack> outputs = new ArrayList<>();

        for (IRecipeSlotView slot : recipeSlots.getSlotViews(RecipeIngredientRole.OUTPUT)) {
            slot.getDisplayedItemStack()
                    .filter(stack -> !stack.isEmpty())
                    .map(ItemStack::copy)
                    .map(GenericStack::fromItemStack)
                    .ifPresent(outputs::add);
        }

        if (inputs.isEmpty() || outputs.isEmpty()) {
            return null;
        }

        EncodingHelper.encodeProcessingRecipe(menu, inputs, outputs);
        return null;
    }
}
