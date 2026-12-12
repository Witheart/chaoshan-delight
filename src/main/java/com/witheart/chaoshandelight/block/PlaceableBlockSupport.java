package com.witheart.chaoshandelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/**
 * Shared support-check and stove/campfire simmering helpers for Chaoshan placeable blocks.
 */
public final class PlaceableBlockSupport {
    private static final TagKey<Block> FD_HEAT_SOURCES =
            BlockTags.create(new ResourceLocation("farmersdelight", "heat_sources"));

    private PlaceableBlockSupport() {
    }

    public static boolean canRestOnBlockBelow(LevelReader level, BlockPos pos) {
        BlockState below = level.getBlockState(pos.below());
        return !below.isAir() && !below.canBeReplaced();
    }

    public static boolean isHeatSource(BlockState below) {
        boolean isHeat = below.is(BlockTags.CAMPFIRES)
                || below.is(BlockTags.FIRE)
                || below.is(Blocks.MAGMA_BLOCK)
                || below.is(FD_HEAT_SOURCES);
        if (!isHeat) {
            return false;
        }
        return !below.hasProperty(BlockStateProperties.LIT) || below.getValue(BlockStateProperties.LIT);
    }

    public static void spawnSimmerEffects(Level level, BlockPos pos, RandomSource random, double surfaceY) {
        if (random.nextFloat() < 0.7F) {
            double ox = (random.nextDouble() - 0.5D) * 0.28D;
            double oz = (random.nextDouble() - 0.5D) * 0.28D;
            level.addParticle(
                    ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    pos.getX() + 0.5D + ox,
                    pos.getY() + surfaceY,
                    pos.getZ() + 0.5D + oz,
                    0.0D,
                    0.032D,
                    0.0D
            );
        }
        if (random.nextInt(4) == 0) {
            double ox = (random.nextDouble() - 0.5D) * 0.22D;
            double oz = (random.nextDouble() - 0.5D) * 0.22D;
            level.addParticle(
                    ParticleTypes.BUBBLE_POP,
                    pos.getX() + 0.5D + ox,
                    pos.getY() + surfaceY - 0.12D,
                    pos.getZ() + 0.5D + oz,
                    0.0D,
                    0.02D,
                    0.0D
            );
        }
        if (random.nextInt(18) == 0) {
            level.playLocalSound(
                    pos.getX() + 0.5D,
                    pos.getY() + surfaceY - 0.1D,
                    pos.getZ() + 0.5D,
                    SoundEvents.BUBBLE_COLUMN_BUBBLE_POP,
                    SoundSource.BLOCKS,
                    0.28F,
                    0.9F + random.nextFloat() * 0.25F,
                    false
            );
        }
    }
}
