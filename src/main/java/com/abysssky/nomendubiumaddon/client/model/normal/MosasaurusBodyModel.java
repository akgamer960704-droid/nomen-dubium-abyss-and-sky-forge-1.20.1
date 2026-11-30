package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MosasaurusBodyModel extends ChimeraBodyModel {
    private final ModelPart lFront, rFront, lBack, rBack, torsoPart;

    public MosasaurusBodyModel(ModelPart root) {
        super(root, Gait.SHELLED);
        ModelPart body = root.getChild("body");
        this.torsoPart = body.getChild("torso");
        this.lFront = body.getChild("L_front_flipper");
        this.rFront = body.getChild("R_front_flipper");
        this.lBack = body.getChild("L_back_flipper");
        this.rBack = body.getChild("R_back_flipper");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float partial = ageInTicks - entity.tickCount;
        float swim = ((AddonChimera) entity).ndAbyssSky$getSwimAnimation(partial);
        float phase = ageInTicks * (0.18F + 0.16F * swim) + limbSwing * 0.55F;
        float stroke = (0.18F + 0.42F * Mth.clamp(limbSwingAmount + swim * 0.5F, 0.0F, 1.0F));

        this.torsoPart.yRot += Mth.sin(phase) * 0.12F * swim;
        this.lFront.yRot += Mth.cos(phase) * stroke;
        this.lFront.zRot += Mth.sin(phase) * stroke * 0.45F;
        this.rFront.yRot -= Mth.cos(phase) * stroke;
        this.rFront.zRot -= Mth.sin(phase) * stroke * 0.45F;

        this.lBack.yRot += Mth.cos(phase - 1.2F) * stroke * 0.85F;
        this.lBack.zRot += Mth.sin(phase - 1.2F) * stroke * 0.35F;
        this.rBack.yRot -= Mth.cos(phase - 1.2F) * stroke * 0.85F;
        this.rBack.zRot -= Mth.sin(phase - 1.2F) * stroke * 0.35F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-11.0F, -16.0F, -21.0F, 22.0F, 16.0F, 42.0F, new CubeDeformation(0.00F))
            .texOffs(129, 0).addBox(-9.0F, -18.0F, -16.0F, 18.0F, 3.0F, 34.0F, new CubeDeformation(0.00F))
            .texOffs(0, 59).addBox(0.0F, -22.0F, -14.0F, 0.0F, 5.0F, 30.0F, new CubeDeformation(0.00F))
            .texOffs(61, 59).addBox(-8.0F, -1.0F, -15.0F, 16.0F, 3.0F, 30.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition L_front_flipper = body.addOrReplaceChild("L_front_flipper", CubeListBuilder.create()
            .texOffs(154, 59).addBox(-16.0F, -2.0F, -5.0F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.00F))
            .texOffs(207, 59).addBox(-24.0F, -1.0F, -4.0F, 9.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-10.0F, -12.0F, -11.0F, 0.0F, 0.25F, -0.35F));
        PartDefinition R_front_flipper = body.addOrReplaceChild("R_front_flipper", CubeListBuilder.create()
            .texOffs(0, 95).mirror().addBox(0.0F, -2.0F, -5.0F, 16.0F, 3.0F, 10.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(53, 95).mirror().addBox(15.0F, -1.0F, -4.0F, 9.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(10.0F, -12.0F, -11.0F, 0.0F, -0.25F, 0.35F));
        PartDefinition L_back_flipper = body.addOrReplaceChild("L_back_flipper", CubeListBuilder.create()
            .texOffs(88, 95).addBox(-13.0F, -2.0F, -4.0F, 13.0F, 3.0F, 9.0F, new CubeDeformation(0.00F))
            .texOffs(133, 95).addBox(-20.0F, -1.0F, -3.0F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-10.0F, -12.0F, 13.0F, 0.0F, 0.35F, -0.35F));
        PartDefinition R_back_flipper = body.addOrReplaceChild("R_back_flipper", CubeListBuilder.create()
            .texOffs(164, 95).mirror().addBox(0.0F, -2.0F, -4.0F, 13.0F, 3.0F, 9.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(209, 95).mirror().addBox(12.0F, -1.0F, -3.0F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(10.0F, -12.0F, 13.0F, 0.0F, -0.35F, 0.35F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -18.0F, -22.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -18.0F, 22.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -26.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
