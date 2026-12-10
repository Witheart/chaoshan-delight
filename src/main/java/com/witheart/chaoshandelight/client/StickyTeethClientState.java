package com.witheart.chaoshandelight.client;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Client-side cache of players currently displaying the Sticky Teeth mouth overlay.
 */
public final class StickyTeethClientState {
    private static final Set<UUID> ACTIVE_PLAYERS = ConcurrentHashMap.newKeySet();

    private StickyTeethClientState() {
    }

    public static void set(UUID playerId, boolean active) {
        if (active) {
            ACTIVE_PLAYERS.add(playerId);
        } else {
            ACTIVE_PLAYERS.remove(playerId);
        }
    }

    public static boolean has(UUID playerId) {
        return ACTIVE_PLAYERS.contains(playerId);
    }

    public static void clear() {
        ACTIVE_PLAYERS.clear();
    }
}
