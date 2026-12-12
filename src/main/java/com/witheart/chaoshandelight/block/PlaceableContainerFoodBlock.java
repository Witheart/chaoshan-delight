package com.witheart.chaoshandelight.block;

import com.witheart.chaoshandelight.item.ChaoshanFoodItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

/**
 * Single-serving placeable 3D block for Chaoshan container dishes, condiments, and teas.
 * Sneak + Right-click picks the item back up; normal Right-click consumes it directly on the table.
 */
public class PlaceableContainerFoodBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    private final VoxelShape shape;
    private final Supplier<Item> foodItem;
    private final boolean steaming;
    private final double steamY;

    public PlaceableContainerFoodBlock(
            Properties properties,
            VoxelShape shape,
            Supplier<Item> foodItem,
            boolean steaming,
            double steamY
    ) {
        super(properties);
        this.shape = shape;
        this.foodItem = foodItem;
        this.steaming = steaming;
        this.steamY = steamY;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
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
        Item item = foodItem.get();
        if (player.isSecondaryUseActive()) {
            if (!level.isClientSide) {
                ItemStack picked = new ItemStack(item);
                if (!player.getInventory().add(picked)) {
                    player.drop(picked, false);
                }
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.5F, 1.2F);
                level.removeBlock(pos, false);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        FoodProperties food = item.getFoodProperties();
        if (food != null && player.canEat(food.canAlwaysEat())) {
            if (!level.isClientSide) {
                ItemStack returned = new ItemStack(item).finishUsingItem(level, player);
                if (!returned.isEmpty() && !player.getAbilities().instabuild) {
                    if (!player.getInventory().add(returned)) {
                        player.drop(returned, false);
                    }
                }
                if (item instanceof ChaoshanFoodItem cf && cf.isDrinkable()) {
                    level.playSound(null, pos, SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 0.65F, 1.05F);
                }
                level.removeBlock(pos, false);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        if (!level.isClientSide) {
            player.displayClientMessage(Component.translatable("message.chaoshan_delight.placed_dish_pickup_hint"), true);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (steaming && random.nextInt(5) == 0) {
            double offsetX = (random.nextDouble() - 0.5D) * 0.18D;
            double offsetZ = (random.nextDouble() - 0.5D) * 0.18D;
            level.addParticle(
                    ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    pos.getX() + 0.5D + offsetX,
                    pos.getY() + steamY,
                    pos.getZ() + 0.5D + offsetZ,
                    0.0D,
                    0.018D,
                    0.0D
            );
        }
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return PlaceableBlockSupport.canRestOnBlockBelow(level, pos);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public ItemStack getCloneItemStack(BlockGetter level, BlockPos pos, BlockState state) {
        return new ItemStack(foodItem.get());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape;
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
        builder.add(FACING);
    }
}
