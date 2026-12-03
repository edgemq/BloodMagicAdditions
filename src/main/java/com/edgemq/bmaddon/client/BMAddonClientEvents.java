package com.edgemq.bmaddon.client;

import appeng.api.client.StorageCellModels;
import appeng.client.InitScreens;
import com.edgemq.bmaddon.registry.BMAddonCells;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import com.edgemq.bmaddon.BMAddon;
import com.edgemq.bmaddon.client.screen.BloodAltarAssemblerScreen;
import com.edgemq.bmaddon.client.screen.BloodGeneratorScreen;
import com.edgemq.bmaddon.registry.BMAddonMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(
        modid = BMAddon.MODID,
        value = Dist.CLIENT
)
public final class BMAddonClientEvents {
    @SubscribeEvent
    public static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(BMAddonMenus.BLOOD_GENERATOR.get(), BloodGeneratorScreen::new);
        InitScreens.register(
                event,
                BMAddonMenus.BLOOD_ALTAR_ASSEMBLER.get(),
                BloodAltarAssemblerScreen::new,
                "/screens/blood_altar_assembler.json"
        );
    }

    /**
     * Drive models of the Essentia Vitae cells. Registered on the client only: in AE2 26.1
     * {@link StorageCellModels} references client model classes. Runs before the first resource
     * reload, so AE2 picks the models up when it registers its standalone drive models.
     * The cell LED tint is set in the item definitions (assets/bmaddon/items) via ae2:storage_cell_state.
     */
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (BMAddonCells.CellEntry entry : BMAddonCells.entries()) {
                StorageCellModels.registerModel(entry.cell().get(), entry.driveModel());
            }
        });
    }

    private BMAddonClientEvents() {
    }
}
