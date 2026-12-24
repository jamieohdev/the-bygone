package com.juniperdev.bygone.client.renderer.entity.layers;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.models.WhiskbillModel;
import com.juniperdev.bygone.common.entity.animal.WhiskbillEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import org.jetbrains.annotations.NotNull;

public class WhiskbillGlowLayer extends RenderLayer<WhiskbillEntity, WhiskbillModel<WhiskbillEntity>> {
    private static final ResourceLocation BEIGE = Bygone.id("textures/entity/whiskbill_glow_beige.png");
    private static final ResourceLocation MAUVE = Bygone.id("textures/entity/whiskbill_glow_mauve.png");
    private static final ResourceLocation VERDANT = Bygone.id("textures/entity/whiskbill_glow_verdant.png");

    public WhiskbillGlowLayer(RenderLayerParent<WhiskbillEntity, WhiskbillModel<WhiskbillEntity>> parent) {
        super(parent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight,
                       @NotNull WhiskbillEntity whiskbill, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (whiskbill.isInvisible()) return;

        int alpha = Math.round(255.0F * whiskbill.getGourdGlowStrength(partialTicks));
        if (alpha == 0) return;

        ResourceLocation texture = switch (whiskbill.getGourdGlow()) {
            case BEIGE -> BEIGE;
            case MAUVE -> MAUVE;
            case VERDANT -> VERDANT;
            case NONE -> null;
        };
        if (texture == null) return;

        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(texture));
        this.getParentModel().renderToBuffer(poseStack, vertexConsumer, LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY, FastColor.ARGB32.color(alpha, 255, 255, 255));
    }
}
