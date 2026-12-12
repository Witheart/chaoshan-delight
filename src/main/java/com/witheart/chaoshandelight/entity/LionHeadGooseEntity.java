package com.witheart.chaoshandelight.entity;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.config.ChaoshanConfig;
import com.witheart.chaoshandelight.registry.ModEntities;
import com.witheart.chaoshandelight.registry.ModItems;
import com.witheart.chaoshandelight.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * Chenghai Lion-Head Goose (狮头鹅): a territorial flock guardian that lays goose eggs and defends its flock.
 */
public class LionHeadGooseEntity extends Animal implements NeutralMob {
    private static final TagKey<Item> FORGE_SEEDS =
            ItemTags.create(new ResourceLocation("forge", "seeds"));
    private static final TagKey<Item> GOOSE_TEMPT_ITEMS =
            ItemTags.create(new ResourceLocation(ChaoshanDelight.MOD_ID, "goose_tempt_items"));
    private static final ResourceLocation FD_RICE =
            new ResourceLocation("farmersdelight", "rice");
    private static final ResourceLocation FD_CABBAGE_LEAF =
            new ResourceLocation("farmersdelight", "cabbage_leaf");

    private static final EntityDataAccessor<Integer> DATA_REMAINING_ANGER_TIME =
            SynchedEntityData.defineId(LionHeadGooseEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_WING_FLAP_TICKS =
            SynchedEntityData.defineId(LionHeadGooseEntity.class, EntityDataSerializers.INT);
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);

    public int eggTime = nextEggTime();
    private int idleFlapCooldown = 140 + this.random.nextInt(180);
    private int angryHonkCooldown = 0;
    @Nullable
    private UUID persistentAngerTarget;

