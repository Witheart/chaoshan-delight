package com.witheart.chaoshandelight.item;

import com.witheart.chaoshandelight.registry.ModEffects;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * Chaoshan Gongfu Tea drink that clears Nausea and Sticky Teeth while granting refreshing buffs.
 */
public class ChaoshanTeaItem extends ChaoshanFoodItem {
    private final int hasteTicks;
    private final int speedTicks;

    public ChaoshanTeaItem(
            Properties properties,
            int hasteTicks,
            int speedTicks,
            int comfortTicks,
            @Nullable String tooltipKey
    ) {
        super(properties, Items.GLASS_BOTTLE, 0, comfortTicks, tooltipKey, false);
        this.hasteTicks = hasteTicks;
        this.speedTicks = speedTicks;
        this.drinkable();
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public SoundEvent getDrinkingSound() {
        return SoundEvents.GENERIC_DRINK;
    }

    @Override
    public SoundEvent getEatingSound() {
        return SoundEvents.GENERIC_DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide) {
            entity.removeEffect(MobEffects.CONFUSION);
            entity.removeEffect(ModEffects.STICKY_TEETH.get());
            if (hasteTicks > 0) {
                entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, hasteTicks, 0));
            }
            if (speedTicks > 0) {
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, speedTicks, 0));
            }
        }
        return super.finishUsingItem(stack, level, entity);
    }
}
