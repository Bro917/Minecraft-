package com.minecraftplus.item;

import com.minecraftplus.entity.BossEntity;
import com.minecraftplus.registry.ModEntities;
import com.minecraftplus.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BossBeaconItem extends Item {
    public BossBeaconItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        level.playSound(null, player.blockPosition(), ModSounds.BOSS_ROAR.get(), SoundSource.HOSTILE, 2.0F, 0.8F);
        if (!level.isClientSide) {
            BossEntity boss = new BossEntity(ModEntities.BOSS.get(), level);
            BlockPos pos = player.blockPosition().relative(player.getDirection(), 5);
            boss.setPos(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
            level.addFreshEntity(boss);
            stack.consume(1, player);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
