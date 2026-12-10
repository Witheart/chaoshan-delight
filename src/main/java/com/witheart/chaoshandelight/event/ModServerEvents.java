package com.witheart.chaoshandelight.event;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.network.ModNetwork;
import com.witheart.chaoshandelight.network.StickyTeethSyncPacket;
import com.witheart.chaoshandelight.registry.ModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

/**
 * Server-side sync for Sticky Teeth (粘牙) so other players see the sugar crumb overlay.
 */
@Mod.EventBusSubscriber(modid = ChaoshanDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ModServerEvents {
    private ModServerEvents() {
    }

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        if (event.getEntity() instanceof ServerPlayer player
                && event.getEffectInstance().getEffect() == ModEffects.STICKY_TEETH.get()) {
            ModNetwork.CHANNEL.send(
                    PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player),
                    new StickyTeethSyncPacket(player.getUUID(), true)
            );
        }
    }

    @SubscribeEvent
    public static void onEffectExpired(MobEffectEvent.Expired event) {
        syncRemovedIfSticky(event.getEntity(), event.getEffectInstance());
    }

    @SubscribeEvent
    public static void onEffectRemoved(MobEffectEvent.Remove event) {
        syncRemovedIfSticky(event.getEntity(), event.getEffectInstance());
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getTarget() instanceof ServerPlayer target
                && event.getEntity() instanceof ServerPlayer viewer
                && target.hasEffect(ModEffects.STICKY_TEETH.get())) {
            ModNetwork.CHANNEL.send(
                    PacketDistributor.PLAYER.with(() -> viewer),
                    new StickyTeethSyncPacket(target.getUUID(), true)
            );
        }
    }

    private static void syncRemovedIfSticky(net.minecraft.world.entity.LivingEntity entity, MobEffectInstance instance) {
        if (entity instanceof ServerPlayer player
                && instance != null
                && instance.getEffect() == ModEffects.STICKY_TEETH.get()) {
            ModNetwork.CHANNEL.send(
                    PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player),
                    new StickyTeethSyncPacket(player.getUUID(), false)
            );
        }
    }
}