    public LionHeadGooseEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 14.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    /**
     * Allow geese to spawn on riverbank sand/gravel/clay/mud/dirt in addition to grass blocks.
     */
    public static boolean checkGooseSpawnRules(
            EntityType<LionHeadGooseEntity> type,
            LevelAccessor level,
            MobSpawnType spawnType,
            BlockPos pos,
            RandomSource random
    ) {
        BlockState below = level.getBlockState(pos.below());
        boolean validGround = below.is(BlockTags.ANIMALS_SPAWNABLE_ON)
                || below.is(BlockTags.DIRT)
                || below.is(BlockTags.SAND)
                || below.is(Blocks.CLAY)
                || below.is(Blocks.GRAVEL);
        return validGround && isBrightEnoughToSpawn(level, pos);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_REMAINING_ANGER_TIME, 0);
        this.entityData.define(DATA_WING_FLAP_TICKS, 0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new GooseMeleeAttackGoal(this));
        this.goalSelector.addGoal(2, new GooseBabyPanicGoal(this));
        this.goalSelector.addGoal(3, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.1D, Ingredient.of(GOOSE_TEMPT_ITEMS), false));
        this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(6, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new GooseHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        Vec3 delta = this.getDeltaMovement();
        if (this.isInWater() && delta.y < -0.02D) {
            this.setDeltaMovement(delta.x, -0.02D, delta.z);
        } else if (!this.onGround() && !this.isInWater() && delta.y < 0.0D) {
            this.setDeltaMovement(delta.multiply(1.0D, 0.6D, 1.0D));
        }
        if (!this.level().isClientSide) {
            this.updatePersistentAnger((ServerLevel) this.level(), true);

            int flapTicks = this.getWingFlapTicks();
            if (flapTicks > 0) {
                this.entityData.set(DATA_WING_FLAP_TICKS, flapTicks - 1);
            }

            if (!this.isBaby() && this.isAngry()) {
                if (this.getWingFlapTicks() <= 4) {
                    this.triggerWingFlap(20);
                }
                if (--this.angryHonkCooldown <= 0) {
                    this.playSound(
                            ModSounds.GOOSE_AMBIENT.get(),
                            1.0F,
                            0.85F + this.random.nextFloat() * 0.18F
                    );
                    this.angryHonkCooldown = 35;
                }
            } else {
                this.angryHonkCooldown = 0;
                if (this.onGround() && --this.idleFlapCooldown <= 0) {
                    this.triggerWingFlap(22 + this.random.nextInt(14));
                    this.idleFlapCooldown = 160 + this.random.nextInt(200);
                }
            }

            if (this.isAlive() && !this.isBaby() && --this.eggTime <= 0) {
                this.playSound(SoundEvents.CHICKEN_EGG, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 0.75F);
                this.spawnAtLocation(ModItems.GOOSE_EGG.get());
                this.triggerWingFlap(26);
                this.eggTime = nextEggTime();
            }
        }
    }

    public int getWingFlapTicks() {
        return this.entityData.get(DATA_WING_FLAP_TICKS);
    }

    public boolean isFlappingWings() {
        return this.getWingFlapTicks() > 0;
    }

    public void triggerWingFlap(int ticks) {
        if (!this.level().isClientSide) {
            int next = Math.max(this.getWingFlapTicks(), ticks);
            this.entityData.set(DATA_WING_FLAP_TICKS, next);
            this.playSound(
                    SoundEvents.PARROT_FLY,
                    0.55F,
                    this.isBaby() ? 1.25F : 0.75F
            );
        }
    }

    private int nextEggTime() {
        int min = ChaoshanConfig.getGooseEggMinTicks();
        int max = ChaoshanConfig.getGooseEggMaxTicks();
        return min + this.random.nextInt(Math.max(1, max - min + 1));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean result = super.hurt(source, amount);
        if (result && !this.level().isClientSide) {
            this.triggerWingFlap(30);
            if (source.getEntity() instanceof LivingEntity attacker
                    && !(attacker instanceof Player p && (p.isCreative() || p.isSpectator()))) {
                double alertRadius = ChaoshanConfig.getGooseFlockAlertRadius();
                List<LionHeadGooseEntity> nearby = this.level().getEntitiesOfClass(
                        LionHeadGooseEntity.class,
                        this.getBoundingBox().inflate(alertRadius, 10.0D, alertRadius)
                );
                boolean playedAlertHonk = false;
                for (LionHeadGooseEntity other : nearby) {
                    if (other.isAlive() && !other.isBaby() && other != attacker) {
                        other.setTarget(attacker);
                        other.setPersistentAngerTarget(attacker.getUUID());
                        other.startPersistentAngerTimer();
                        other.triggerWingFlap(30);
                        if (this.isBaby() && !playedAlertHonk) {
                            other.playSound(ModSounds.GOOSE_AMBIENT.get(), 1.0F, 0.85F);
                            playedAlertHonk = true;
                        }
                    }
                }
            }
        }
        return result;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (!this.level().isClientSide) {
            this.triggerWingFlap(30);
        }
        return hit;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("EggLayTime", this.eggTime);
        this.addPersistentAngerSaveData(tag);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("EggLayTime")) {
            this.eggTime = tag.getInt("EggLayTime");
        }
        this.readPersistentAngerSaveData(this.level(), tag);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        if (stack.is(FORGE_SEEDS)
                || stack.is(Items.WHEAT_SEEDS)
                || stack.is(Items.BEETROOT_SEEDS)
                || stack.is(Items.MELON_SEEDS)
                || stack.is(Items.PUMPKIN_SEEDS)
                || stack.is(Items.WHEAT)) {
            return true;
        }
        Item rice = ForgeRegistries.ITEMS.getValue(FD_RICE);
        if (rice != null && stack.is(rice)) {
            return true;
        }
        Item cabbageLeaf = ForgeRegistries.ITEMS.getValue(FD_CABBAGE_LEAF);
        return cabbageLeaf != null && stack.is(cabbageLeaf);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return ModEntities.LION_HEAD_GOOSE.get().create(level);
    }

    @Override
    public int getRemainingPersistentAngerTime() {
        return this.entityData.get(DATA_REMAINING_ANGER_TIME);
    }

    @Override
    public void setRemainingPersistentAngerTime(int time) {
        this.entityData.set(DATA_REMAINING_ANGER_TIME, time);
    }

    @Nullable
    @Override
    public UUID getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID target) {
        this.persistentAngerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isBaby() ? ModSounds.GOSLING_AMBIENT.get() : ModSounds.GOOSE_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return this.isBaby() ? ModSounds.GOSLING_HURT.get() : ModSounds.GOOSE_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return this.isBaby() ? ModSounds.GOSLING_DEATH.get() : ModSounds.GOOSE_DEATH.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.CHICKEN_STEP, 0.15F, 0.8F);
    }

    @Override
    public float getVoicePitch() {
        return this.isBaby()
                ? (0.95F + this.random.nextFloat() * 0.15F)
                : (0.82F + this.random.nextFloat() * 0.14F);
    }

    private static class GooseMeleeAttackGoal extends MeleeAttackGoal {
        public GooseMeleeAttackGoal(LionHeadGooseEntity goose) {
            super(goose, 1.35D, true);
        }

        @Override
        public boolean canUse() {
            return !this.mob.isBaby() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !this.mob.isBaby() && super.canContinueToUse();
        }
    }

    private static class GooseBabyPanicGoal extends PanicGoal {
        public GooseBabyPanicGoal(LionHeadGooseEntity goose) {
            super(goose, 1.4D);
        }

        @Override
        public boolean canUse() {
            return this.mob.isBaby() && super.canUse();
        }
    }

    private static class GooseHurtByTargetGoal extends HurtByTargetGoal {
        public GooseHurtByTargetGoal(LionHeadGooseEntity goose) {
            super(goose);
            this.setAlertOthers(LionHeadGooseEntity.class);
        }

        @Override
        public boolean canUse() {
            return !this.mob.isBaby() && super.canUse();
        }
    }
}
