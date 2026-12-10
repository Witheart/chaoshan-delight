package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.item.ChaoshanFoodItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Item registry for Chaoshan's Delight.
 */
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ChaoshanDelight.MOD_ID);

    public static final RegistryObject<Item> POUNDED_BEEF_PASTE = ITEMS.register(
            "pounded_beef_paste",
            () -> new Item(new Item.Properties().food(rawMeatFood(2, 0.3F)))
    );

    public static final RegistryObject<Item> RAW_BEEF_MEATBALL = ITEMS.register(
            "raw_beef_meatball",
            () -> new Item(new Item.Properties().food(rawMeatFood(2, 0.3F)))
    );

    public static final RegistryObject<Item> BEEF_MEATBALL = ITEMS.register(
            "beef_meatball",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder()
                                    .nutrition(6)
                                    .saturationMod(0.8F)
                                    .meat()
                                    .fast()
                                    .build()
                    ),
                    null,
                    600,
                    0,
                    "tooltip.chaoshan_delight.beef_meatball"
            )
    );

    public static final RegistryObject<Item> SHACHA_SAUCE = ITEMS.register(
            "shacha_sauce",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(new FoodProperties.Builder().nutrition(2).saturationMod(0.4F).build()),
                    Items.GLASS_BOTTLE,
                    0,
                    0,
                    "tooltip.chaoshan_delight.shacha_sauce"
            )
    );

    public static final RegistryObject<Item> KWAY_TEOW = ITEMS.register(
            "kway_teow",
            () -> new Item(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).build()
                    )
            )
    );

    public static final RegistryObject<Item> BEEF_MEATBALL_KWAY_TEOW_SOUP = ITEMS.register(
            "beef_meatball_kway_teow_soup",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(14).saturationMod(0.9F).build()),
                    Items.BOWL,
                    3600,
                    3600,
                    "tooltip.chaoshan_delight.beef_meatball_kway_teow_soup"
            )
    );

    public static final RegistryObject<Item> CHAOSHAN_RICE_ROLL = ITEMS.register(
            "chaoshan_rice_roll",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(10).saturationMod(0.85F).build()),
                    Items.BOWL,
                    2400,
                    0,
                    "tooltip.chaoshan_delight.chaoshan_rice_roll"
            )
    );

    public static final RegistryObject<Item> OYSTER_OMELETTE = ITEMS.register(
            "oyster_omelette",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .food(new FoodProperties.Builder().nutrition(11).saturationMod(0.85F).build()),
                    null,
                    2400,
                    1800,
                    "tooltip.chaoshan_delight.oyster_omelette"
            )
    );

    public static final RegistryObject<Item> RED_PEACH_KUEH = ITEMS.register(
            "red_peach_kueh",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(8)
                                    .saturationMod(0.8F)
                                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1.0F)
                                    .build()),
                    null,
                    0,
                    2400,
                    "tooltip.chaoshan_delight.red_peach_kueh"
            )
    );

    public static final RegistryObject<Item> CHAOSHAN_RAW_MARINATED_SEAFOOD = ITEMS.register(
            "chaoshan_raw_marinated_seafood",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder()
                                    .nutrition(14)
                                    .saturationMod(1.0F)
                                    .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3600, 0), 1.0F)
                                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3600, 0), 1.0F)
                                    .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 240, 0), 0.15F)
                                    .build()),
                    Items.BOWL,
                    3600,
                    0,
                    "tooltip.chaoshan_delight.chaoshan_raw_marinated_seafood"
            )
    );

    private ModItems() {
    }

    private static FoodProperties rawMeatFood(int nutrition, float saturationMod) {
        return new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturationMod)
                .meat()
                .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 300, 0), 0.3F)
                .build();
    }
}
