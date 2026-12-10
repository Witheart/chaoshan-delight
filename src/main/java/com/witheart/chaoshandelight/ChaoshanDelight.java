package com.witheart.chaoshandelight;

import com.witheart.chaoshandelight.registry.ModCreativeTabs;
import com.witheart.chaoshandelight.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Main mod entrypoint for Chaoshan's Delight (潮汕乐事).
 */
@Mod(ChaoshanDelight.MOD_ID)
public class ChaoshanDelight {
    public static final String MOD_ID = "chaoshan_delight";

    public ChaoshanDelight() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
    }
}
