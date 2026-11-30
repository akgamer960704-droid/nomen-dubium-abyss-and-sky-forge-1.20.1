package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MosasaurusTailFossilModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MosasaurusTailFossilModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(53, 0).addBox(0.0F, -7.0F, 0.0F, 0.0F, 14.0F, 22.0F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(0, 37).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 24.0F, new CubeDeformation(0.00F))
            .texOffs(55, 37).addBox(0.0F, -12.0F, 12.0F, 0.0F, 22.0F, 18.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 21.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
