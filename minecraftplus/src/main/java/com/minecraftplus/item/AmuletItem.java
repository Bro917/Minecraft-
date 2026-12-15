package com.minecraftplus.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class AmuletItem extends Item {
    public enum Type { SPEED, STRENGTH, REGENERATION }

    private final Type type;

    public AmuletItem(Properties properties, Type type) {
        super(properties);
        this.type = type;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slot, boolean selected) {
        if (!level.isClientSide && entity instanceof Player player && slot >= 0 && slot < 9) {
            player.addEffect(new MobEffectInstance(effect(this.type), 80, 0, true, false));
        }
        super.inventoryTick(stack, level, entity, slot, selected);
    }

    private static net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect(Type type) {
        return switch (type) {
            case SPEED -> MobEffects.MOVEMENT_SPEED;
            case STRENGTH -> MobEffects.DAMAGE_BOOST;
            case REGENERATION -> MobEffects.REGENERATION;
        };
    }
}
