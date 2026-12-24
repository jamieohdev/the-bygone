package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.common.entity.projectile.NectaurPetalEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class NectaurPetalRenderer extends ArrowRenderer<NectaurPetalEntity> {
    public static final ResourceLocation TEXTURE = Bygone.id("textures/entity/nectaur_petal.png");

    public NectaurPetalRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(NectaurPetalEntity arrowEntity) {
        return TEXTURE;
    }
}
