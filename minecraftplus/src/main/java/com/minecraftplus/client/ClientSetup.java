package com.minecraftplus.client;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.client.render.MachineRenderer;
import com.minecraftplus.client.render.MobRenderers;
import com.minecraftplus.client.render.RobotRenderer;
import com.minecraftplus.registry.ModEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MinecraftPlus.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientSetup {
    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.ROBOT.get(), RobotRenderer::new);
        event.registerEntityRenderer(ModEntities.MUTANT.get(), MobRenderers.Mutant::new);
        event.registerEntityRenderer(ModEntities.BEAST.get(), MobRenderers.Beast::new);
        event.registerEntityRenderer(ModEntities.FLYING_MOB.get(), MobRenderers.Flying::new);
        event.registerEntityRenderer(ModEntities.WATER_MOB.get(), MobRenderers.Water::new);
        event.registerEntityRenderer(ModEntities.PET.get(), MobRenderers.Pet::new);
        event.registerEntityRenderer(ModEntities.BOSS.get(), MobRenderers.Boss::new);
        event.registerEntityRenderer(ModEntities.MACHINE.get(), MachineRenderer::new);
        event.registerEntityRenderer(ModEntities.GRENADE.get(), ThrownItemRenderer::new);
    }
}
