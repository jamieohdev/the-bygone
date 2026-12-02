package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.NectaurModel;
import com.juniperdev.bygone.common.entity.animal.NectaurEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NectaurRenderer extends MobRenderer<NectaurEntity, NectaurModel<NectaurEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/nectaur.png");

    public NectaurRenderer(EntityRendererProvider.Context context) {
        super(context, new NectaurModel<>(context.bakeLayer(JamiesModModelLayers.NECTAUR)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(NectaurEntity chickenEntity) {
        return TEXTURE;
    }

    @Override
    protected void scale(NectaurEntity daGlare, PoseStack matrixStack, float f) {

        matrixStack.translate(0.0F, 1.5F, 0.0F);
    }
}
