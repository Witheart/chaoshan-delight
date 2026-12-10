package com.witheart.chaoshandelight.registry;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.block.ChaoshanHotpotBlock;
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

    private ModBlocks() {
    }
}
