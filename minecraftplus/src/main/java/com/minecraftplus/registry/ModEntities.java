package com.minecraftplus.registry;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.entity.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MinecraftPlus.MODID);

    public static final RegistryObject<EntityType<RobotEntity>> ROBOT = reg("robot",
            EntityType.Builder.of(RobotEntity::new, MobCategory.CREATURE).sized(0.6F, 1.8F));
    public static final RegistryObject<EntityType<MutantEntity>> MUTANT = reg("mutant",
            EntityType.Builder.of(MutantEntity::new, MobCategory.MONSTER).sized(0.9F, 2.2F));
    public static final RegistryObject<EntityType<BeastEntity>> BEAST = reg("beast",
            EntityType.Builder.of(BeastEntity::new, MobCategory.MONSTER).sized(1.2F, 1.4F));
    public static final RegistryObject<EntityType<FlyingMobEntity>> FLYING_MOB = reg("flying_mob",
            EntityType.Builder.of(FlyingMobEntity::new, MobCategory.CREATURE).sized(0.8F, 0.8F));
    public static final RegistryObject<EntityType<WaterMobEntity>> WATER_MOB = reg("water_mob",
            EntityType.Builder.of(WaterMobEntity::new, MobCategory.WATER_CREATURE).sized(0.7F, 0.5F));
    public static final RegistryObject<EntityType<PetEntity>> PET = reg("pet",
            EntityType.Builder.of(PetEntity::new, MobCategory.CREATURE).sized(0.5F, 1.0F));
    public static final RegistryObject<EntityType<BossEntity>> BOSS = reg("boss",
            EntityType.Builder.of(BossEntity::new, MobCategory.MONSTER).sized(1.6F, 4.5F));
    public static final RegistryObject<EntityType<MachineEntity>> MACHINE = reg("machine",
            EntityType.Builder.of(MachineEntity::new, MobCategory.MISC).sized(2.4F, 1.9F));
    public static final RegistryObject<EntityType<GrenadeEntity>> GRENADE = reg("grenade",
            EntityType.Builder.<GrenadeEntity>of(GrenadeEntity::new, MobCategory.MISC).sized(0.25F, 0.25F));

    private static <T extends net.minecraft.world.entity.Entity> RegistryObject<EntityType<T>> reg(
            String name, EntityType.Builder<T> builder) {
        return ENTITIES.register(name, () -> builder.build(name));
    }
}
