package com.minecraftplus.blockentity;

import com.minecraftplus.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ChargingStationBlockEntity extends BlockEntity {
    public ChargingStationBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CHARGING_STATION.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, ChargingStationBlockEntity be) {
        if (level.isClientSide || be.tickCount % 40 != 0) return;
        AABB area = AABB.ofSize(new Vec3(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D), 8.0D, 4.0D, 8.0D);
        for (Player player : level.getEntitiesOfClass(Player.class, area)) {
            ItemStack held = player.getMainHandItem();
            if (held.isDamageableItem() && held.getDamageValue() > 0) {
                held.setDamageValue(held.getDamageValue() - 1);
                if (held.getDamageValue() == 0) {
                    level.playSound(null, player.blockPosition(), ModSounds.CHARGE_UP.get(),
                            SoundSource.BLOCKS, 0.8F, 1.2F);
                }
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
    }
}
