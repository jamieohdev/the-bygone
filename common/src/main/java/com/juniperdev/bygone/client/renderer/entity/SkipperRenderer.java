package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.SkipperModel;
import com.juniperdev.bygone.client.renderer.entity.layers.SkipperSaddleLayer;
import com.juniperdev.bygone.common.entity.animal.SkipperEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SkipperRenderer extends MobRenderer<SkipperEntity, SkipperModel> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/skipper.png");

    public SkipperRenderer(EntityRendererProvider.Context rendererContext) {
        super(rendererContext, new SkipperModel(rendererContext.bakeLayer(JamiesModModelLayers.SKIPPER)), 0.7F);
        this.addLayer(new SkipperSaddleLayer(this, rendererContext.bakeLayer(JamiesModModelLayers.SKIPPER_SADDLE)));
    }

    @Override
    public ResourceLocation getTextureLocation(SkipperEntity skipper) {
        return TEXTURE;
    }
}
