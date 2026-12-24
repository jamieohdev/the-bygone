package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.CopperbugModel;
import com.juniperdev.bygone.common.entity.animal.CopperbugEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Silverfish;

public class CopperbugRenderer extends MobRenderer<CopperbugEntity, CopperbugModel<CopperbugEntity>> {
    private static final ResourceLocation TEXTURE = Bygone.id("textures/entity/copperbug.png");

    public CopperbugRenderer(EntityRendererProvider.Context context) {
        super(context, new CopperbugModel<>(context.bakeLayer(JamiesModModelLayers.COPPERBUG)), 0.3F);
    }

    @Override
    protected void scale(CopperbugEntity copperbugEntity, PoseStack poseStack, float partialTick) {
        if (copperbugEntity.isBaby()) {
            poseStack.scale(0.67F, 0.67F, 0.67F);
        }
    }

    protected float getLyingAngle(Silverfish silverfishEntity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(CopperbugEntity coelacanthEntity) {
        return TEXTURE;
    }

    protected int getBlockLight(CopperbugEntity cop, BlockPos blockPos) {
        return 8;
    }
}
