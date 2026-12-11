package com.witheart.chaoshandelight.client;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.client.model.LionHeadGooseModel;
import com.witheart.chaoshandelight.client.render.LionHeadGooseRenderer;
import com.witheart.chaoshandelight.client.render.StickyTeethMouthLayer;
import com.witheart.chaoshandelight.registry.ModEntities;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Client-only registration for entity renderers, model layers, and player mouth overlay.
 */
@Mod.EventBusSubscriber(modid = ChaoshanDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LionHeadGooseModel.LAYER_LOCATION, LionHeadGooseModel::createBodyLayer);
        event.registerLayerDefinition(StickyTeethMouthLayer.LAYER_LOCATION, StickyTeethMouthLayer::createLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.LION_HEAD_GOOSE.get(), LionHeadGooseRenderer::new);
        event.registerEntityRenderer(ModEntities.THROWN_GOOSE_EGG.get(), ThrownItemRenderer::new);
    }

    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        ModelPart mouthRoot = event.getEntityModels().bakeLayer(StickyTeethMouthLayer.LAYER_LOCATION);
        for (String skinType : new String[]{"default", "slim"}) {
            PlayerRenderer renderer = event.getSkin(skinType);
            if (renderer != null) {
                renderer.addLayer(new StickyTeethMouthLayer(renderer, mouthRoot));
            }
        }
    }

    @Mod.EventBusSubscriber(modid = ChaoshanDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static final class ClientForgeEvents {
        private ClientForgeEvents() {
        }

        @SubscribeEvent
        public static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event) {
            StickyTeethClientState.clear();
        }
    }
}
