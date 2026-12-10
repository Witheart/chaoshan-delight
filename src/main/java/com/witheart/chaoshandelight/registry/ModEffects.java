package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.effect.StickyTeethEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * MobEffect registry for Chaoshan's Delight.
 */
public final class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, ChaoshanDelight.MOD_ID);

    public static final RegistryObject<MobEffect> STICKY_TEETH = MOB_EFFECTS.register(
            "sticky_teeth",
            () -> new StickyTeethEffect(MobEffectCategory.NEUTRAL, 0xFFFDF5)
    );

    private ModEffects() {
    }
}
