package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MosasaurusSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MosasaurusSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 8.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(33, 0).addBox(0.0F, -5.0F, -1.0F, 0.0F, 4.0F, 10.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(54, 0).addBox(-6.5F, -6.0F, -12.0F, 13.0F, 7.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(0, 20).addBox(-4.5F, -5.0F, -30.0F, 9.0F, 5.0F, 18.0F, new CubeDeformation(0.00F))
            .texOffs(55, 20).addBox(-3.5F, -4.0F, -36.0F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.00F))
            .texOffs(0, 44).addBox(-4.2F, 0.0F, -34.0F, 8.4F, 3.0F, 24.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, -2.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(66, 44).addBox(-6.0F, 0.0F, -12.0F, 12.0F, 4.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(0, 72).addBox(-4.0F, 1.0F, -34.0F, 8.0F, 3.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(61, 72).addBox(-3.8F, -2.0F, -33.0F, 7.6F, 3.0F, 22.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 8.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
