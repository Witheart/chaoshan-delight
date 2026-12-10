package com.witheart.chaoshandelight.event;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.entity.LionHeadGooseEntity;
import com.witheart.chaoshandelight.registry.ModEntities;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Mod-bus event handlers for entity attributes and natural spawn placements.
 */
@Mod.EventBusSubscriber(modid = ChaoshanDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModCommonEvents {
    private ModCommonEvents() {
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.LION_HEAD_GOOSE.get(), LionHeadGooseEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(
                ModEntities.LION_HEAD_GOOSE.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE
        );
    }
}
