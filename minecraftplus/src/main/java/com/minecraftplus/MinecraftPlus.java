package com.minecraftplus;

import com.minecraftplus.entity.*;
import com.minecraftplus.registry.*;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MinecraftPlus.MODID)
public class MinecraftPlus {
    public static final String MODID = "minecraftplus";

    public MinecraftPlus(FMLJavaModLoadingContext context) {
        var bus = context.getModEventBus();
        ModSounds.SOUNDS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        ModBlockEntities.BLOCK_ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        ModEntities.ENTITIES.register(bus);
        ModCreativeTabs.TABS.register(bus);
        bus.addListener(this::registerAttributes);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ROBOT.get(), RobotEntity.createAttributes().build());
        event.put(ModEntities.MUTANT.get(), MutantEntity.createAttributes().build());
        event.put(ModEntities.BEAST.get(), BeastEntity.createAttributes().build());
        event.put(ModEntities.FLYING_MOB.get(), FlyingMobEntity.createAttributes().build());
        event.put(ModEntities.WATER_MOB.get(), WaterMobEntity.createAttributes().build());
        event.put(ModEntities.PET.get(), PetEntity.createAttributes().build());
        event.put(ModEntities.BOSS.get(), BossEntity.createAttributes().build());
        event.put(ModEntities.MACHINE.get(), MachineEntity.createAttributes().build());
        event.put(ModEntities.GRENADE.get(), GrenadeEntity.createAttributes().build());
    }
}
