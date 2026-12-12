package com.witheart.chaoshandelight.block;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.registry.ModEffects;
import com.witheart.chaoshandelight.registry.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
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
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;

/**
 * Placeable Chaoshan Gongfu Tea Set holding 3 cups of hot tea (Dancong or Yashixiang).
 */
public class GongfuTeaSetBlock extends Block {
    public enum TeaType implements StringRepresentable {
        DANCONG("dancong"),
        YASHIXIANG("yashixiang");

        private final String serializedName;

        TeaType(String serializedName) {
            this.serializedName = serializedName;
        }

        @Override
        public String getSerializedName() {
            return this.serializedName;
        }

        @Override
        public String toString() {
            return this.serializedName.toLowerCase(Locale.ROOT);
        }
    }

    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty SERVINGS = IntegerProperty.create("servings", 0, 3);
    public static final EnumProperty<TeaType> TEA_TYPE = EnumProperty.create("tea_type", TeaType.class);
    private static final VoxelShape SHAPE = Block.box(1.5D, 0.0D, 1.5D, 14.5D, 6.5D, 14.5D);
    private static final ResourceLocation FD_COMFORT = new ResourceLocation("farmersdelight", "comfort");
    private static final ResourceLocation GRAND_FEAST_ADVANCEMENT = new ResourceLocation(ChaoshanDelight.MOD_ID, "chaoshan_grand_feast");

    public GongfuTeaSetBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(FACING, Direction.NORTH)
                        .setValue(SERVINGS, 3)
                        .setValue(TEA_TYPE, TeaType.DANCONG)
        );
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite())
                .setValue(SERVINGS, 3)
                .setValue(TEA_TYPE, TeaType.DANCONG);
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
        TeaType currentType = state.getValue(TEA_TYPE);
        ItemStack heldStack = player.getItemInHand(hand);

        // Refill or switch tea type directly with Fenghuang Dancong or Yashixiang Tea
        if (heldStack.is(ModItems.YASHIXIANG_TEA.get()) || heldStack.is(ModItems.FENGHUANG_DANCONG_TEA.get())) {
            TeaType targetType = heldStack.is(ModItems.YASHIXIANG_TEA.get())
                    ? TeaType.YASHIXIANG
                    : TeaType.DANCONG;
            if (servings <= 0 || currentType != targetType) {
                if (!level.isClientSide) {
                    consumeWithBottleReturn(player, heldStack);
                    level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 0.7F, 1.0F);
                    level.setBlock(pos, state.setValue(SERVINGS, 3).setValue(TEA_TYPE, targetType), 3);
                    String msgKey = targetType == TeaType.YASHIXIANG
                            ? "message.chaoshan_delight.tea_refilled_yashixiang"
                            : "message.chaoshan_delight.tea_refilled_dancong";
                    player.displayClientMessage(Component.translatable(msgKey), true);
                }
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
        }

        if (servings <= 0) {
            if (isWaterBottle(heldStack)) {
                if (!level.isClientSide) {
                    consumeWithBottleReturn(player, heldStack);
                    level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 0.7F, 1.0F);
                    level.setBlock(pos, state.setValue(SERVINGS, 3), 3);
                    String msgKey = currentType == TeaType.YASHIXIANG
                            ? "message.chaoshan_delight.tea_refilled_yashixiang"
                            : "message.chaoshan_delight.tea_refilled_dancong";
                    player.displayClientMessage(Component.translatable(msgKey), true);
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
            MobEffect comfort = ForgeRegistries.MOB_EFFECTS.getValue(FD_COMFORT);

            if (currentType == TeaType.YASHIXIANG) {
                player.getFoodData().eat(2, 0.65F);
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 0));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0));
                if (comfort != null) {
                    player.addEffect(new MobEffectInstance(comfort, 3000, 0));
                }
                player.displayClientMessage(Component.translatable("message.chaoshan_delight.tea_drank_yashixiang"), true);
            } else {
                player.getFoodData().eat(1, 0.6F);
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 0));
                if (comfort != null) {
                    player.addEffect(new MobEffectInstance(comfort, 2400, 0));
                }
                player.displayClientMessage(Component.translatable("message.chaoshan_delight.tea_drank_dancong"), true);
            }

            level.playSound(null, pos, SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 0.6F, 1.1F);
            level.setBlock(pos, state.setValue(SERVINGS, servings - 1), 3);

            if (player instanceof ServerPlayer serverPlayer && serverPlayer.getServer() != null) {
                Advancement grandFeast = serverPlayer.getServer().getAdvancements().getAdvancement(GRAND_FEAST_ADVANCEMENT);
                if (grandFeast != null) {
                    String criterion = currentType == TeaType.YASHIXIANG ? "yashixiang_tea" : "fenghuang_dancong_tea";
                    serverPlayer.getAdvancements().award(grandFeast, criterion);
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static void consumeWithBottleReturn(Player player, ItemStack heldStack) {
        if (!player.getAbilities().instabuild) {
            heldStack.shrink(1);
            ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
            if (!player.getInventory().add(bottle)) {
                player.drop(bottle, false);
            }
        }
    }

    private static boolean isWaterBottle(ItemStack stack) {
        return stack.is(Items.POTION) && PotionUtils.getPotion(stack) == Potions.WATER;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable BlockGetter level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.chaoshan_delight.chaoshan_gongfu_tea_set").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, level, tooltip, flag);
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
    public boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return state.getValue(SERVINGS);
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
        builder.add(FACING, SERVINGS, TEA_TYPE);
    }
}
