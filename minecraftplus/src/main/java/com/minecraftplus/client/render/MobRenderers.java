package com.minecraftplus.client.render;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.entity.*;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MobRenderers {
    private static ResourceLocation tex(String name) {
        return ResourceLocation.fromNamespaceAndPath(MinecraftPlus.MODID, "textures/entity/" + name + ".png");
    }

    public static class Mutant extends MobRenderer<MutantEntity, HumanoidModel<MutantEntity>> {
        public Mutant(EntityRendererProvider.Context ctx) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.7F);
        }

        @Override
        public ResourceLocation getTextureLocation(MutantEntity entity) {
            return tex("mutant");
        }
    }

    public static class Beast extends MobRenderer<BeastEntity, HumanoidModel<BeastEntity>> {
        public Beast(EntityRendererProvider.Context ctx) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.8F);
        }

        @Override
        public ResourceLocation getTextureLocation(BeastEntity entity) {
            return tex("beast");
        }
    }

    public static class Flying extends MobRenderer<FlyingMobEntity, HumanoidModel<FlyingMobEntity>> {
        public Flying(EntityRendererProvider.Context ctx) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.6F);
        }

        @Override
        public ResourceLocation getTextureLocation(FlyingMobEntity entity) {
            return tex("flying_mob");
        }
    }

    public static class Water extends MobRenderer<WaterMobEntity, HumanoidModel<WaterMobEntity>> {
        public Water(EntityRendererProvider.Context ctx) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 0.5F);
        }

        @Override
        public ResourceLocation getTextureLocation(WaterMobEntity entity) {
            return tex("water_mob");
        }
    }

    public static class Pet extends MobRenderer<PetEntity, HumanoidModel<PetEntity>> {
        public Pet(EntityRendererProvider.Context ctx) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.4F);
        }

        @Override
        public ResourceLocation getTextureLocation(PetEntity entity) {
            return tex("pet");
        }
    }

    public static class Boss extends MobRenderer<BossEntity, HumanoidModel<BossEntity>> {
        public Boss(EntityRendererProvider.Context ctx) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE)), 1.2F);
        }

        @Override
        public ResourceLocation getTextureLocation(BossEntity entity) {
            return tex("boss");
        }
    }
}
