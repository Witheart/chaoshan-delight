package com.witheart.chaoshandelight.network;

import com.witheart.chaoshandelight.client.StickyTeethClientState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

/**
 * Server-to-client packet syncing which players currently have the Sticky Teeth (粘牙) effect.
 */
public record StickyTeethSyncPacket(UUID playerId, boolean active) {
    public static void encode(StickyTeethSyncPacket msg, FriendlyByteBuf buf) {
        buf.writeUUID(msg.playerId);
        buf.writeBoolean(msg.active);
    }

    public static StickyTeethSyncPacket decode(FriendlyByteBuf buf) {
        return new StickyTeethSyncPacket(buf.readUUID(), buf.readBoolean());
    }

    public static void handle(StickyTeethSyncPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> StickyTeethClientState.set(msg.playerId, msg.active))
        );
        ctx.get().setPacketHandled(true);
    }
}
