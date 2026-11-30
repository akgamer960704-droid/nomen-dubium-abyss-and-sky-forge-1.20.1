package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MegalodonSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MegalodonSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-13.0F, -20.0F, -20.0F, 26.0F, 18.0F, 38.0F, new CubeDeformation(0.00F))
            .texOffs(129, 0).addBox(-3.0F, -21.0F, -23.0F, 6.0F, 6.0F, 46.0F, new CubeDeformation(0.00F))
            .texOffs(0, 57).addBox(0.0F, -44.0F, -6.0F, 0.0F, 24.0F, 18.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition L_pectoral_fin = body.addOrReplaceChild("L_pectoral_fin", CubeListBuilder.create()
            .texOffs(37, 57).addBox(-26.0F, -1.0F, -6.0F, 26.0F, 2.0F, 12.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-12.0F, -14.0F, -8.0F, 0.0F, 0.30F, -0.25F));
        PartDefinition R_pectoral_fin = body.addOrReplaceChild("R_pectoral_fin", CubeListBuilder.create()
            .texOffs(114, 57).mirror().addBox(0.0F, -1.0F, -6.0F, 26.0F, 2.0F, 12.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(12.0F, -14.0F, -8.0F, 0.0F, -0.30F, 0.25F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, -23.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, 23.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
