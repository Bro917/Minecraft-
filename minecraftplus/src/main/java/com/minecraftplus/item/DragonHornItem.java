package com.minecraftplus.item;

import com.minecraftplus.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DragonHornItem extends Item {
    public DragonHornItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        level.playSound(null, player.blockPosition(), ModSounds.TELEPORT.get(), SoundSource.PLAYERS, 1.5F, 0.6F);
        if (!level.isClientSide) {
            net.minecraft.world.entity.boss.enderdragon.EnderDragon dragon =
                    (net.minecraft.world.entity.boss.enderdragon.EnderDragon) EntityType.ENDER_DRAGON.create(level);
            if (dragon != null) {
                BlockPos pos = player.blockPosition().relative(player.getDirection(), 8);
                dragon.setPos(pos.getX() + 0.5D, pos.getY() + 30, pos.getZ() + 0.5D);
                level.addFreshEntity(dragon);
                stack.consume(1, player);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
