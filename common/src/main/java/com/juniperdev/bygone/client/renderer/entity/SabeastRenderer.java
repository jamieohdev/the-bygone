package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.SabeastModel;
import com.juniperdev.bygone.client.renderer.entity.layers.SabeastEyesLayer;
import com.juniperdev.bygone.common.entity.monster.SabeastEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SabeastRenderer extends MobRenderer<SabeastEntity, SabeastModel<SabeastEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/sabeast.png");

    public SabeastRenderer(EntityRendererProvider.Context context) {
        super(context, new SabeastModel<>(context.bakeLayer(JamiesModModelLayers.SABEAST)), 0.5F);
        this.addLayer(new SabeastEyesLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(SabeastEntity SabeastEntity) {
        return TEXTURE;
    }
}
