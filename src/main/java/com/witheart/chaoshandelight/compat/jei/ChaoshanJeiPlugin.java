package com.witheart.chaoshandelight.compat.jei;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.registry.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/**
 * Optional JEI integration adding in-game usage & mechanics descriptions for key Chaoshan items.
 */
@JeiPlugin
public final class ChaoshanJeiPlugin implements IModPlugin {
    private static final ResourceLocation PLUGIN_UID = new ResourceLocation(ChaoshanDelight.MOD_ID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_UID;
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addItemStackInfo(
                new ItemStack(ModItems.CHAOSHAN_BEEF_HOTPOT.get()),
                Component.translatable("jei.chaoshan_delight.info.hotpot")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.CLAYPOT_CONGEE_POT.get()),
                Component.translatable("jei.chaoshan_delight.info.claypot_congee")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.CHAOSHAN_RAW_MARINATED_SEAFOOD_PLATTER.get()),
                Component.translatable("jei.chaoshan_delight.info.raw_marinated_platter")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.CHAOSHAN_GONGFU_TEA_SET.get()),
                Component.translatable("jei.chaoshan_delight.info.gongfu_tea_set")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.GOOSE_CARCASS.get()),
                Component.translatable("jei.chaoshan_delight.info.goose_carcass")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.GOOSE_EGG.get()),
                Component.translatable("jei.chaoshan_delight.info.goose_egg")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.SHACHA_SAUCE.get()),
                Component.translatable("jei.chaoshan_delight.info.shacha_sauce")
        );
        registration.addItemStackInfo(
                new ItemStack(ModItems.FISH_SAUCE.get()),
                Component.translatable("jei.chaoshan_delight.info.fish_sauce")
        );
    }
}
