package com.minecraftplus.client.render;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.entity.RobotEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RobotRenderer extends MobRenderer<RobotEntity, HumanoidModel<RobotEntity>> {
    public RobotRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(RobotEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MinecraftPlus.MODID,
                "textures/entity/robot/robot_" + entity.getVariant() + ".png");
    }
}
