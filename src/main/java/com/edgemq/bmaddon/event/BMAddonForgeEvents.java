package com.edgemq.bmaddon.event;

import com.edgemq.bmaddon.BMAddon;
import com.edgemq.bmaddon.blockentity.BloodAltarAssemblerBlockEntity;
import com.edgemq.bmaddon.network.BMAddonNetwork;
import com.edgemq.bmaddon.recipefilter.RecipeFilterReloadListener;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(
        modid = BMAddon.MODID
)
public final class BMAddonForgeEvents {
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            BMAddonNetwork.sendConfigToPlayer(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            BMAddonNetwork.sendConfigToPlayer(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            BMAddonNetwork.sendConfigToPlayer(player);
        }
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddServerReloadListenersEvent event) {
        event.addListener(
                Identifier.fromNamespaceAndPath(BMAddon.MODID, RecipeFilterReloadListener.DIRECTORY),
                new RecipeFilterReloadListener()
        );
    }

    /** Fires after /reload (and on player login): rules and recipes are already reloaded. */
    @SubscribeEvent
    public static void onDatapackSync(OnDatapackSyncEvent event) {
        if (event.getPlayer() == null) {
            BloodAltarAssemblerBlockEntity.refreshAllCraftingProviders();
        }
    }

    private BMAddonForgeEvents() {
    }
}