package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * Creative mode tab registration for Chaoshan's Delight.
 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChaoshanDelight.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CHAOSHAN_TAB = CREATIVE_MODE_TABS.register(
            "chaoshan_delight",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.chaoshan_delight"))
                    .icon(() -> new ItemStack(ModItems.BEEF_MEATBALL_KWAY_TEOW_SOUP.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.POUNDED_BEEF_PASTE.get());
                        output.accept(ModItems.RAW_BEEF_MEATBALL.get());
                        output.accept(ModItems.BEEF_MEATBALL.get());
                        output.accept(ModItems.SHACHA_SAUCE.get());
                        output.accept(ModItems.KWAY_TEOW.get());
                        output.accept(ModItems.BEEF_MEATBALL_KWAY_TEOW_SOUP.get());
                        output.accept(ModItems.CHAOSHAN_RICE_ROLL.get());
                        output.accept(ModItems.OYSTER_OMELETTE.get());
                        output.accept(ModItems.RED_PEACH_KUEH.get());
                        output.accept(ModItems.CHAOSHAN_RAW_MARINATED_SEAFOOD.get());
                    })
                    .build()
    );

    private ModCreativeTabs() {
    }
}
