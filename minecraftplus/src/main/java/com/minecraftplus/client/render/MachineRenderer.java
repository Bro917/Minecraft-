package com.minecraftplus.client.render;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.entity.MachineEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MachineRenderer extends MobRenderer<MachineEntity, HumanoidModel<MachineEntity>> {
    public MachineRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(MachineEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(MinecraftPlus.MODID, "textures/entity/machine.png");
    }
}
