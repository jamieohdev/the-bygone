package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.WispModel;
import com.juniperdev.bygone.common.entity.haunting.WispEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class WispRenderer extends MobRenderer<WispEntity, WispModel<WispEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/wisp.png");


    public WispRenderer(EntityRendererProvider.Context context) {
        super(context, new WispModel<>(context.bakeLayer(JamiesModModelLayers.WISP)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(WispEntity lithyEntity) {
        return TEXTURE;
    }
}
