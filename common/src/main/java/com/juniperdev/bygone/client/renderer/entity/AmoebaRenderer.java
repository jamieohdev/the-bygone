package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.AmoebaModel;
import com.juniperdev.bygone.client.renderer.entity.layers.AmoebaOuterLayer;
import com.juniperdev.bygone.common.entity.animal.AmoebaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class AmoebaRenderer extends MobRenderer<AmoebaEntity, AmoebaModel<AmoebaEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/amoeba.png");

    public AmoebaRenderer(EntityRendererProvider.Context context) {
        super(context, new AmoebaModel<>(context.bakeLayer(JamiesModModelLayers.AMOEBA)), 0.5F);
        this.addLayer(new AmoebaOuterLayer<>(this, context.getModelSet()));
    }

    @Override
    public ResourceLocation getTextureLocation(AmoebaEntity chickenEntity) {
        return TEXTURE;
    }


}

