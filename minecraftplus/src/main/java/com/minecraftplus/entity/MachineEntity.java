package com.minecraftplus.entity;

import com.minecraftplus.registry.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class MachineEntity extends PathfinderMob {
    public MachineEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setNoAi(false);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
    }

    @Override
    public boolean canAddPassenger(Entity passenger) {
        return this.getPassengers().isEmpty();
    }

    @Override
    protected LivingEntity getControllingPassenger() {
        return this.getFirstPassenger() instanceof LivingEntity living ? living : null;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void travel(Vec3 travelVector) {
        LivingEntity controller = this.getControllingPassenger();
        if (controller != null && !this.level().isClientSide) {
            this.setYRot(controller.getYRot());
            this.yRotO = this.getYRot();
            Vec3 look = controller.getLookAngle().multiply(1.0D, 0.0D, 1.0D);
            if (look.lengthSqr() > 0.01D) {
                this.setDeltaMovement(this.getDeltaMovement().add(look.normalize().scale(0.2D)));
            }
            if (this.tickCount % 40 == 0) {
                this.level().playSound(null, this.blockPosition(), ModSounds.ENGINE.get(),
                        SoundSource.NEUTRAL, 0.6F, 1.0F);
            }
        }
        super.travel(travelVector);
    }
}
