package com.minecraftplus.item;

import com.minecraftplus.registry.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class GunItem extends Item {
    private final float damage;
    private final double range;

    public GunItem(Properties properties, float damage, double range) {
        super(properties);
        this.damage = damage;
        this.range = range;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        level.playSound(null, player.blockPosition(), ModSounds.GUNSHOT.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        player.getCooldowns().addCooldown(this, 10);
        if (!level.isClientSide) {
            Vec3 start = player.getEyePosition();
            Vec3 dir = player.getViewVector(1.0F);
            Vec3 end = start.add(dir.scale(this.range));
            HitResult blockHit = level.clip(new ClipContext(start, end,
                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
            Vec3 limit = blockHit.getLocation().distanceToSqr(start) < end.distanceToSqr(start)
                    ? blockHit.getLocation() : end;
            EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, player, start, limit,
                    new AABB(start, limit).inflate(1.0D), e -> e != player && e.isAlive() && e.isPickable());
            if (hit != null && hit.getEntity() instanceof LivingEntity target) {
                target.hurt(level.damageSources().playerAttack(player), this.damage);
                level.playSound(null, target.blockPosition(), ModSounds.LASER.get(),
                        SoundSource.PLAYERS, 1.0F, 1.2F);
            }
            stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
