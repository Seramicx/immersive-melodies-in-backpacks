package com.bpmelodies;

import com.bpmelodies.common.network.ModNetwork;
import com.bpmelodies.common.network.RequestMelodyListMsg;
import com.bpmelodies.common.playback.ServerDiscTracker;
import com.bpmelodies.common.playback.ServerPlaybackTracker;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class BpMelodiesMod implements ModInitializer {
    public static final String MODID = "bpmelodies";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public static boolean SB_PRESENT = false;
    public static boolean TB_PRESENT = false;
    public static boolean BP_PRESENT = false;

    @Override
    public void onInitialize() {
        SB_PRESENT = FabricLoader.getInstance().isModLoaded("sophisticatedcore");
        TB_PRESENT = FabricLoader.getInstance().isModLoaded("travelersbackpack");
        BP_PRESENT = FabricLoader.getInstance().isModLoaded("backpacked");

        ModNetwork.registerCommon();
        ModNetwork.registerServer();

        ServerTickEvents.END_WORLD_TICK.register(ServerPlaybackTracker::onLevelTick);
        ServerTickEvents.END_WORLD_TICK.register(level -> ServerDiscTracker.getInstance().onLevelTick(level));
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            ServerPlaybackTracker.onServerStopping();
            ServerDiscTracker.getInstance().onServerStopping();
        });
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                RequestMelodyListMsg.sendLibraryTo(handler.player));
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) -> {
            ServerPlaybackTracker.onPlayerChangedLevel(player, destination);
            ServerDiscTracker.getInstance().onPlayerChangedLevel(player);
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
                ServerPlaybackTracker.stopSessionsFor(handler.player.getId()));

        if (!SB_PRESENT && !TB_PRESENT && !BP_PRESENT) {
            LOGGER.info("No supported backpack mod found — bpmelodies will be inactive.");
        }
    }
}
