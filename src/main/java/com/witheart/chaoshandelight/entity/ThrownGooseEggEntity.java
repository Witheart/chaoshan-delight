package com.witheart.chaoshandelight.entity;

import com.witheart.chaoshandelight.registry.ModEntities;
import com.witheart.chaoshandelight.registry.ModItems;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Thrown Lion-Head Goose Egg that can hatch baby Lion-Head Geese on impact.
 */
public class ThrownGooseEggEntity extends ThrowableItemProjectile {
    public ThrownGooseEggEntity(EntityType<? extends ThrownGooseEggEntity> type, Level level) {
        super(type, level);
    }

    public ThrownGooseEggEntity(Level level, LivingEntity shooter) {
        super(ModEntities.THROWN_GOOSE_EGG.get(), shooter, level);
    }

    public ThrownGooseEggEntity(Level level, double x, double y, double z) {
        super(ModEntities.THROWN_GOOSE_EGG.get(), x, y, z, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.GOOSE_EGG.get();
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            for (int i = 0; i < 8; ++i) {
                this.level().addParticle(
                        new ItemParticleOption(ParticleTypes.ITEM, this.getItem()),
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        (this.random.nextDouble() - 0.5D) * 0.08D,
                        (this.random.nextDouble() - 0.5D) * 0.08D,
                        (this.random.nextDouble() - 0.5D) * 0.08D
                );
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 0.0F);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            // 25% chance to hatch 1 gosling (1/32 chance for 4 goslings)
            if (this.random.nextInt(4) == 0) {
                int count = this.random.nextInt(32) == 0 ? 4 : 1;
                for (int i = 0; i < count; ++i) {
                    LionHeadGooseEntity gosling = ModEntities.LION_HEAD_GOOSE.get().create(this.level());
                    if (gosling != null) {
                        gosling.setAge(-24000);
                        gosling.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                        this.level().addFreshEntity(gosling);
                    }
                }
            }
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }
    }
}
