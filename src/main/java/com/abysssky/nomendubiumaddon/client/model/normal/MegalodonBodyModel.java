package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MegalodonBodyModel extends ChimeraBodyModel {
    private final ModelPart torsoPart, lPec, rPec;

    public MegalodonBodyModel(ModelPart root) {
        super(root, Gait.SHELLED);
        ModelPart body = root.getChild("body");
        this.torsoPart = body.getChild("torso");
        this.lPec = body.getChild("L_pectoral_fin");
        this.rPec = body.getChild("R_pectoral_fin");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((AddonChimera) entity).ndAbyssSky$getSwimAnimation(ageInTicks - entity.tickCount);
        float phase = ageInTicks * (0.20F + 0.16F * swim) + limbSwing * 0.5F;
        float sway = 0.06F + 0.12F * swim;
        this.torsoPart.yRot += Mth.sin(phase) * sway;
        this.lPec.zRot += Mth.sin(phase * 0.7F) * 0.14F;
        this.rPec.zRot -= Mth.sin(phase * 0.7F) * 0.14F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-14.0F, -22.0F, -22.0F, 28.0F, 22.0F, 44.0F, new CubeDeformation(0.00F))
            .texOffs(0, 67).addBox(-11.0F, -24.0F, -18.0F, 22.0F, 3.0F, 36.0F, new CubeDeformation(0.00F))
            .texOffs(117, 67).addBox(-11.0F, 0.0F, -16.0F, 22.0F, 3.0F, 32.0F, new CubeDeformation(0.00F))
            .texOffs(0, 107).addBox(-1.5F, -40.0F, -6.0F, 3.0F, 18.0F, 16.0F, new CubeDeformation(0.00F))
            .texOffs(39, 107).addBox(-1.0F, -46.0F, 0.0F, 2.0F, 7.0F, 10.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition L_pectoral_fin = body.addOrReplaceChild("L_pectoral_fin", CubeListBuilder.create()
            .texOffs(64, 107).addBox(-22.0F, -1.5F, -7.0F, 22.0F, 3.0F, 14.0F, new CubeDeformation(0.00F))
            .texOffs(137, 107).addBox(-30.0F, -1.0F, -3.0F, 10.0F, 2.0F, 9.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-13.0F, -14.0F, -8.0F, 0.0F, 0.30F, -0.25F));
        PartDefinition R_pectoral_fin = body.addOrReplaceChild("R_pectoral_fin", CubeListBuilder.create()
            .texOffs(176, 107).mirror().addBox(0.0F, -1.5F, -7.0F, 22.0F, 3.0F, 14.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 142).mirror().addBox(20.0F, -1.0F, -3.0F, 10.0F, 2.0F, 9.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(13.0F, -14.0F, -8.0F, 0.0F, -0.30F, 0.25F));
        PartDefinition L_pelvic_fin = body.addOrReplaceChild("L_pelvic_fin", CubeListBuilder.create()
            .texOffs(39, 142).addBox(-11.0F, -1.0F, -4.0F, 11.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -12.0F, 13.0F, 0.0F, 0.42F, -0.22F));
        PartDefinition R_pelvic_fin = body.addOrReplaceChild("R_pelvic_fin", CubeListBuilder.create()
            .texOffs(78, 142).mirror().addBox(0.0F, -1.0F, -4.0F, 11.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -12.0F, 13.0F, 0.0F, -0.42F, 0.22F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, -23.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, 23.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
