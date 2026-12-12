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
                    .icon(() -> new ItemStack(ModItems.CHAOSHAN_BEEF_HOTPOT.get()))
                    .displayItems((parameters, output) -> {
                        // Hotpot & Beef Meatball Chain
                        output.accept(ModItems.CHAOSHAN_BEEF_HOTPOT.get());
                        output.accept(ModItems.CHAOSHAN_BEEF_HOTPOT_BOWL.get());
                        output.accept(ModItems.POUNDED_BEEF_PASTE.get());
                        output.accept(ModItems.RAW_BEEF_MEATBALL.get());
                        output.accept(ModItems.BEEF_MEATBALL.get());
                        output.accept(ModItems.KWAY_TEOW.get());
                        output.accept(ModItems.BEEF_MEATBALL_KWAY_TEOW_SOUP.get());
                        output.accept(ModItems.CLEAR_BEEF_MEATBALL_KWAY_TEOW_SOUP.get());
                        output.accept(ModItems.SHACHA_KWAY_TEOW.get());
                        output.accept(ModItems.CHAOSHAN_PORK_RICE_VERMICELLI.get());
                        output.accept(ModItems.LONGJIANG_PORK_TROTTER_RICE.get());

                        // Condiments
                        output.accept(ModItems.SHACHA_SAUCE.get());
                        output.accept(ModItems.FISH_SAUCE.get());

                        // Lion-Head Goose
                        output.accept(ModItems.LION_HEAD_GOOSE_SPAWN_EGG.get());
                        output.accept(ModItems.GOOSE_EGG.get());
                        output.accept(ModItems.GOOSE_CARCASS.get());
                        output.accept(ModItems.RAW_GOOSE.get());
                        output.accept(ModItems.BRAISED_GOOSE.get());
                        output.accept(ModItems.BRAISED_GOOSE_HEAD_NECK.get());
                        output.accept(ModItems.BRAISED_GOOSE_WINGS.get());
                        output.accept(ModItems.BRAISED_GOOSE_OFFAL_PLATTER.get());

                        // Snacks, Rice Cakes & Seafood
                        output.accept(ModItems.CHAOSHAN_RICE_ROLL.get());
                        output.accept(ModItems.KWAY_TEOW_ROLL.get());
                        output.accept(ModItems.XIAO_MI.get());
                        output.accept(ModItems.OYSTER_OMELETTE.get());
                        output.accept(ModItems.RED_PEACH_KUEH.get());
                        output.accept(ModItems.RADISH_CAKE.get());
                        output.accept(ModItems.PUNING_FRIED_TOFU.get());
                        output.accept(ModItems.DUAL_FLAVOR_ZONGZI.get());
                        output.accept(ModItems.CHAOSHAN_PORK_ROLL.get());
                        output.accept(ModItems.CORN_PANCAKE.get());
                        output.accept(ModItems.SUGAR_SCALLION_PANCAKE.get());
                        output.accept(ModItems.GRASS_JELLY.get());
                        output.accept(ModItems.WHITE_SUGAR_GRASS_JELLY.get());
                        output.accept(ModItems.CLAYPOT_CONGEE_POT.get());
                        output.accept(ModItems.CLAYPOT_CONGEE.get());
                        output.accept(ModItems.FISH_RICE.get());
                        output.accept(ModItems.FISH_ROLL.get());
                        output.accept(ModItems.FISH_DUMPLING.get());
                        output.accept(ModItems.CHAOSHAN_RAW_MARINATED_SEAFOOD_PLATTER.get());
                        output.accept(ModItems.CHAOSHAN_RAW_MARINATED_SEAFOOD.get());

                        // Gongfu Tea
                        output.accept(ModItems.CHAOSHAN_GONGFU_TEA_SET.get());
                        output.accept(ModItems.FENGHUANG_DANCONG_TEA.get());
                        output.accept(ModItems.YASHIXIANG_TEA.get());
                        output.accept(ModItems.YASHIXIANG_LEMON_TEA.get());
                    })
                    .build()
    );

    private ModCreativeTabs() {
    }
}
