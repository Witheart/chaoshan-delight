package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.item.ChaoshanFoodItem;
import com.witheart.chaoshandelight.item.ChaoshanTeaItem;
import com.witheart.chaoshandelight.item.GooseEggItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.ForgeSpawnEggItem;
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
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(rawMeatFood(2, 0.3F)),
                    null,
                    0,
                    0,
                    null
            ).placeable(ModBlocks.PLACED_POUNDED_BEEF_PASTE)
    );

    public static final RegistryObject<Item> RAW_BEEF_MEATBALL = ITEMS.register(
            "raw_beef_meatball",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(rawMeatFood(2, 0.3F)),
                    null,
                    0,
                    0,
                    null
            ).placeable(ModBlocks.PLACED_RAW_BEEF_MEATBALL)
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
            ).placeable(ModBlocks.PLACED_BEEF_MEATBALL)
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
            ).placeable(ModBlocks.PLACED_SHACHA_SAUCE).placeOnRightClick()
    );

    public static final RegistryObject<Item> KWAY_TEOW = ITEMS.register(
            "kway_teow",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).build()
                    ),
                    null,
                    0,
                    0,
                    null
            ).placeable(ModBlocks.PLACED_KWAY_TEOW)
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
            ).placeable(ModBlocks.PLACED_BEEF_MEATBALL_KWAY_TEOW_SOUP)
    );

    public static final RegistryObject<Item> CLEAR_BEEF_MEATBALL_KWAY_TEOW_SOUP = ITEMS.register(
            "clear_beef_meatball_kway_teow_soup",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(12).saturationMod(0.9F).build()),
                    Items.BOWL,
                    3000,
                    3000,
                    "tooltip.chaoshan_delight.clear_beef_meatball_kway_teow_soup"
            ).placeable(ModBlocks.PLACED_CLEAR_BEEF_MEATBALL_KWAY_TEOW_SOUP)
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
            ).placeable(ModBlocks.PLACED_CHAOSHAN_RICE_ROLL)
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
            ).placeable(ModBlocks.PLACED_OYSTER_OMELETTE)
    );

    public static final RegistryObject<Item> RED_PEACH_KUEH = ITEMS.register(
            "red_peach_kueh",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(9)
                                    .saturationMod(0.85F)
                                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1.0F)
                                    .build()),
                    null,
                    0,
                    2400,
                    "tooltip.chaoshan_delight.red_peach_kueh"
            ).placeable(ModBlocks.PLACED_RED_PEACH_KUEH)
    );

    public static final RegistryObject<Item> CHAOSHAN_RAW_MARINATED_SEAFOOD = ITEMS.register(
            "chaoshan_raw_marinated_seafood",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder()
                                    .nutrition(9)
                                    .saturationMod(0.85F)
                                    .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3600, 0), 1.0F)
                                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3600, 0), 1.0F)
                                    .build()),
                    Items.BOWL,
                    3600,
                    0,
                    "tooltip.chaoshan_delight.chaoshan_raw_marinated_seafood",
                    false,
                    true
            ).placeable(ModBlocks.PLACED_CHAOSHAN_RAW_MARINATED_SEAFOOD)
    );

    public static final RegistryObject<Item> GOOSE_CARCASS = ITEMS.register(
            "goose_carcass",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().stacksTo(1),
                    null,
                    0,
                    0,
                    "tooltip.chaoshan_delight.goose_carcass"
            )
    );

    public static final RegistryObject<Item> RAW_GOOSE = ITEMS.register(
            "raw_goose",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(rawMeatFood(3, 0.3F)),
                    null,
                    0,
                    0,
                    null
            ).placeable(ModBlocks.PLACED_RAW_GOOSE)
    );

    public static final RegistryObject<Item> BRAISED_GOOSE = ITEMS.register(
            "braised_goose",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F).meat().build()
                    ),
                    null,
                    3600,
                    2400,
                    "tooltip.chaoshan_delight.braised_goose"
            ).placeable(ModBlocks.PLACED_BRAISED_GOOSE)
    );

    public static final RegistryObject<Item> BRAISED_GOOSE_HEAD_NECK = ITEMS.register(
            "braised_goose_head_neck",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder()
                                    .nutrition(12)
                                    .saturationMod(0.95F)
                                    .meat()
                                    .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 0), 1.0F)
                                    .build()
                    ),
                    null,
                    4200,
                    3600,
                    "tooltip.chaoshan_delight.braised_goose_head_neck"
            ).placeable(ModBlocks.PLACED_BRAISED_GOOSE_HEAD_NECK)
    );

    public static final RegistryObject<Item> BRAISED_GOOSE_WINGS = ITEMS.register(
            "braised_goose_wings",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F).meat().fast().build()
                    ),
                    null,
                    2400,
                    1800,
                    "tooltip.chaoshan_delight.braised_goose_wings"
            ).placeable(ModBlocks.PLACED_BRAISED_GOOSE_WINGS)
    );

    public static final RegistryObject<Item> BRAISED_GOOSE_OFFAL_PLATTER = ITEMS.register(
            "braised_goose_offal_platter",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(14).saturationMod(0.95F).meat().build()),
                    Items.BOWL,
                    4800,
                    4800,
                    "tooltip.chaoshan_delight.braised_goose_offal_platter"
            ).placeable(ModBlocks.PLACED_BRAISED_GOOSE_OFFAL_PLATTER)
    );

    public static final RegistryObject<Item> LION_HEAD_GOOSE_SPAWN_EGG = ITEMS.register(
            "lion_head_goose_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LION_HEAD_GOOSE, 0x8C7B6B, 0x3A2E28, new Item.Properties())
    );

    public static final RegistryObject<Item> SUGAR_SCALLION_PANCAKE = ITEMS.register(
            "sugar_scallion_pancake",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(7)
                                    .saturationMod(0.75F)
                                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0F)
                                    .effect(() -> new MobEffectInstance(ModEffects.STICKY_TEETH.get(), 300, 0), 1.0F)
                                    .build()),
                    null,
                    0,
                    0,
                    "tooltip.chaoshan_delight.sugar_scallion_pancake"
            ).placeable(ModBlocks.PLACED_SUGAR_SCALLION_PANCAKE)
    );

    public static final RegistryObject<Item> KWAY_TEOW_ROLL = ITEMS.register(
            "kway_teow_roll",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(9).saturationMod(0.8F).build()
                    ),
                    null,
                    1800,
                    0,
                    "tooltip.chaoshan_delight.kway_teow_roll"
            ).placeable(ModBlocks.PLACED_KWAY_TEOW_ROLL)
    );

    public static final RegistryObject<Item> XIAO_MI = ITEMS.register(
            "xiao_mi",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(6).saturationMod(0.75F).fast().build()
                    ),
                    null,
                    1200,
                    0,
                    "tooltip.chaoshan_delight.xiao_mi"
            ).placeable(ModBlocks.PLACED_XIAO_MI)
    );

    public static final RegistryObject<Item> CHAOSHAN_BEEF_HOTPOT = ITEMS.register(
            "chaoshan_beef_hotpot",
            () -> new BlockItem(ModBlocks.CHAOSHAN_BEEF_HOTPOT.get(), new Item.Properties().stacksTo(1))
    );

    public static final RegistryObject<Item> CHAOSHAN_BEEF_HOTPOT_BOWL = ITEMS.register(
            "chaoshan_beef_hotpot_bowl",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(12).saturationMod(0.95F).build()),
                    Items.BOWL,
                    4800,
                    4800,
                    "tooltip.chaoshan_delight.chaoshan_beef_hotpot_bowl"
            ).placeable(ModBlocks.PLACED_CHAOSHAN_BEEF_HOTPOT_BOWL)
    );

    public static final RegistryObject<Item> SHACHA_KWAY_TEOW = ITEMS.register(
            "shacha_kway_teow",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(12).saturationMod(0.9F).build()),
                    Items.BOWL,
                    3000,
                    1800,
                    "tooltip.chaoshan_delight.shacha_kway_teow"
            ).placeable(ModBlocks.PLACED_SHACHA_KWAY_TEOW)
    );

    public static final RegistryObject<Item> FISH_SAUCE = ITEMS.register(
            "fish_sauce",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(new FoodProperties.Builder().nutrition(1).saturationMod(0.2F).build()),
                    Items.GLASS_BOTTLE,
                    0,
                    0,
                    "tooltip.chaoshan_delight.fish_sauce"
            ).drinkable().placeable(ModBlocks.PLACED_FISH_SAUCE).placeOnRightClick()
    );

    public static final RegistryObject<Item> GRASS_JELLY = ITEMS.register(
            "grass_jelly",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder()
                                    .nutrition(6)
                                    .saturationMod(0.6F)
                                    .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F)
                                    .build()),
                    Items.BOWL,
                    0,
                    1200,
                    "tooltip.chaoshan_delight.grass_jelly",
                    true
            ).placeable(ModBlocks.PLACED_GRASS_JELLY)
    );

    public static final RegistryObject<Item> WHITE_SUGAR_GRASS_JELLY = ITEMS.register(
            "white_sugar_grass_jelly",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder()
                                    .nutrition(6)
                                    .saturationMod(0.6F)
                                    .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F)
                                    .build()),
                    Items.BOWL,
                    0,
                    1200,
                    "tooltip.chaoshan_delight.white_sugar_grass_jelly",
                    true
            ).placeable(ModBlocks.PLACED_WHITE_SUGAR_GRASS_JELLY)
    );

    public static final RegistryObject<Item> CHAOSHAN_RAW_MARINATED_SEAFOOD_PLATTER = ITEMS.register(
            "chaoshan_raw_marinated_seafood_platter",
            () -> new BlockItem(ModBlocks.CHAOSHAN_RAW_MARINATED_SEAFOOD_PLATTER.get(), new Item.Properties().stacksTo(1))
    );

    public static final RegistryObject<Item> CLAYPOT_CONGEE_POT = ITEMS.register(
            "claypot_congee_pot",
            () -> new BlockItem(ModBlocks.CLAYPOT_CONGEE_POT.get(), new Item.Properties().stacksTo(1))
    );

    public static final RegistryObject<Item> CLAYPOT_CONGEE = ITEMS.register(
            "claypot_congee",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(14).saturationMod(0.95F).build()),
                    Items.BOWL,
                    3600,
                    4800,
                    "tooltip.chaoshan_delight.claypot_congee"
            ).placeable(ModBlocks.PLACED_CLAYPOT_CONGEE)
    );

    public static final RegistryObject<Item> RADISH_CAKE = ITEMS.register(
            "radish_cake",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
                    ),
                    null,
                    1800,
                    0,
                    "tooltip.chaoshan_delight.radish_cake"
            ).placeable(ModBlocks.PLACED_RADISH_CAKE)
    );

    public static final RegistryObject<Item> FISH_RICE = ITEMS.register(
            "fish_rice",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F).build()
                    ),
                    null,
                    2400,
                    1200,
                    "tooltip.chaoshan_delight.fish_rice"
            ).placeable(ModBlocks.PLACED_FISH_RICE)
    );

    public static final RegistryObject<Item> FISH_ROLL = ITEMS.register(
            "fish_roll",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(8).saturationMod(0.85F).fast().build()
                    ),
                    null,
                    1800,
                    0,
                    "tooltip.chaoshan_delight.fish_roll"
            ).placeable(ModBlocks.PLACED_FISH_ROLL)
    );

    public static final RegistryObject<Item> FISH_DUMPLING = ITEMS.register(
            "fish_dumpling",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(8).saturationMod(0.85F).fast().build()
                    ),
                    null,
                    1800,
                    1200,
                    "tooltip.chaoshan_delight.fish_dumpling"
            ).placeable(ModBlocks.PLACED_FISH_DUMPLING)
    );

    public static final RegistryObject<Item> PUNING_FRIED_TOFU = ITEMS.register(
            "puning_fried_tofu",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build()
                    ),
                    null,
                    1200,
                    1800,
                    "tooltip.chaoshan_delight.puning_fried_tofu"
            ).placeable(ModBlocks.PLACED_PUNING_FRIED_TOFU)
    );

    public static final RegistryObject<Item> DUAL_FLAVOR_ZONGZI = ITEMS.register(
            "dual_flavor_zongzi",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(12).saturationMod(0.95F).build()
                    ),
                    null,
                    3600,
                    3600,
                    "tooltip.chaoshan_delight.dual_flavor_zongzi"
            ).placeable(ModBlocks.PLACED_DUAL_FLAVOR_ZONGZI)
    );

    public static final RegistryObject<Item> CHAOSHAN_PORK_ROLL = ITEMS.register(
            "chaoshan_pork_roll",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).meat().build()
                    ),
                    null,
                    2400,
                    0,
                    "tooltip.chaoshan_delight.chaoshan_pork_roll"
            ).placeable(ModBlocks.PLACED_CHAOSHAN_PORK_ROLL)
    );

    public static final RegistryObject<Item> CORN_PANCAKE = ITEMS.register(
            "corn_pancake",
            () -> new ChaoshanFoodItem(
                    new Item.Properties().food(
                            new FoodProperties.Builder()
                                    .nutrition(7)
                                    .saturationMod(0.75F)
                                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0F)
                                    .build()
                    ),
                    null,
                    0,
                    1800,
                    "tooltip.chaoshan_delight.corn_pancake"
            ).placeable(ModBlocks.PLACED_CORN_PANCAKE)
    );

    public static final RegistryObject<Item> CHAOSHAN_PORK_RICE_VERMICELLI = ITEMS.register(
            "chaoshan_pork_rice_vermicelli",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(12).saturationMod(0.9F).meat().build()),
                    Items.BOWL,
                    3000,
                    3000,
                    "tooltip.chaoshan_delight.chaoshan_pork_rice_vermicelli"
            ).placeable(ModBlocks.PLACED_CHAOSHAN_PORK_RICE_VERMICELLI)
    );

    public static final RegistryObject<Item> LONGJIANG_PORK_TROTTER_RICE = ITEMS.register(
            "longjiang_pork_trotter_rice",
            () -> new ChaoshanFoodItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.BOWL)
                            .food(new FoodProperties.Builder().nutrition(14).saturationMod(0.95F).meat().build()),
                    Items.BOWL,
                    4800,
                    4800,
                    "tooltip.chaoshan_delight.longjiang_pork_trotter_rice"
            ).placeable(ModBlocks.PLACED_LONGJIANG_PORK_TROTTER_RICE)
    );

    public static final RegistryObject<Item> GOOSE_EGG = ITEMS.register(
            "goose_egg",
            () -> new GooseEggItem(new Item.Properties().stacksTo(16))
    );

    public static final RegistryObject<Item> FENGHUANG_DANCONG_TEA = ITEMS.register(
            "fenghuang_dancong_tea",
            () -> new ChaoshanTeaItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(new FoodProperties.Builder().nutrition(1).saturationMod(0.6F).alwaysEat().build()),
                    2400,
                    0,
                    2400,
                    "tooltip.chaoshan_delight.fenghuang_dancong_tea"
            ).placeable(ModBlocks.PLACED_FENGHUANG_DANCONG_TEA)
    );

    public static final RegistryObject<Item> YASHIXIANG_TEA = ITEMS.register(
            "yashixiang_tea",
            () -> new ChaoshanTeaItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(new FoodProperties.Builder().nutrition(2).saturationMod(0.65F).alwaysEat().build()),
                    2400,
                    1200,
                    3000,
                    "tooltip.chaoshan_delight.yashixiang_tea"
            ).placeable(ModBlocks.PLACED_YASHIXIANG_TEA)
    );

    public static final RegistryObject<Item> YASHIXIANG_LEMON_TEA = ITEMS.register(
            "yashixiang_lemon_tea",
            () -> new ChaoshanTeaItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .craftRemainder(Items.GLASS_BOTTLE)
                            .food(new FoodProperties.Builder().nutrition(4).saturationMod(0.75F).alwaysEat().build()),
                    2400,
                    2400,
                    3000,
                    "tooltip.chaoshan_delight.yashixiang_lemon_tea"
            ).placeable(ModBlocks.PLACED_YASHIXIANG_LEMON_TEA)
    );

    public static final RegistryObject<Item> CHAOSHAN_GONGFU_TEA_SET = ITEMS.register(
            "chaoshan_gongfu_tea_set",
            () -> new BlockItem(ModBlocks.CHAOSHAN_GONGFU_TEA_SET.get(), new Item.Properties().stacksTo(1))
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
