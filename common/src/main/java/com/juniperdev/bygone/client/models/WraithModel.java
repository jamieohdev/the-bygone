package com.juniperdev.bygone.client.models;

import com.juniperdev.bygone.client.models.animations.WraithAnimations;
import com.juniperdev.bygone.client.renderer.SpectralRenderUtil;
import com.juniperdev.bygone.common.entity.haunting.WraithEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public class WraithModel<T extends Entity> extends HauntingsMobModel<T> implements ArmedModel {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart left_arm;
    private final ModelPart left_arm2;
    private final ModelPart right_arm;
    private final ModelPart right_arm2;
//	private final ModelPart camera;

    public WraithModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.body.getChild("head");
        this.left_arm = this.body.getChild("left_arm");
        this.left_arm2 = this.left_arm.getChild("left_arm2");
        this.right_arm = this.body.getChild("right_arm");
        this.right_arm2 = this.right_arm.getChild("right_arm2");
        //	this.camera = root.getChild("camera");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 15.0F, 0.5F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(34, 1).addBox(-4.0F, -7.0F, -2.5F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 21).addBox(-4.0F, -7.0F, -2.5F, 8.0F, 16.0F, 7.0F, new CubeDeformation(0.125F)), PartPose.offset(0.0F, -6.0F, -0.5F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -4.5F, 8.0F, 12.0F, 9.0F, new CubeDeformation(0.25F))
                .texOffs(30, 22).addBox(-3.0F, -7.0F, -4.5F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

        PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(6.0F, -3.0F, 1.0F));

        PartDefinition left_arm2 = left_arm.addOrReplaceChild("left_arm2", CubeListBuilder.create().texOffs(30, 38).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 45).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-6.0F, -3.0F, 1.0F));

        PartDefinition right_arm2 = right_arm.addOrReplaceChild("right_arm2", CubeListBuilder.create().texOffs(30, 38).mirror().addBox(-2.0F, -2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 45).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.125F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition camera = partdefinition.addOrReplaceChild("camera", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    private float spectralAlpha = 1.0F;
    private final Vector3f animationVector = new Vector3f();

    @Override
    public void setupAnim(@NotNull Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.spectralAlpha = SpectralRenderUtil.healthAlpha(entity);

        if (entity instanceof WraithEntity wraith) {
            this.animate(wraith.idleAnimationState, WraithAnimations.IDLE, ageInTicks, 1.0f);
            wraith.floatAnimationState.updateTime(ageInTicks, 1.0F);
            wraith.floatAnimationState.ifStarted(state -> KeyframeAnimations.animate(this,
                    WraithAnimations.FLOATING, state.getAccumulatedTime(),
                    wraith.getFloatAnimationWeight(ageInTicks - wraith.tickCount), this.animationVector));
            this.animate(wraith.meleeAnimationState, WraithAnimations.ATTACK, ageInTicks, 1.0f);
            this.animate(wraith.spellAnimationState, WraithAnimations.CAST, ageInTicks, 1.0f);
        }
    }

    @Override
    public void translateToHand(HumanoidArm arm, PoseStack poseStack) {
        this.root.translateAndRotate(poseStack);
        this.body.translateAndRotate(poseStack);
        if (arm == HumanoidArm.LEFT) {
            this.left_arm.translateAndRotate(poseStack);
            this.left_arm2.translateAndRotate(poseStack);
        } else {
            this.right_arm.translateAndRotate(poseStack);
            this.right_arm2.translateAndRotate(poseStack);
        }
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, SpectralRenderUtil.applyAlpha(color, this.spectralAlpha));
    }

    @Override
    public @NotNull ModelPart root() {
        return root;
    }
}
