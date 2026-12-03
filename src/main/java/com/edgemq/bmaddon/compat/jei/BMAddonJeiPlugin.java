package com.edgemq.bmaddon.compat.jei;

import com.breakinblocks.neovitae.compat.jei.altar.AraVitaeRecipeCategory;
import com.breakinblocks.neovitae.compat.jei.tabulavitae.TabulaVitaeRecipeCategory;
import com.edgemq.bmaddon.BMAddon;
import com.edgemq.bmaddon.registry.BMAddonItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public final class BMAddonJeiPlugin implements IModPlugin {
    private static final ResourceLocation PLUGIN_UID = ResourceLocation.fromNamespaceAndPath(
            BMAddon.MODID,
            "jei_plugin"
    );

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_UID;
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        ItemStack assembler = new ItemStack(BMAddonItems.BLOOD_ALTAR_ASSEMBLER.get());
        registration.addRecipeCatalyst(assembler, AraVitaeRecipeCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(assembler, TabulaVitaeRecipeCategory.RECIPE_TYPE);
    }

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(
                new PatternEncodingTransferHandler<>(AraVitaeRecipeCategory.RECIPE_TYPE),
                AraVitaeRecipeCategory.RECIPE_TYPE
        );
        registration.addRecipeTransferHandler(
                new PatternEncodingTransferHandler<>(TabulaVitaeRecipeCategory.RECIPE_TYPE),
                TabulaVitaeRecipeCategory.RECIPE_TYPE
        );
    }
}
