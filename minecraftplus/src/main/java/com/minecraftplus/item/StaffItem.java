package com.minecraftplus.item;

import com.minecraftplus.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class StaffItem extends Item {
    public enum Element { FIRE, ICE, LIGHTNING, HEALING }

    private final Element element;

    public StaffItem(Properties properties, Element element) {
        super(properties);
        this.element = element;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.getCooldowns().addCooldown(this, 20);
        level.playSound(null, player.blockPosition(), ModSounds.CHARGE_UP.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        if (!level.isClientSide) {
            Vec3 start = player.getEyePosition();
            Vec3 end = start.add(player.getViewVector(1.0F).scale(24.0D));
            EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, player, start, end,
                    new AABB(start, end).inflate(1.5D), e -> e != player && e.isAlive() && e.isPickable());
            LivingEntity target = (hit != null && hit.getEntity() instanceof LivingEntity l) ? l : null;
            Vec3 point = target != null ? target.position() : end;
            ((ServerLevel) level).sendParticles(ParticleTypes.WITCH, point.x, point.y, point.z, 15, 0.4D, 0.4D, 0.4D, 0.1D);
            switch (this.element) {
                case FIRE -> {
                    if (target != null) target.setOnFireFor(5);
                }
                case ICE -> {
                    if (target != null) target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 2));
                }
                case LIGHTNING -> {
                    LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
                    if (bolt != null) {
                        bolt.setPos(point.x, point.y, point.z);
                        level.addFreshEntity(bolt);
                    }
                }
                case HEALING -> {
                    player.heal(10.0F);
                    if (target != null) target.heal(10.0F);
                }
            }
            stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
