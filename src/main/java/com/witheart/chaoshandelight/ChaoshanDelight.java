package com.witheart.chaoshandelight;

import com.witheart.chaoshandelight.config.ChaoshanConfig;
import com.witheart.chaoshandelight.entity.ThrownGooseEggEntity;
import com.witheart.chaoshandelight.network.ModNetwork;
import com.witheart.chaoshandelight.registry.ModBlocks;
import com.witheart.chaoshandelight.registry.ModCreativeTabs;
import com.witheart.chaoshandelight.registry.ModEffects;
import com.witheart.chaoshandelight.registry.ModEntities;
import com.witheart.chaoshandelight.registry.ModItems;
import com.witheart.chaoshandelight.registry.ModSounds;
import net.minecraft.Util;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Main mod entrypoint for Chaoshan's Delight (潮汕乐事).
 */
@Mod(ChaoshanDelight.MOD_ID)
public class ChaoshanDelight {
    public static final String MOD_ID = "chaoshan_delight";

    public ChaoshanDelight() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ChaoshanConfig.SPEC);
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModEffects.MOB_EFFECTS.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModNetwork.register();
            registerDispenserBehaviors();
            registerCompostables();
        });
    }

    private static void registerDispenserBehaviors() {
        DispenserBlock.registerBehavior(ModItems.GOOSE_EGG.get(), new AbstractProjectileDispenseBehavior() {
            @Override
            protected Projectile getProjectile(Level level, Position position, ItemStack stack) {
                return Util.make(new ThrownGooseEggEntity(level, position.x(), position.y(), position.z()),
                        egg -> egg.setItem(stack));
            }
        });
    }

    private static void registerCompostables() {
        ComposterBlock.COMPOSTABLES.put(ModItems.KWAY_TEOW.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(ModItems.GRASS_JELLY.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ModItems.WHITE_SUGAR_GRASS_JELLY.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ModItems.RED_PEACH_KUEH.get(), 0.85F);
        ComposterBlock.COMPOSTABLES.put(ModItems.RADISH_CAKE.get(), 0.85F);
        ComposterBlock.COMPOSTABLES.put(ModItems.PUNING_FRIED_TOFU.get(), 0.85F);
        ComposterBlock.COMPOSTABLES.put(ModItems.CORN_PANCAKE.get(), 0.85F);
        ComposterBlock.COMPOSTABLES.put(ModItems.SUGAR_SCALLION_PANCAKE.get(), 0.85F);
    }
}
