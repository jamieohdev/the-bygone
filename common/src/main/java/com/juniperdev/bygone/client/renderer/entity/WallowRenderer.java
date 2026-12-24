package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.WallowModel;
import com.juniperdev.bygone.common.entity.haunting.WallowEntity;
import com.juniperdev.bygone.common.entity.haunting.WraithEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import org.jetbrains.annotations.Nullable;

public class WallowRenderer extends HauntingsMobRenderer<WallowEntity, WallowModel<WallowEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/wallow.png");

    public WallowRenderer(EntityRendererProvider.Context context) {
        super(context, new WallowModel<>(context.bakeLayer(JamiesModModelLayers.WALLOW)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull WallowEntity WallowEntity) {
        return TEXTURE;
    }
}
