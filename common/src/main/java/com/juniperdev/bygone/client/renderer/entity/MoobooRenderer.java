package com.juniperdev.bygone.client.renderer.entity;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.JamiesModModelLayers;
import com.juniperdev.bygone.client.models.MoobooModel;
import com.juniperdev.bygone.common.entity.animal.BigBeakEntity;
import com.juniperdev.bygone.common.entity.animal.MoobooEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.SlimeRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Vex;

import org.jetbrains.annotations.Nullable;

public class MoobooRenderer extends MobRenderer<MoobooEntity, MoobooModel<MoobooEntity>> {
    private static final ResourceLocation COW_LOCATION = (Bygone.id("textures/entity/mooboo_r.png"));

    SlimeRenderer ref;

    public MoobooRenderer(EntityRendererProvider.Context context) {
        super(context, new MoobooModel<>(context.bakeLayer(JamiesModModelLayers.MOOBOO)), 0.7F);

    }

    @Override
    public ResourceLocation getTextureLocation(MoobooEntity moobooEntity2) {
        return COW_LOCATION;
    }


    protected int getBlockLightLevel(MoobooEntity mooboo, BlockPos blockPos) {
        return 15;
    }

    @Nullable
    @Override
    protected RenderType getRenderType(MoobooEntity p_230496_1_, boolean p_230496_2_, boolean p_230496_3_, boolean p_230496_4_) {
        return RenderType.entityTranslucent(this.getTextureLocation(p_230496_1_));
    }

    @Override
    protected void scale(MoobooEntity moob, PoseStack matrixStack, float f) {
        if (moob.isBaby()) {
            matrixStack.scale(0.45F, 0.45F, 0.45F);
        }
    }
}
