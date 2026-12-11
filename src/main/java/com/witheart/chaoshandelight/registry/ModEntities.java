package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.entity.LionHeadGooseEntity;
import com.witheart.chaoshandelight.entity.ThrownGooseEggEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * EntityType registry for Chaoshan's Delight.
 */
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ChaoshanDelight.MOD_ID);

    public static final RegistryObject<EntityType<LionHeadGooseEntity>> LION_HEAD_GOOSE = ENTITY_TYPES.register(
            "lion_head_goose",
            () -> EntityType.Builder.of(LionHeadGooseEntity::new, MobCategory.CREATURE)
                    .sized(0.85F, 1.35F)
                    .build(new ResourceLocation(ChaoshanDelight.MOD_ID, "lion_head_goose").toString())
    );

    public static final RegistryObject<EntityType<ThrownGooseEggEntity>> THROWN_GOOSE_EGG = ENTITY_TYPES.register(
            "thrown_goose_egg",
            () -> EntityType.Builder.<ThrownGooseEggEntity>of(ThrownGooseEggEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(new ResourceLocation(ChaoshanDelight.MOD_ID, "thrown_goose_egg").toString())
    );

    private ModEntities() {
    }
}
