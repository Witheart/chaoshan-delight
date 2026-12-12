package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.block.ChaoshanClaypotCongeeBlock;
import com.witheart.chaoshandelight.block.ChaoshanHotpotBlock;
import com.witheart.chaoshandelight.block.ChaoshanRawMarinatedPlatterBlock;
import com.witheart.chaoshandelight.block.GongfuTeaSetBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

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

    private ModBlocks() {
    }
}
