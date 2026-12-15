package com.minecraftplus.registry;

import com.minecraftplus.MinecraftPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, MinecraftPlus.MODID);

    public static final RegistryObject<SoundEvent> CHARGE_UP = reg("charge_up");
    public static final RegistryObject<SoundEvent> GUNSHOT = reg("gunshot");
    public static final RegistryObject<SoundEvent> EXPLOSION = reg("explosion");
    public static final RegistryObject<SoundEvent> ROBOT_BEEP = reg("robot_beep");
    public static final RegistryObject<SoundEvent> MONSTER_GROWL = reg("monster_growl");
    public static final RegistryObject<SoundEvent> BOSS_ROAR = reg("boss_roar");
    public static final RegistryObject<SoundEvent> LASER = reg("laser");
    public static final RegistryObject<SoundEvent> ENGINE = reg("engine");
    public static final RegistryObject<SoundEvent> TELEPORT = reg("teleport");
    public static final RegistryObject<SoundEvent> ALIEN_AMBIENT = reg("alien_ambient");

    private static RegistryObject<SoundEvent> reg(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(MinecraftPlus.MODID, name)));
    }
}
