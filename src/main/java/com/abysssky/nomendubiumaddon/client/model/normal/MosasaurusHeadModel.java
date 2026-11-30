package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MosasaurusHeadModel extends ChimeraHeadModel {
    public MosasaurusHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((AddonChimera) entity).ndAbyssSky$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float snap = Mth.sin(progress * Mth.PI);
        this.jaw.xRot += 0.68F * snap;
        this.head.z -= 4.0F * snap;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 8.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-7.0F, -6.0F, -2.0F, 14.0F, 12.0F, 12.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-7.0F, -7.0F, -12.0F, 14.0F, 8.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(0, 25).addBox(-5.0F, -6.0F, -30.0F, 10.0F, 6.0F, 18.0F, new CubeDeformation(0.00F))
            .texOffs(57, 25).addBox(-4.0F, -5.0F, -36.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.00F))
            .texOffs(0, 50).addBox(-4.5F, 0.0F, -34.0F, 9.0F, 3.0F, 24.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, -2.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(67, 50).addBox(-6.5F, 0.0F, -12.0F, 13.0F, 5.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(0, 78).addBox(-4.5F, 1.0F, -34.0F, 9.0F, 4.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(63, 78).addBox(-4.0F, -2.0F, -33.0F, 8.0F, 3.0F, 22.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 8.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
