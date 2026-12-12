package mezz.jei.api.registration;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public interface IRecipeRegistration {
    void addItemStackInfo(ItemStack ingredient, Component... descriptionComponents);
}
