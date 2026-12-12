package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.block.ChaoshanClaypotCongeeBlock;
import com.witheart.chaoshandelight.block.ChaoshanHotpotBlock;
import com.witheart.chaoshandelight.block.ChaoshanRawMarinatedPlatterBlock;
import com.witheart.chaoshandelight.block.GongfuTeaSetBlock;
import com.witheart.chaoshandelight.block.PlaceableContainerFoodBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

/**
 * Block registry for Chaoshan's Delight.
 */
public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ChaoshanDelight.MOD_ID);

    public static final RegistryObject<Block> CHAOSHAN_BEEF_HOTPOT = BLOCKS.register(
            "chaoshan_beef_hotpot",
            () -> new ChaoshanHotpotBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(0.8F)
                            .sound(SoundType.COPPER)
                            .noOcclusion()
            )
    );

    public static final RegistryObject<Block> CHAOSHAN_RAW_MARINATED_SEAFOOD_PLATTER = BLOCKS.register(
            "chaoshan_raw_marinated_seafood_platter",
            () -> new ChaoshanRawMarinatedPlatterBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .strength(0.5F)
                            .sound(SoundType.GLASS)
                            .noOcclusion()
            )
    );

    public static final RegistryObject<Block> CHAOSHAN_GONGFU_TEA_SET = BLOCKS.register(
            "chaoshan_gongfu_tea_set",
            () -> new GongfuTeaSetBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.QUARTZ)
                            .strength(0.5F)
                            .sound(SoundType.GLASS)
                            .noOcclusion()
            )
    );

    public static final RegistryObject<Block> CLAYPOT_CONGEE_POT = BLOCKS.register(
            "claypot_congee_pot",
            () -> new ChaoshanClaypotCongeeBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .strength(0.6F)
                            .sound(SoundType.DECORATED_POT)
                            .noOcclusion()
            )
    );

    private static final VoxelShape BOWL_TALL_SHAPE = Block.box(3.5D, 0.0D, 3.5D, 12.5D, 5.2D, 12.5D);
    private static final VoxelShape BOWL_SHALLOW_SHAPE = Block.box(3.5D, 0.0D, 3.5D, 12.5D, 4.4D, 12.5D);
    private static final VoxelShape WIDE_RICE_BOWL_SHAPE = Block.box(2.8D, 0.0D, 2.8D, 13.2D, 4.4D, 13.2D);
    private static final VoxelShape PLATE_OVAL_SHAPE = Block.box(1.5D, 0.0D, 3.0D, 14.5D, 2.8D, 13.0D);
    private static final VoxelShape SHACHA_JAR_SHAPE = Block.box(4.8D, 0.0D, 4.8D, 11.2D, 7.6D, 11.2D);
    private static final VoxelShape FISH_SAUCE_SHAPE = Block.box(5.5D, 0.0D, 5.5D, 10.5D, 11.3D, 10.5D);
    private static final VoxelShape TEACUP_SHAPE = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 4.5D, 11.0D);
    private static final VoxelShape LEMON_TEA_SHAPE = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 11.8D, 11.0D);
    private static final VoxelShape WIDE_ROUND_PLATE_SHAPE = Block.box(2.2D, 0.0D, 2.2D, 13.8D, 2.6D, 13.8D);
    private static final VoxelShape SMALL_PLATE_SHAPE = Block.box(3.2D, 0.0D, 3.2D, 12.8D, 3.6D, 12.8D);
    private static final VoxelShape STEAMER_SHAPE = Block.box(3.0D, 0.0D, 3.0D, 13.0D, 4.6D, 13.0D);

    public static final RegistryObject<Block> PLACED_BEEF_MEATBALL_KWAY_TEOW_SOUP = registerPlaced(
            "placed_beef_meatball_kway_teow_soup", BOWL_TALL_SHAPE, ModItems.BEEF_MEATBALL_KWAY_TEOW_SOUP, true, 0.34D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CLEAR_BEEF_MEATBALL_KWAY_TEOW_SOUP = registerPlaced(
            "placed_clear_beef_meatball_kway_teow_soup", BOWL_TALL_SHAPE, ModItems.CLEAR_BEEF_MEATBALL_KWAY_TEOW_SOUP, true, 0.34D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CHAOSHAN_PORK_RICE_VERMICELLI = registerPlaced(
            "placed_chaoshan_pork_rice_vermicelli", BOWL_TALL_SHAPE, ModItems.CHAOSHAN_PORK_RICE_VERMICELLI, true, 0.34D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_SHACHA_KWAY_TEOW = registerPlaced(
            "placed_shacha_kway_teow", BOWL_TALL_SHAPE, ModItems.SHACHA_KWAY_TEOW, true, 0.34D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CHAOSHAN_RICE_ROLL = registerPlaced(
            "placed_chaoshan_rice_roll", PLATE_OVAL_SHAPE, ModItems.CHAOSHAN_RICE_ROLL, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CHAOSHAN_BEEF_HOTPOT_BOWL = registerPlaced(
            "placed_chaoshan_beef_hotpot_bowl", BOWL_TALL_SHAPE, ModItems.CHAOSHAN_BEEF_HOTPOT_BOWL, true, 0.34D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CLAYPOT_CONGEE = registerPlaced(
            "placed_claypot_congee", BOWL_TALL_SHAPE, ModItems.CLAYPOT_CONGEE, true, 0.34D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CHAOSHAN_RAW_MARINATED_SEAFOOD = registerPlaced(
            "placed_chaoshan_raw_marinated_seafood", BOWL_SHALLOW_SHAPE, ModItems.CHAOSHAN_RAW_MARINATED_SEAFOOD, false, 0.28D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_GRASS_JELLY = registerPlaced(
            "placed_grass_jelly", BOWL_SHALLOW_SHAPE, ModItems.GRASS_JELLY, false, 0.28D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_WHITE_SUGAR_GRASS_JELLY = registerPlaced(
            "placed_white_sugar_grass_jelly", BOWL_SHALLOW_SHAPE, ModItems.WHITE_SUGAR_GRASS_JELLY, false, 0.28D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_SHACHA_SAUCE = registerPlaced(
            "placed_shacha_sauce", SHACHA_JAR_SHAPE, ModItems.SHACHA_SAUCE, false, 0.45D, SoundType.GLASS, MapColor.TERRACOTTA_BROWN
    );
    public static final RegistryObject<Block> PLACED_FISH_SAUCE = registerPlaced(
            "placed_fish_sauce", FISH_SAUCE_SHAPE, ModItems.FISH_SAUCE, false, 0.65D, SoundType.GLASS, MapColor.COLOR_ORANGE
    );
    public static final RegistryObject<Block> PLACED_FENGHUANG_DANCONG_TEA = registerPlaced(
            "placed_fenghuang_dancong_tea", TEACUP_SHAPE, ModItems.FENGHUANG_DANCONG_TEA, true, 0.30D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_YASHIXIANG_TEA = registerPlaced(
            "placed_yashixiang_tea", TEACUP_SHAPE, ModItems.YASHIXIANG_TEA, true, 0.30D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_YASHIXIANG_LEMON_TEA = registerPlaced(
            "placed_yashixiang_lemon_tea", LEMON_TEA_SHAPE, ModItems.YASHIXIANG_LEMON_TEA, false, 0.72D, SoundType.GLASS, MapColor.COLOR_YELLOW
    );
    public static final RegistryObject<Block> PLACED_LONGJIANG_PORK_TROTTER_RICE = registerPlaced(
            "placed_longjiang_pork_trotter_rice", WIDE_RICE_BOWL_SHAPE, ModItems.LONGJIANG_PORK_TROTTER_RICE, true, 0.30D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_PUNING_FRIED_TOFU = registerPlaced(
            "placed_puning_fried_tofu", PLATE_OVAL_SHAPE, ModItems.PUNING_FRIED_TOFU, true, 0.24D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_BRAISED_GOOSE_HEAD_NECK = registerPlaced(
            "placed_braised_goose_head_neck", PLATE_OVAL_SHAPE, ModItems.BRAISED_GOOSE_HEAD_NECK, true, 0.28D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_BRAISED_GOOSE_WINGS = registerPlaced(
            "placed_braised_goose_wings", PLATE_OVAL_SHAPE, ModItems.BRAISED_GOOSE_WINGS, true, 0.24D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_BRAISED_GOOSE_OFFAL_PLATTER = registerPlaced(
            "placed_braised_goose_offal_platter", WIDE_RICE_BOWL_SHAPE, ModItems.BRAISED_GOOSE_OFFAL_PLATTER, true, 0.26D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CORN_PANCAKE = registerPlaced(
            "placed_corn_pancake", WIDE_ROUND_PLATE_SHAPE, ModItems.CORN_PANCAKE, true, 0.20D, SoundType.DECORATED_POT, MapColor.COLOR_YELLOW
    );
    public static final RegistryObject<Block> PLACED_FISH_RICE = registerPlaced(
            "placed_fish_rice", WIDE_ROUND_PLATE_SHAPE, ModItems.FISH_RICE, false, 0.22D, SoundType.BAMBOO, MapColor.SAND
    );
    public static final RegistryObject<Block> PLACED_OYSTER_OMELETTE = registerPlaced(
            "placed_oyster_omelette", WIDE_ROUND_PLATE_SHAPE, ModItems.OYSTER_OMELETTE, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_BRAISED_GOOSE = registerPlaced(
            "placed_braised_goose", PLATE_OVAL_SHAPE, ModItems.BRAISED_GOOSE, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_RED_PEACH_KUEH = registerPlaced(
            "placed_red_peach_kueh", WIDE_ROUND_PLATE_SHAPE, ModItems.RED_PEACH_KUEH, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_RADISH_CAKE = registerPlaced(
            "placed_radish_cake", PLATE_OVAL_SHAPE, ModItems.RADISH_CAKE, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_XIAO_MI = registerPlaced(
            "placed_xiao_mi", STEAMER_SHAPE, ModItems.XIAO_MI, true, 0.34D, SoundType.BAMBOO, MapColor.WOOD
    );
    public static final RegistryObject<Block> PLACED_KWAY_TEOW_ROLL = registerPlaced(
            "placed_kway_teow_roll", PLATE_OVAL_SHAPE, ModItems.KWAY_TEOW_ROLL, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_SUGAR_SCALLION_PANCAKE = registerPlaced(
            "placed_sugar_scallion_pancake", PLATE_OVAL_SHAPE, ModItems.SUGAR_SCALLION_PANCAKE, false, 0.22D, SoundType.WOOD, MapColor.WOOD
    );
    public static final RegistryObject<Block> PLACED_DUAL_FLAVOR_ZONGZI = registerPlaced(
            "placed_dual_flavor_zongzi", SMALL_PLATE_SHAPE, ModItems.DUAL_FLAVOR_ZONGZI, true, 0.26D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_CHAOSHAN_PORK_ROLL = registerPlaced(
            "placed_chaoshan_pork_roll", PLATE_OVAL_SHAPE, ModItems.CHAOSHAN_PORK_ROLL, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_BEEF_MEATBALL = registerPlaced(
            "placed_beef_meatball", SMALL_PLATE_SHAPE, ModItems.BEEF_MEATBALL, true, 0.24D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_FISH_ROLL = registerPlaced(
            "placed_fish_roll", PLATE_OVAL_SHAPE, ModItems.FISH_ROLL, true, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_FISH_DUMPLING = registerPlaced(
            "placed_fish_dumpling", SMALL_PLATE_SHAPE, ModItems.FISH_DUMPLING, true, 0.24D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_POUNDED_BEEF_PASTE = registerPlaced(
            "placed_pounded_beef_paste", BOWL_SHALLOW_SHAPE, ModItems.POUNDED_BEEF_PASTE, false, 0.24D, SoundType.WOOD, MapColor.WOOD
    );
    public static final RegistryObject<Block> PLACED_RAW_BEEF_MEATBALL = registerPlaced(
            "placed_raw_beef_meatball", PLATE_OVAL_SHAPE, ModItems.RAW_BEEF_MEATBALL, false, 0.22D, SoundType.DECORATED_POT, MapColor.QUARTZ
    );
    public static final RegistryObject<Block> PLACED_KWAY_TEOW = registerPlaced(
            "placed_kway_teow", WIDE_ROUND_PLATE_SHAPE, ModItems.KWAY_TEOW, false, 0.22D, SoundType.BAMBOO, MapColor.SAND
    );
    public static final RegistryObject<Block> PLACED_RAW_GOOSE = registerPlaced(
            "placed_raw_goose", PLATE_OVAL_SHAPE, ModItems.RAW_GOOSE, false, 0.22D, SoundType.WOOD, MapColor.WOOD
    );

    private static RegistryObject<Block> registerPlaced(
            String name,
            VoxelShape shape,
            Supplier<Item> foodItem,
            boolean steaming,
            double steamY,
            SoundType soundType,
            MapColor mapColor
    ) {
        return BLOCKS.register(
                name,
                () -> new PlaceableContainerFoodBlock(
                        BlockBehaviour.Properties.of()
                                .mapColor(mapColor)
                                .strength(0.3F)
                                .sound(soundType)
                                .noOcclusion(),
                        shape,
                        foodItem,
                        steaming,
                        steamY
                )
        );
    }

    private ModBlocks() {
    }
}
