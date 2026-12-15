package com.minecraftplus.registry;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.blockentity.ChargingStationBlockEntity;
import com.minecraftplus.blockentity.TechChestBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MinecraftPlus.MODID);

    public static final RegistryObject<BlockEntityType<TechChestBlockEntity>> TECH_CHEST =
            BLOCK_ENTITIES.register("tech_chest", () -> BlockEntityType.Builder.of(
                    TechChestBlockEntity::new, ModBlocks.TECH_CHEST.get()).build(null));

    public static final RegistryObject<BlockEntityType<ChargingStationBlockEntity>> CHARGING_STATION =
            BLOCK_ENTITIES.register("charging_station", () -> BlockEntityType.Builder.of(
                    ChargingStationBlockEntity::new, ModBlocks.CHARGING_STATION.get()).build(null));
}
