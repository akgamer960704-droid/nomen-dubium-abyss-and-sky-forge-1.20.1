package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MegalodonHeadModel extends ChimeraHeadModel {
    public MegalodonHeadModel(ModelPart root) {
        super(root, "head", 0.85F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((AddonChimera) entity).ndAbyssSky$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float chomp = Mth.sin(progress * Mth.PI);
        this.jaw.xRot += 0.82F * chomp;
        this.head.xRot -= 0.14F * chomp;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 8.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-11.0F, -9.0F, -1.0F, 22.0F, 18.0F, 10.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-11.0F, -10.0F, -18.0F, 22.0F, 12.0F, 18.0F, new CubeDeformation(0.00F))
            .texOffs(146, 0).addBox(-9.0F, -9.0F, -30.0F, 18.0F, 9.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(207, 0).addBox(-6.0F, -7.0F, -34.0F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.00F))
            .texOffs(0, 31).addBox(-8.5F, 0.0F, -26.0F, 17.0F, 4.0F, 18.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, -1.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(71, 31).addBox(-9.5F, 0.0F, -24.0F, 19.0F, 7.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(154, 31).addBox(-8.0F, -3.0F, -23.0F, 16.0F, 4.0F, 17.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 2.0F, -2.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 8.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
