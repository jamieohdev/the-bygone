package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.PestModel;
import com.juniperdev.bygone.common.entity.animal.PeskyEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PeskyRenderer extends MobRenderer<PeskyEntity, PestModel<PeskyEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/pesky.png");

    public PeskyRenderer(EntityRendererProvider.Context context) {
        super(context, new PestModel<>(context.bakeLayer(JamiesModModelLayers.PESKY)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(PeskyEntity chickenEntity) {
        return TEXTURE;
    }

    protected void scale(PeskyEntity entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
    }

}
