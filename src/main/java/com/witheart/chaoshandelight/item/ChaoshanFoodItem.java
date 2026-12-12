package com.witheart.chaoshandelight.item;

import com.witheart.chaoshandelight.ChaoshanDelight;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.Advancement;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Food item supporting container return, Farmer's Delight buffs, fire extinguishing, and localized tooltips.
 */
public class ChaoshanFoodItem extends Item {
    private static final ResourceLocation FD_NOURISHMENT = new ResourceLocation("farmersdelight", "nourishment");
    private static final ResourceLocation FD_COMFORT = new ResourceLocation("farmersdelight", "comfort");
    private static final ResourceLocation POISON_ADVANCEMENT = new ResourceLocation(ChaoshanDelight.MOD_ID, "chaoshan_poison");

    @Nullable
    private final Item containerItem;
    private final int nourishmentTicks;
    private final int comfortTicks;
    @Nullable
    private final String tooltipKey;
    private final boolean extinguishesFire;
    private final boolean rawMarinatedPoison;
    private boolean drinkable;

    public ChaoshanFoodItem(
            Properties properties,
            @Nullable Item containerItem,
            int nourishmentTicks,
            int comfortTicks,
            @Nullable String tooltipKey
    ) {
        this(properties, containerItem, nourishmentTicks, comfortTicks, tooltipKey, false, false);
    }

    public ChaoshanFoodItem(
            Properties properties,
            @Nullable Item containerItem,
            int nourishmentTicks,
            int comfortTicks,
            @Nullable String tooltipKey,
            boolean extinguishesFire
    ) {
        this(properties, containerItem, nourishmentTicks, comfortTicks, tooltipKey, extinguishesFire, false);
    }

    public ChaoshanFoodItem(
            Properties properties,
            @Nullable Item containerItem,
            int nourishmentTicks,
            int comfortTicks,
            @Nullable String tooltipKey,
            boolean extinguishesFire,
            boolean rawMarinatedPoison
    ) {
        super(properties);
        this.containerItem = containerItem;
        this.nourishmentTicks = nourishmentTicks;
        this.comfortTicks = comfortTicks;
        this.tooltipKey = tooltipKey;
        this.extinguishesFire = extinguishesFire;
        this.rawMarinatedPoison = rawMarinatedPoison;
    }

    public ChaoshanFoodItem drinkable() {
        this.drinkable = true;
        return this;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return this.drinkable ? UseAnim.DRINK : super.getUseAnimation(stack);
    }

    @Override
    public SoundEvent getDrinkingSound() {
        return this.drinkable ? SoundEvents.GENERIC_DRINK : super.getDrinkingSound();
    }

    @Override
    public SoundEvent getEatingSound() {
        return this.drinkable ? SoundEvents.GENERIC_DRINK : super.getEatingSound();
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide) {
            if (extinguishesFire) {
                entity.clearFire();
            }
            if (rawMarinatedPoison && level.getRandom().nextFloat() < 0.25F) {
                entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 300, 0));
                if (entity instanceof ServerPlayer serverPlayer && serverPlayer.getServer() != null) {
                    Advancement adv = serverPlayer.getServer().getAdvancements().getAdvancement(POISON_ADVANCEMENT);
                    if (adv != null) {
                        serverPlayer.getAdvancements().award(adv, "poisoned_by_raw_marinated");
                    }
                }
            }
            applyOptionalEffect(entity, FD_NOURISHMENT, nourishmentTicks);
            applyOptionalEffect(entity, FD_COMFORT, comfortTicks);
        }
        if (containerItem != null && entity instanceof Player player && !player.getAbilities().instabuild) {
            ItemStack containerStack = new ItemStack(containerItem);
            if (result.isEmpty()) {
                return containerStack;
            }
            if (!player.getInventory().add(containerStack)) {
                player.drop(containerStack, false);
            }
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (tooltipKey != null) {
            tooltip.add(Component.translatable(tooltipKey).withStyle(ChatFormatting.GRAY));
        }
        super.appendHoverText(stack, level, tooltip, flag);
    }

    private static void applyOptionalEffect(LivingEntity entity, ResourceLocation effectId, int durationTicks) {
        if (durationTicks <= 0) {
            return;
        }
        MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(effectId);
        if (effect != null) {
            entity.addEffect(new MobEffectInstance(effect, durationTicks, 0));
        }
    }
}
