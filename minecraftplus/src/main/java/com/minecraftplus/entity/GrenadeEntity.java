package com.minecraftplus.entity;

import com.minecraftplus.registry.ModItems;
import com.minecraftplus.registry.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class GrenadeEntity extends ThrowableItemProjectile {
    public GrenadeEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public GrenadeEntity(Level level, LivingEntity thrower) {
        super(ModEntities.GRENADE.get(), thrower, level);
    }

    @Override
    protected ItemStack getDefaultItem() {
        return new ItemStack(ModItems.GRENADE.get());
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().explode(this, getX(), getY(), getZ(), 2.5F, Level.ExplosionInteraction.TNT);
            this.level().playSound(null, blockPosition(), ModSounds.EXPLOSION.get(),
                    SoundSource.PLAYERS, 2.0F, 1.0F);
            this.discard();
        }
    }
}
