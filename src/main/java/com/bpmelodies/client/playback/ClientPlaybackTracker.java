package com.bpmelodies.client.playback;

import com.bpmelodies.common.network.BackpackPlayStartMsg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import javax.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public final class ClientPlaybackTracker {
    private static final Map<UUID, BackpackPlaybackSession> SESSIONS = new HashMap<>();
    private static WeakReference<ClientLevel> lastLevel = new WeakReference<>(null);

    private ClientPlaybackTracker() {}

    public static void start(BackpackPlayStartMsg msg) {
        syncLevel();
        BackpackPlaybackSession existing = SESSIONS.get(msg.storageUuid());
        if (existing != null) existing.cancelActive();
        SESSIONS.put(msg.storageUuid(), new BackpackPlaybackSession(
                msg.storageUuid(), msg.instrumentItemId(), msg.melodyId(),
                msg.startGameTime(), msg.sourceEntityId(), msg.sourceBlockPos()));
    }

    public static void stop(UUID storageUuid) {
        BackpackPlaybackSession s = SESSIONS.remove(storageUuid);
        if (s != null) s.stop();
    }

    public static boolean isPlaying(UUID storageUuid) {
        return SESSIONS.containsKey(storageUuid);
    }

    @Nullable
    public static ResourceLocation getCurrentMelody(UUID storageUuid) {
        BackpackPlaybackSession s = SESSIONS.get(storageUuid);
        return s == null ? null : s.melodyId;
    }

    public static void clearAll() {
        for (BackpackPlaybackSession s : SESSIONS.values()) s.stop();
        SESSIONS.clear();
        ClientDiscTracker.getInstance().clearAll();
    }

    // a start can arrive in the same frame as the level swap, before tick() would have cleared the old level
    public static void syncLevel() {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != lastLevel.get()) {
            clearAll();
            lastLevel = new WeakReference<>(level);
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        syncLevel();
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || Minecraft.getInstance().isPaused()) return;
        long now = level.getGameTime();
        Iterator<Map.Entry<UUID, BackpackPlaybackSession>> it = SESSIONS.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, BackpackPlaybackSession> e = it.next();
            BackpackPlaybackSession s = e.getValue();
            s.tick();
            if (s.ended(now)) {
                s.stop();
                it.remove();
            }
        }
    }
}
