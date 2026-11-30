package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class QuetzalcoatlusSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public QuetzalcoatlusSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.0F, -34.0F, -2.0F, 4.0F, 36.0F, 4.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.22F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(17, 0).addBox(-4.0F, -7.0F, -10.0F, 8.0F, 8.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(58, 0).addBox(-0.5F, -21.0F, -22.0F, 1.0F, 15.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(0, 41).addBox(-2.0F, -5.0F, -34.0F, 4.0F, 5.0F, 24.0F, new CubeDeformation(0.00F))
            .texOffs(57, 41).addBox(-1.0F, -3.5F, -48.0F, 2.0F, 3.5F, 14.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -33.0F, -5.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(90, 41).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 3.0F, 10.0F, new CubeDeformation(0.00F))
            .texOffs(0, 71).addBox(-1.5F, 0.0F, -34.0F, 3.0F, 2.5F, 24.0F, new CubeDeformation(0.00F))
            .texOffs(55, 71).addBox(-1.0F, 0.0F, -46.0F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
