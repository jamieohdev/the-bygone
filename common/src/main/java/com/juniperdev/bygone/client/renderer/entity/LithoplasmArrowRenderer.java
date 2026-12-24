package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.common.entity.projectile.LithoArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class LithoplasmArrowRenderer extends ArrowRenderer<LithoArrowEntity> {
    public static final ResourceLocation TEXTURE = Bygone.id("textures/entity/lithoplasm_arrow.png");

    public LithoplasmArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(LithoArrowEntity arrowEntity) {
        return TEXTURE;
    }
}
