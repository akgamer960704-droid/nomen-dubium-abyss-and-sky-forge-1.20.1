package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MegalodonSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MegalodonSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 8.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 6.0F, 10.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(33, 0).addBox(-9.0F, -9.0F, -16.0F, 18.0F, 9.0F, 16.0F, new CubeDeformation(0.00F))
            .texOffs(102, 0).addBox(-10.0F, -4.0F, -28.0F, 20.0F, 4.0F, 16.0F, new CubeDeformation(0.00F))
            .texOffs(175, 0).addBox(-9.0F, 0.0F, -27.0F, 18.0F, 5.0F, 16.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, -1.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 26).addBox(-9.5F, 2.0F, -25.0F, 19.0F, 5.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(83, 26).addBox(-8.5F, -3.0F, -24.0F, 17.0F, 5.0F, 16.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -2.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 8.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
