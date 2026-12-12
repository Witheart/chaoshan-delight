package com.witheart.chaoshandelight.block;

import com.witheart.chaoshandelight.registry.ModEffects;
import com.witheart.chaoshandelight.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Placeable Chaoshan Gongfu Tea Set holding 3 cups of hot tea; right-click to drink & cure Nausea/Sticky Teeth.
 */
public class GongfuTeaSetBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty SERVINGS = IntegerProperty.create("servings", 0, 3);
    private static final VoxelShape SHAPE = Block.box(1.5D, 0.0D, 1.5D, 14.5D, 6.5D, 14.5D);
    private static final ResourceLocation FD_COMFORT = new ResourceLocation("farmersdelight", "comfort");

    public GongfuTeaSetBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(FACING, Direction.NORTH)
                        .setValue(SERVINGS, 3)
        );
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite())
                .setValue(SERVINGS, 3);
    }

    @Override
    public InteractionResult use(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit
    ) {
        int servings = state.getValue(SERVINGS);
        ItemStack heldStack = player.getItemInHand(hand);

        if (servings <= 0) {
            if (isRefillItem(heldStack)) {
                if (!level.isClientSide) {
                    if (!player.getAbilities().instabuild) {
                        heldStack.shrink(1);
                        ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
                        if (!player.getInventory().add(bottle)) {
                            player.drop(bottle, false);
                        }
                    }
                    level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 0.7F, 1.0F);
                    level.setBlock(pos, state.setValue(SERVINGS, 3), 3);
                    player.displayClientMessage(Component.translatable("message.chaoshan_delight.tea_refilled"), true);
                }
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
            if (!level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.chaoshan_delight.tea_empty"), true);
            }
            return InteractionResult.SUCCESS;
        }

        if (!level.isClientSide) {
            player.removeEffect(MobEffects.CONFUSION);
            player.removeEffect(ModEffects.STICKY_TEETH.get());
            player.getFoodData().eat(1, 0.6F);
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 0));
            MobEffect comfort = ForgeRegistries.MOB_EFFECTS.getValue(FD_COMFORT);
            if (comfort != null) {
                player.addEffect(new MobEffectInstance(comfort, 2400, 0));
            }
            level.playSound(null, pos, SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 0.6F, 1.1F);
            level.setBlock(pos, state.setValue(SERVINGS, servings - 1), 3);
            player.displayClientMessage(Component.translatable("message.chaoshan_delight.tea_drank"), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static boolean isRefillItem(ItemStack stack) {
        if (stack.is(ModItems.FENGHUANG_DANCONG_TEA.get()) || stack.is(ModItems.YASHIXIANG_TEA.get())) {
            return true;
        }
        return stack.is(Items.POTION) && PotionUtils.getPotion(stack) == Potions.WATER;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(SERVINGS) > 0 && random.nextFloat() < 0.18F) {
            double ox = (random.nextDouble() - 0.5D) * 0.2D;
            double oz = (random.nextDouble() - 0.5D) * 0.2D;
            level.addParticle(
                    ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    pos.getX() + 0.5D + ox,
                    pos.getY() + 0.36D,
                    pos.getZ() + 0.5D + oz,
                    0.0D,
                    0.015D,
                    0.0D
            );
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, SERVINGS);
    }
}
