package com.witheart.chaoshandelight;

import com.witheart.chaoshandelight.network.ModNetwork;
import com.witheart.chaoshandelight.registry.ModBlocks;
import com.witheart.chaoshandelight.registry.ModCreativeTabs;
import com.witheart.chaoshandelight.registry.ModEffects;
import com.witheart.chaoshandelight.registry.ModEntities;
import com.witheart.chaoshandelight.registry.ModItems;
import com.witheart.chaoshandelight.registry.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Main mod entrypoint for Chaoshan's Delight (潮汕乐事).
 */
@Mod(ChaoshanDelight.MOD_ID)
public class ChaoshanDelight {
    public static final String MOD_ID = "chaoshan_delight";

    public ChaoshanDelight() {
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
        event.enqueueWork(ModNetwork::register);
    }
}
