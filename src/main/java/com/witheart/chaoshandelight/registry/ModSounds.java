package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Custom SoundEvent registry for Chaoshan's Delight.
 */
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ChaoshanDelight.MOD_ID);

    public static final RegistryObject<SoundEvent> GOOSE_AMBIENT =
            register("entity.lion_head_goose.ambient");
    public static final RegistryObject<SoundEvent> GOOSE_HURT =
            register("entity.lion_head_goose.hurt");
    public static final RegistryObject<SoundEvent> GOOSE_DEATH =
            register("entity.lion_head_goose.death");

    public static final RegistryObject<SoundEvent> GOSLING_AMBIENT =
            register("entity.lion_head_goose.gosling_ambient");
    public static final RegistryObject<SoundEvent> GOSLING_HURT =
            register("entity.lion_head_goose.gosling_hurt");
    public static final RegistryObject<SoundEvent> GOSLING_DEATH =
            register("entity.lion_head_goose.gosling_death");

    private ModSounds() {
    }

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(
                name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(ChaoshanDelight.MOD_ID, name))
        );
    }
}
