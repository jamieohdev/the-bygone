package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.WhiskbillModel;
import com.juniperdev.bygone.client.renderer.entity.layers.WhiskbillGlowLayer;
import com.juniperdev.bygone.common.entity.animal.WhiskbillEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class WhiskbillRenderer extends MobRenderer<WhiskbillEntity, WhiskbillModel<WhiskbillEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/whiskbill.png");

    public WhiskbillRenderer(EntityRendererProvider.Context context) {
        super(context, new WhiskbillModel<>(context.bakeLayer(JamiesModModelLayers.WHISKBILL)), 0.85F);
        this.addLayer(new WhiskbillGlowLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(WhiskbillEntity whiskbill) {
        return TEXTURE;
    }

    @Override
    protected void scale(WhiskbillEntity whiskbill, PoseStack matrixStack, float f) {
        if (whiskbill.isBaby()) {
            matrixStack.scale(0.45F, 0.45F, 0.45F);
        }
    }
}
